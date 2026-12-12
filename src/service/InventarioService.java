
package service;

import dao.MySQLProductoDAO;
import dao.MySQLMovimientoDAO;
import interfaces.IProducto;
import interfaces.IMovimiento;
import interfaces.IStockObs;

import clases.Producto;
import clases.Usuario;
import clases.Movimiento;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import utils.MysqlConexion;

import factory.EntradaFactory;
import factory.SalidaFactory;
import factory.MovimientoFactory;

import observer.AlertaStockObserver;

public class InventarioService {

    private final IProducto productoDAO;
    private final IMovimiento movimientoDAO;

    private final MovimientoFactory entradaFactory;
    private final MovimientoFactory salidaFactory;

    private final IStockObs observador;

    public InventarioService() {
        this.productoDAO = new MySQLProductoDAO();
        this.movimientoDAO = new MySQLMovimientoDAO();

        this.entradaFactory = new EntradaFactory();
        this.salidaFactory = new SalidaFactory();

        this.observador = new AlertaStockObserver();
    }

    public void registrarEntrada(Producto producto, Usuario usuario,
            BigDecimal cantidad, String observacion) {

        if (producto == null) {
            throw new RuntimeException("Seleccione un producto.");
        }

        if (usuario == null) {
            throw new RuntimeException("No se ha identificado al usuario.");
        }

        if (cantidad == null || cantidad.compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("La cantidad debe ser mayor que cero.");
        }

        Producto productoNotificado = null;

        try (Connection cn = MysqlConexion.getConexion()) {

            if (cn == null) {
                throw new SQLException("No se pudo establecer la conexión.");
            }

            cn.setAutoCommit(false);

            try {

                Producto existente = productoDAO.buscarPorId(
                        cn, producto.getIdProducto()
                );

                if (existente == null || !existente.isActivo()) {
                    throw new RuntimeException("El producto no existe o está desactivado.");
                }

                BigDecimal stockAnterior = existente.getStockActual();
                BigDecimal stockPosterior = stockAnterior.add(cantidad);

                productoDAO.actualizarStock(
                        cn, existente.getIdProducto(), stockPosterior
                );

                existente.setStockActual(stockPosterior);
                productoNotificado = existente;

                Movimiento movimiento = entradaFactory.crearMovimiento(
                        existente,
                        usuario,
                        cantidad,
                        stockAnterior,
                        stockPosterior,
                        observacion
                );

                movimientoDAO.registrar(cn, movimiento);

                cn.commit();

            } catch (RuntimeException e) {

                revertirTransaccion(cn, e);
                throw e;

            } catch (SQLException e) {

                revertirTransaccion(cn, e);

                throw new RuntimeException(
                        "Error al procesar la entrada de inventario.", e
                );
            }

            notificarAlerta(productoNotificado);

        } catch (SQLException e) {

            throw new RuntimeException(
                    "Error en la conexión con la base de datos.", e
            );
        }
    }

    public void registrarSalida(Producto producto, Usuario usuario,
            BigDecimal cantidad, String observacion) {

        if (producto == null) {
            throw new RuntimeException("Seleccione un producto.");
        }

        if (usuario == null) {
            throw new RuntimeException("No se ha identificado al usuario.");
        }

        if (cantidad == null || cantidad.compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("La cantidad debe ser mayor que cero.");
        }

        Producto productoNotificado = null;

        try (Connection cn = MysqlConexion.getConexion()) {

            if (cn == null) {
                throw new SQLException("No se pudo establecer la conexión.");
            }

            cn.setAutoCommit(false);

            try {

                Producto existente = productoDAO.buscarPorId(
                        cn, producto.getIdProducto()
                );

                if (existente == null || !existente.isActivo()) {
                    throw new RuntimeException("El producto no existe o está desactivado.");
                }

                BigDecimal stockAnterior = existente.getStockActual();

                if (stockAnterior.compareTo(cantidad) < 0) {
                    throw new RuntimeException(
                            "Stock insuficiente. Existencias disponibles: "
                            + stockAnterior
                    );
                }

                BigDecimal stockPosterior = stockAnterior.subtract(cantidad);

                productoDAO.actualizarStock(
                        cn, existente.getIdProducto(), stockPosterior
                );

                existente.setStockActual(stockPosterior);
                productoNotificado = existente;

                Movimiento movimiento = salidaFactory.crearMovimiento(
                        existente,
                        usuario,
                        cantidad,
                        stockAnterior,
                        stockPosterior,
                        observacion
                );

                movimientoDAO.registrar(cn, movimiento);

                cn.commit();

            } catch (RuntimeException e) {

                revertirTransaccion(cn, e);
                throw e;

            } catch (SQLException e) {

                revertirTransaccion(cn, e);

                throw new RuntimeException(
                        "Error al procesar la salida de inventario.", e
                );
            }

            notificarAlerta(productoNotificado);

        } catch (SQLException e) {

            throw new RuntimeException(
                    "Error en la conexión con la base de datos.", e
            );
        }
    }

    private void revertirTransaccion(Connection cn, Throwable errorOriginal) {

        try {
            cn.rollback();

        } catch (SQLException errorRollback) {

            errorOriginal.addSuppressed(errorRollback);
        }
    }

    private void notificarAlerta(Producto producto) {

        BigDecimal stock = producto.getStockActual();

        if (stock.compareTo(producto.getStockMinimo()) <= 0) {

            observador.actualizar(
                    producto,
                    "El producto alcanzó o está por debajo del stock mínimo."
            );

        } else if (stock.compareTo(producto.getStockMaximo()) >= 0) {

            observador.actualizar(
                    producto,
                    "El producto alcanzó o superó el stock máximo."
            );
        }
    }
}
