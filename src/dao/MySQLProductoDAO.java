
package dao;

import clases.Producto;
import clases.Categoria;
import interfaces.IProducto;
import utils.MysqlConexion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal;

public class MySQLProductoDAO implements IProducto{


    @Override
    public void registrar(Producto objeto) {
        String sqlInsert = "INSERT INTO productos "
            + "(id_categoria, codigo, nombre, descripcion, "
            + "unidad_medida, stock_actual, stock_minimo, "
            + "stock_maximo, activo) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

    try (Connection cn = MysqlConexion.getConexion()) {

        if (cn == null) {
            throw new SQLException(
                    "No se pudo establecer la conexión con MySQL."
            );
        }

        try (PreparedStatement pstm = cn.prepareStatement(sqlInsert)) {

            pstm.setInt(1, objeto.getCategoria().getIdCategoria());
            pstm.setString(2, objeto.getCodigo());
            pstm.setString(3, objeto.getNombre());
            pstm.setString(4, objeto.getDescripcion());
            pstm.setString(5, objeto.getUnidadMedida());
            pstm.setBigDecimal(6, objeto.getStockActual());
            pstm.setBigDecimal(7, objeto.getStockMinimo());
            pstm.setBigDecimal(8, objeto.getStockMaximo());
            pstm.setBoolean(9, objeto.isActivo());

            int resultado = pstm.executeUpdate();

            if (resultado != 1) {
                throw new SQLException(
                        "No se pudo registrar el producto."
                );
            }
        }

    } catch (SQLException e) {
        throw new RuntimeException(
                "Error al registrar el producto.", e
        );
    }
    }

    
    
    @Override
    public void actualizar(Producto objeto) {
        
    String sqlUpdate = "UPDATE productos SET "
            + "id_categoria = ?, "
            + "codigo = ?, "
            + "nombre = ?, "
            + "descripcion = ?, "
            + "unidad_medida = ?, "
            + "stock_minimo = ?, "
            + "stock_maximo = ?, "
            + "activo = ? "
            + "WHERE id_producto = ?";

    try (Connection cn = MysqlConexion.getConexion()) {

        if (cn == null) {
            throw new SQLException(
                    "No se pudo establecer la conexión con MySQL."
            );
        }

        try (PreparedStatement pstm = cn.prepareStatement(sqlUpdate)) {

            pstm.setInt(1, objeto.getCategoria().getIdCategoria());
            pstm.setString(2, objeto.getCodigo());
            pstm.setString(3, objeto.getNombre());
            pstm.setString(4, objeto.getDescripcion());
            pstm.setString(5, objeto.getUnidadMedida());
            pstm.setBigDecimal(6, objeto.getStockMinimo());
            pstm.setBigDecimal(7, objeto.getStockMaximo());
            pstm.setBoolean(8, objeto.isActivo());
            pstm.setInt(9, objeto.getIdProducto());

            int resultado = pstm.executeUpdate();

            if (resultado != 1) {
                throw new SQLException(
                        "No se pudo actualizar el producto."
                );
            }
        }

    } catch (SQLException e) {
        throw new RuntimeException(
                "Error al actualizar el producto.", e
        );
    }
    }

    
    
    @Override
    public void desactivar(int id) {
        
    String sqlUpdate = "UPDATE productos "
            + "SET activo = FALSE "
            + "WHERE id_producto = ?";

    try (Connection cn = MysqlConexion.getConexion()) {

        if (cn == null) {
            throw new SQLException(
                    "No se pudo establecer la conexión con MySQL."
            );
        }

        try (PreparedStatement pstm = cn.prepareStatement(sqlUpdate)) {

            pstm.setInt(1, id);

            int resultado = pstm.executeUpdate();

            if (resultado != 1) {
                throw new SQLException(
                        "No se pudo desactivar el producto."
                );
            }
        }

    } catch (SQLException e) {
        throw new RuntimeException(
                "Error al desactivar el producto.", e
        );
    }
    }

    
    
    @Override
    public Producto buscarPorId(int id) {
        
    Producto objeto = null;

    String sqlSelect = "SELECT "
            + "p.*, "
            + "c.nombre AS nombre_categoria, "
            + "c.descripcion AS descripcion_categoria "
            + "FROM productos p "
            + "INNER JOIN categorias c "
            + "ON p.id_categoria = c.id_categoria "
            + "WHERE p.id_producto = ?";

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

                    objeto = new Producto();

                    objeto.setIdProducto(rs.getInt("id_producto"));
                    objeto.setCodigo(rs.getString("codigo"));
                    objeto.setNombre(rs.getString("nombre"));
                    objeto.setDescripcion(rs.getString("descripcion"));
                    objeto.setUnidadMedida(rs.getString("unidad_medida"));

                    objeto.setStockActual(rs.getBigDecimal("stock_actual"));
                    objeto.setStockMinimo(rs.getBigDecimal("stock_minimo"));
                    objeto.setStockMaximo(rs.getBigDecimal("stock_maximo"));

                    objeto.setActivo(rs.getBoolean("activo"));

                    Categoria categoria = new Categoria();

                    categoria.setIdCategoria(rs.getInt("id_categoria"));
                    categoria.setNombre(rs.getString("nombre_categoria"));
                    categoria.setDescripcion(rs.getString("descripcion_categoria"));

                    objeto.setCategoria(categoria);
                }
            }
        }

    } catch (SQLException e) {
        throw new RuntimeException(
                "Error al buscar el producto.", e
        );
    }

    return objeto;
    }

    
    
    
    
    
@Override
public Producto buscarPorId(Connection cn, int id) {

    String sqlSelect = "SELECT "
            + "p.*, "
            + "c.nombre AS nombre_categoria, "
            + "c.descripcion AS descripcion_categoria "
            + "FROM productos p "
            + "INNER JOIN categorias c ON p.id_categoria = c.id_categoria "
            + "WHERE p.id_producto = ? "
            + "FOR UPDATE";

    try (PreparedStatement pstm = cn.prepareStatement(sqlSelect)) {

        pstm.setInt(1, id);

        try (ResultSet rs = pstm.executeQuery()) {

            if (rs.next()) {

                Producto objeto = new Producto();

                objeto.setIdProducto(rs.getInt("id_producto"));

                Categoria categoria = new Categoria();
                categoria.setIdCategoria(rs.getInt("id_categoria"));
                categoria.setNombre(rs.getString("nombre_categoria"));
                categoria.setDescripcion(rs.getString("descripcion_categoria"));

                objeto.setCategoria(categoria);
                objeto.setCodigo(rs.getString("codigo"));
                objeto.setNombre(rs.getString("nombre"));
                objeto.setDescripcion(rs.getString("descripcion"));
                objeto.setUnidadMedida(rs.getString("unidad_medida"));
                objeto.setStockActual(rs.getBigDecimal("stock_actual"));
                objeto.setStockMinimo(rs.getBigDecimal("stock_minimo"));
                objeto.setStockMaximo(rs.getBigDecimal("stock_maximo"));
                objeto.setActivo(rs.getBoolean("activo"));

                return objeto;
            }
        }

    } catch (SQLException e) {
        throw new RuntimeException(
                "Error al buscar el producto dentro de la transacción.", e
        );
    }

    return null;
    }

    
    


    @Override
    public void actualizarStock(Connection cn, int idProducto, BigDecimal nuevoStock) {

    String sqlUpdate = "UPDATE productos "
            + "SET stock_actual = ? "
            + "WHERE id_producto = ?";

    try (PreparedStatement pstm = cn.prepareStatement(sqlUpdate)) {

        pstm.setBigDecimal(1, nuevoStock);
        pstm.setInt(2, idProducto);

        int resultado = pstm.executeUpdate();

        if (resultado != 1) {
            throw new SQLException(
                    "No se pudo actualizar el stock del producto."
            );
        }

    } catch (SQLException e) {
        throw new RuntimeException(
                "Error al actualizar el stock del producto.", e
        );
    }
    }
    
    
    
    @Override
    public List<Producto> listar() {
        
    List<Producto> lista = new ArrayList<>();

    String sqlSelect = "SELECT "
            + "p.*, "
            + "c.nombre AS nombre_categoria, "
            + "c.descripcion AS descripcion_categoria "
            + "FROM productos p "
            + "INNER JOIN categorias c "
            + "ON p.id_categoria = c.id_categoria";

    try (Connection cn = MysqlConexion.getConexion()) {

        if (cn == null) {
            throw new SQLException(
                    "No se pudo establecer la conexión con MySQL."
            );
        }

        try (PreparedStatement pstm = cn.prepareStatement(sqlSelect);
             ResultSet rs = pstm.executeQuery()) {

            while (rs.next()) {

                Producto objeto = new Producto();

                objeto.setIdProducto(rs.getInt("id_producto"));
                objeto.setCodigo(rs.getString("codigo"));
                objeto.setNombre(rs.getString("nombre"));
                objeto.setDescripcion(rs.getString("descripcion"));
                objeto.setUnidadMedida(rs.getString("unidad_medida"));

                objeto.setStockActual(rs.getBigDecimal("stock_actual"));
                objeto.setStockMinimo(rs.getBigDecimal("stock_minimo"));
                objeto.setStockMaximo(rs.getBigDecimal("stock_maximo"));

                objeto.setActivo(rs.getBoolean("activo"));

                Categoria categoria = new Categoria();

                categoria.setIdCategoria(rs.getInt("id_categoria"));
                categoria.setNombre(rs.getString("nombre_categoria"));
                categoria.setDescripcion(rs.getString("descripcion_categoria"));

                objeto.setCategoria(categoria);

                lista.add(objeto);
            }
        }

    } catch (SQLException e) {
        throw new RuntimeException(
                "Error al listar los productos.", e
        );
    }

    return lista;
    }
    
    
    
    @Override
    public Producto buscarPorCodigo(String codigo) {
        
    Producto objeto = null;

    String sqlSelect = "SELECT "
            + "p.*, "
            + "c.nombre AS nombre_categoria, "
            + "c.descripcion AS descripcion_categoria "
            + "FROM productos p "
            + "INNER JOIN categorias c "
            + "ON p.id_categoria = c.id_categoria "
            + "WHERE p.codigo = ?";

    try (Connection cn = MysqlConexion.getConexion()) {

        if (cn == null) {
            throw new SQLException(
                    "No se pudo establecer la conexión con MySQL."
            );
        }

        try (PreparedStatement pstm = cn.prepareStatement(sqlSelect)) {

            pstm.setString(1, codigo);

            try (ResultSet rs = pstm.executeQuery()) {

                if (rs.next()) {

                    objeto = new Producto();

                    objeto.setIdProducto(rs.getInt("id_producto"));
                    objeto.setCodigo(rs.getString("codigo"));
                    objeto.setNombre(rs.getString("nombre"));
                    objeto.setDescripcion(rs.getString("descripcion"));
                    objeto.setUnidadMedida(rs.getString("unidad_medida"));

                    objeto.setStockActual(rs.getBigDecimal("stock_actual"));
                    objeto.setStockMinimo(rs.getBigDecimal("stock_minimo"));
                    objeto.setStockMaximo(rs.getBigDecimal("stock_maximo"));

                    objeto.setActivo(rs.getBoolean("activo"));

                    Categoria categoria = new Categoria();

                    categoria.setIdCategoria(rs.getInt("id_categoria"));
                    categoria.setNombre(rs.getString("nombre_categoria"));
                    categoria.setDescripcion(rs.getString("descripcion_categoria"));

                    objeto.setCategoria(categoria);
                }
            }
        }

    } catch (SQLException e) {
        throw new RuntimeException(
                "Error al buscar el producto por código.", e
        );
    }

    return objeto;
    }

    
    
    @Override
    public List<Producto> listarProductosConAlertas() {
        List<Producto> lista = new ArrayList<>();

    String sqlSelect = "SELECT "
            + "p.*, "
            + "c.nombre AS nombre_categoria, "
            + "c.descripcion AS descripcion_categoria "
            + "FROM productos p "
            + "INNER JOIN categorias c "
            + "ON p.id_categoria = c.id_categoria "
            + "WHERE (p.stock_actual <= p.stock_minimo "
            + "OR p.stock_actual >= p.stock_maximo) "
            + "AND p.activo = TRUE";

    try (Connection cn = MysqlConexion.getConexion()) {

        if (cn == null) {
            throw new SQLException(
                    "No se pudo establecer la conexión con MySQL."
            );
        }

        try (PreparedStatement pstm = cn.prepareStatement(sqlSelect);
             ResultSet rs = pstm.executeQuery()) {

            while (rs.next()) {

                Producto objeto = new Producto();

                objeto.setIdProducto(rs.getInt("id_producto"));
                objeto.setCodigo(rs.getString("codigo"));
                objeto.setNombre(rs.getString("nombre"));
                objeto.setDescripcion(rs.getString("descripcion"));
                objeto.setUnidadMedida(rs.getString("unidad_medida"));

                objeto.setStockActual(rs.getBigDecimal("stock_actual"));
                objeto.setStockMinimo(rs.getBigDecimal("stock_minimo"));
                objeto.setStockMaximo(rs.getBigDecimal("stock_maximo"));

                objeto.setActivo(rs.getBoolean("activo"));

                Categoria categoria = new Categoria();

                categoria.setIdCategoria(rs.getInt("id_categoria"));
                categoria.setNombre(rs.getString("nombre_categoria"));
                categoria.setDescripcion(rs.getString("descripcion_categoria"));

                objeto.setCategoria(categoria);

                lista.add(objeto);
            }
        }

    } catch (SQLException e) {
        throw new RuntimeException(
                "Error al listar productos con alertas.", e
        );
    }

    return lista;
    }
   
}
