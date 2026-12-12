
package dao;

import clases.Movimiento;
import clases.Producto;
import clases.Usuario;
import clases.Entrada;
import clases.Salida;
import clases.Categoria;
import clases.Rol;

import interfaces.IMovimiento;
import utils.MysqlConexion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;

import java.util.ArrayList;
import java.util.List;

public class MySQLMovimientoDAO implements IMovimiento{

    @Override
    public void registrar(Movimiento objeto) {
        
    String sqlInsert = "INSERT INTO movimientos "
            + "(id_producto, id_usuario, tipo, cantidad, "
            + "stock_anterior, stock_posterior, observacion) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?)";

    try (Connection cn = MysqlConexion.getConexion()) {

        if (cn == null) {
            throw new SQLException(
                    "No se pudo establecer la conexión con MySQL."
            );
        }

        try (PreparedStatement pstm = cn.prepareStatement(sqlInsert)) {

            pstm.setInt(1, objeto.getProducto().getIdProducto());
            pstm.setInt(2, objeto.getUsuario().getIdUsuario());
            pstm.setString(3, objeto.getTipo());
            pstm.setBigDecimal(4, objeto.getCantidad());
            pstm.setBigDecimal(5, objeto.getStockAnterior());
            pstm.setBigDecimal(6, objeto.getStockPosterior());
            pstm.setString(7, objeto.getObservacion());

            int resultado = pstm.executeUpdate();

            if (resultado != 1) {
                throw new SQLException(
                        "No se pudo registrar el movimiento."
                );
            }
        }

    } catch (SQLException e) {
        throw new RuntimeException(
                "Error al registrar el movimiento.", e
        );
    }
    }
    
    
    
    
    
    @Override
    public void registrar(Connection cn, Movimiento objeto) {

        String sqlInsert = "INSERT INTO movimientos "
                + "(id_producto, id_usuario, tipo, cantidad, "
                + "stock_anterior, stock_posterior, observacion) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement pstm = cn.prepareStatement(sqlInsert)) {

            pstm.setInt(1, objeto.getProducto().getIdProducto());
            pstm.setInt(2, objeto.getUsuario().getIdUsuario());
            pstm.setString(3, objeto.getTipo());
            pstm.setBigDecimal(4, objeto.getCantidad());
            pstm.setBigDecimal(5, objeto.getStockAnterior());
            pstm.setBigDecimal(6, objeto.getStockPosterior());
            pstm.setString(7, objeto.getObservacion());

            int resultado = pstm.executeUpdate();

            if (resultado != 1) {
                throw new SQLException("No se pudo registrar el movimiento.");
            }

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Error al registrar el movimiento dentro de la transacción.", e
            );
        }
    }


    
    
    @Override
    public Movimiento buscarPorId(int id) {
        
    Movimiento objeto = null;

    String sqlSelect = "SELECT "
            + "m.*, "
            + "p.codigo, p.nombre AS nombre_producto, "
            + "u.nombre AS nombre_usuario, "
            + "u.apellido AS apellido_usuario "
            + "FROM movimientos m "
            + "INNER JOIN productos p ON m.id_producto = p.id_producto "
            + "INNER JOIN usuarios u ON m.id_usuario = u.id_usuario "
            + "WHERE m.id_movimiento = ?";

    try (Connection cn = MysqlConexion.getConexion()) {

        if (cn == null) {
            throw new SQLException(
                    "No se pudo establecer la conexión con MySQL."
            );
        }

        try (PreparedStatement pstm = cn.prepareStatement(sqlSelect)) {

            pstm.setInt(1, id);

            try (ResultSet rs = pstm.executeQuery()) {

                if (rs.next()) {

                    Producto producto = new Producto();

                    producto.setIdProducto(rs.getInt("id_producto"));
                    producto.setCodigo(rs.getString("codigo"));
                    producto.setNombre(rs.getString("nombre_producto"));

                    Usuario usuario = new Usuario();

                    usuario.setIdUsuario(rs.getInt("id_usuario"));
                    usuario.setNombre(rs.getString("nombre_usuario"));
                    usuario.setApellido(rs.getString("apellido_usuario"));

                    String tipo = rs.getString("tipo");

                    if ("ENTRADA".equals(tipo)) {
                        objeto = new Entrada();
                    } else if ("SALIDA".equals(tipo)) {
                        objeto = new Salida();
                    } else {
                        throw new SQLException(
                                "Tipo de movimiento desconocido: " + tipo
                        );
                    }

                    objeto.setIdMovimiento(rs.getInt("id_movimiento"));
                    objeto.setProducto(producto);
                    objeto.setUsuario(usuario);
                    objeto.setCantidad(rs.getBigDecimal("cantidad"));
                    objeto.setStockAnterior(rs.getBigDecimal("stock_anterior"));
                    objeto.setStockPosterior(rs.getBigDecimal("stock_posterior"));
                    objeto.setFecha(
                            rs.getTimestamp("fecha").toLocalDateTime()
                    );
                    objeto.setObservacion(rs.getString("observacion"));
                }
            }
        }

    } catch (SQLException e) {
        throw new RuntimeException(
                "Error al buscar el movimiento.", e
        );
    }

    return objeto;
    }

    
    
    @Override
    public List<Movimiento> listar() {
        
    List<Movimiento> lista = new ArrayList<>();

    String sqlSelect = "SELECT "
            + "m.*, "
            + "p.codigo, p.nombre AS nombre_producto, "
            + "u.nombre AS nombre_usuario, "
            + "u.apellido AS apellido_usuario "
            + "FROM movimientos m "
            + "INNER JOIN productos p ON m.id_producto = p.id_producto "
            + "INNER JOIN usuarios u ON m.id_usuario = u.id_usuario "
            + "ORDER BY m.fecha DESC";

    try (Connection cn = MysqlConexion.getConexion()) {

        if (cn == null) {
            throw new SQLException(
                    "No se pudo establecer la conexión con MySQL."
            );
        }

        try (PreparedStatement pstm = cn.prepareStatement(sqlSelect);
             ResultSet rs = pstm.executeQuery()) {

            while (rs.next()) {

                Producto producto = new Producto();

                producto.setIdProducto(rs.getInt("id_producto"));
                producto.setCodigo(rs.getString("codigo"));
                producto.setNombre(rs.getString("nombre_producto"));

                Usuario usuario = new Usuario();

                usuario.setIdUsuario(rs.getInt("id_usuario"));
                usuario.setNombre(rs.getString("nombre_usuario"));
                usuario.setApellido(rs.getString("apellido_usuario"));

                Movimiento objeto;

                String tipo = rs.getString("tipo");

                if ("ENTRADA".equals(tipo)) {
                    objeto = new Entrada();
                } else if ("SALIDA".equals(tipo)) {
                    objeto = new Salida();
                } else {
                    throw new SQLException(
                            "Tipo de movimiento desconocido: " + tipo
                    );
                }

                objeto.setIdMovimiento(rs.getInt("id_movimiento"));
                objeto.setProducto(producto);
                objeto.setUsuario(usuario);
                objeto.setCantidad(rs.getBigDecimal("cantidad"));
                objeto.setStockAnterior(rs.getBigDecimal("stock_anterior"));
                objeto.setStockPosterior(rs.getBigDecimal("stock_posterior"));
                objeto.setFecha(
                        rs.getTimestamp("fecha").toLocalDateTime()
                );
                objeto.setObservacion(rs.getString("observacion"));

                lista.add(objeto);
            }
        }

    } catch (SQLException e) {
        throw new RuntimeException(
                "Error al listar los movimientos.", e
        );
    }

    return lista;
    }

    
    
    @Override
    public List<Movimiento> listarPorProducto(int idProducto) {
        
    List<Movimiento> lista = new ArrayList<>();

    String sqlSelect = "SELECT "
            + "m.*, "
            + "p.codigo, p.nombre AS nombre_producto, "
            + "u.nombre AS nombre_usuario, "
            + "u.apellido AS apellido_usuario "
            + "FROM movimientos m "
            + "INNER JOIN productos p ON m.id_producto = p.id_producto "
            + "INNER JOIN usuarios u ON m.id_usuario = u.id_usuario "
            + "WHERE m.id_producto = ? "
            + "ORDER BY m.fecha DESC";

    try (Connection cn = MysqlConexion.getConexion()) {

        if (cn == null) {
            throw new SQLException(
                    "No se pudo establecer la conexión con MySQL."
            );
        }

        try (PreparedStatement pstm = cn.prepareStatement(sqlSelect)) {

            pstm.setInt(1, idProducto);

            try (ResultSet rs = pstm.executeQuery()) {

                while (rs.next()) {

                    Producto producto = new Producto();

                    producto.setIdProducto(rs.getInt("id_producto"));
                    producto.setCodigo(rs.getString("codigo"));
                    producto.setNombre(rs.getString("nombre_producto"));

                    Usuario usuario = new Usuario();

                    usuario.setIdUsuario(rs.getInt("id_usuario"));
                    usuario.setNombre(rs.getString("nombre_usuario"));
                    usuario.setApellido(rs.getString("apellido_usuario"));

                    Movimiento objeto;

                    String tipo = rs.getString("tipo");

                    if ("ENTRADA".equals(tipo)) {
                        objeto = new Entrada();
                    } else if ("SALIDA".equals(tipo)) {
                        objeto = new Salida();
                    } else {
                        throw new SQLException(
                                "Tipo de movimiento desconocido: " + tipo
                        );
                    }

                    objeto.setIdMovimiento(rs.getInt("id_movimiento"));
                    objeto.setProducto(producto);
                    objeto.setUsuario(usuario);
                    objeto.setCantidad(rs.getBigDecimal("cantidad"));
                    objeto.setStockAnterior(rs.getBigDecimal("stock_anterior"));
                    objeto.setStockPosterior(rs.getBigDecimal("stock_posterior"));
                    objeto.setFecha(
                            rs.getTimestamp("fecha").toLocalDateTime()
                    );
                    objeto.setObservacion(rs.getString("observacion"));

                    lista.add(objeto);
                }
            }
        }

    } catch (SQLException e) {
        throw new RuntimeException(
                "Error al listar movimientos por producto.", e
        );
    }

    return lista;
    }

    
    
    @Override
    public List<Movimiento> listarPorUsuario(int idUsuario) {
        
    List<Movimiento> lista = new ArrayList<>();

    String sqlSelect = "SELECT "
            + "m.*, "
            + "p.codigo, p.nombre AS nombre_producto, "
            + "u.nombre AS nombre_usuario, "
            + "u.apellido AS apellido_usuario "
            + "FROM movimientos m "
            + "INNER JOIN productos p ON m.id_producto = p.id_producto "
            + "INNER JOIN usuarios u ON m.id_usuario = u.id_usuario "
            + "WHERE m.id_usuario = ? "
            + "ORDER BY m.fecha DESC";

    try (Connection cn = MysqlConexion.getConexion()) {

        if (cn == null) {
            throw new SQLException(
                    "No se pudo establecer la conexión con MySQL."
            );
        }

        try (PreparedStatement pstm = cn.prepareStatement(sqlSelect)) {

            pstm.setInt(1, idUsuario);

            try (ResultSet rs = pstm.executeQuery()) {

                while (rs.next()) {

                    Producto producto = new Producto();

                    producto.setIdProducto(rs.getInt("id_producto"));
                    producto.setCodigo(rs.getString("codigo"));
                    producto.setNombre(rs.getString("nombre_producto"));

                    Usuario usuario = new Usuario();

                    usuario.setIdUsuario(rs.getInt("id_usuario"));
                    usuario.setNombre(rs.getString("nombre_usuario"));
                    usuario.setApellido(rs.getString("apellido_usuario"));

                    Movimiento objeto;

                    String tipo = rs.getString("tipo");

                    if ("ENTRADA".equals(tipo)) {
                        objeto = new Entrada();
                    } else if ("SALIDA".equals(tipo)) {
                        objeto = new Salida();
                    } else {
                        throw new SQLException(
                                "Tipo de movimiento desconocido: " + tipo
                        );
                    }

                    objeto.setIdMovimiento(rs.getInt("id_movimiento"));
                    objeto.setProducto(producto);
                    objeto.setUsuario(usuario);
                    objeto.setCantidad(rs.getBigDecimal("cantidad"));
                    objeto.setStockAnterior(rs.getBigDecimal("stock_anterior"));
                    objeto.setStockPosterior(rs.getBigDecimal("stock_posterior"));
                    objeto.setFecha(
                            rs.getTimestamp("fecha").toLocalDateTime()
                    );
                    objeto.setObservacion(rs.getString("observacion"));

                    lista.add(objeto);
                }
            }
        }

    } catch (SQLException e) {
        throw new RuntimeException(
                "Error al listar movimientos por usuario.", e
        );
    }

    return lista;
    }
    
}
