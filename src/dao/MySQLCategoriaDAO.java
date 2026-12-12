
package dao;

import clases.Categoria;
import interfaces.ICategoria;
import utils.MysqlConexion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MySQLCategoriaDAO implements ICategoria{


    @Override
    public void registrar(Categoria objeto) {
        
    String sqlInsert = "INSERT INTO categorias "
            + "(nombre, descripcion, activo) "
            + "VALUES (?, ?, ?)";

    try (Connection cn = MysqlConexion.getConexion()) {

        if (cn == null) {
            throw new SQLException(
                    "No se pudo establecer la conexión con MySQL."
            );
        }

        try (PreparedStatement pstm = cn.prepareStatement(sqlInsert)) {

            pstm.setString(1, objeto.getNombre());
            pstm.setString(2, objeto.getDescripcion());
            pstm.setBoolean(3, objeto.isActivo());

            int resultado = pstm.executeUpdate();

            if (resultado != 1) {
                throw new SQLException(
                        "No se pudo registrar la categoría."
                );
            }
        }

    } catch (SQLException e) {
        throw new RuntimeException(
                "Error al registrar la categoría.", e
        );
    }
    }

    
    
    @Override
    public void actualizar(Categoria objeto) {
        
    String sqlUpdate = "UPDATE categorias SET "
            + "nombre = ?, "
            + "descripcion = ?, "
            + "activo = ? "
            + "WHERE id_categoria = ?";

    try (Connection cn = MysqlConexion.getConexion()) {

        if (cn == null) {
            throw new SQLException(
                    "No se pudo establecer la conexión con MySQL."
            );
        }

        try (PreparedStatement pstm = cn.prepareStatement(sqlUpdate)) {

            pstm.setString(1, objeto.getNombre());
            pstm.setString(2, objeto.getDescripcion());
            pstm.setBoolean(3, objeto.isActivo());
            pstm.setInt(4, objeto.getIdCategoria());

            int resultado = pstm.executeUpdate();

            if (resultado != 1) {
                throw new SQLException(
                        "No se pudo actualizar la categoría."
                );
            }
        }

    } catch (SQLException e) {
        throw new RuntimeException(
                "Error al actualizar la categoría.", e
        );
    }
    }

    
    
    @Override
    public void desactivar(int id) {
        
    String sqlUpdate = "UPDATE categorias "
            + "SET activo = FALSE "
            + "WHERE id_categoria = ?";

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
                        "No se pudo desactivar la categoría."
                );
            }
        }

    } catch (SQLException e) {
        throw new RuntimeException(
                "Error al desactivar la categoría.", e
        );
    }
    }

    
    
    @Override
    public Categoria buscarPorId(int id) {
        
    Categoria objeto = null;

    String sqlSelect = "SELECT * FROM categorias "
            + "WHERE id_categoria = ?";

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

                    objeto = new Categoria();

                    objeto.setIdCategoria(rs.getInt("id_categoria"));
                    objeto.setNombre(rs.getString("nombre"));
                    objeto.setDescripcion(rs.getString("descripcion"));
                    objeto.setActivo(rs.getBoolean("activo"));
                }
            }
        }

    } catch (SQLException e) {
        throw new RuntimeException(
                "Error al buscar la categoría.", e
        );
    }

    return objeto;
    }

    
    
    @Override
    public List<Categoria> listar() {
        List<Categoria> lista = new ArrayList<>();

    String sqlSelect = "SELECT * FROM categorias";

    try (Connection cn = MysqlConexion.getConexion()) {

        if (cn == null) {
            throw new SQLException(
                    "No se pudo establecer la conexión con MySQL."
            );
        }

        try (PreparedStatement pstm = cn.prepareStatement(sqlSelect);
             ResultSet rs = pstm.executeQuery()) {

            while (rs.next()) {

                Categoria objeto = new Categoria();

                objeto.setIdCategoria(rs.getInt("id_categoria"));
                objeto.setNombre(rs.getString("nombre"));
                objeto.setDescripcion(rs.getString("descripcion"));
                objeto.setActivo(rs.getBoolean("activo"));

                lista.add(objeto);
            }
        }

    } catch (SQLException e) {
        throw new RuntimeException(
                "Error al listar las categorías.", e
        );
    }

    return lista;
    }
    
    
    @Override
    public Categoria buscarPorNombre(String nombre) {
            Categoria objeto = null;

    String sqlSelect = "SELECT * FROM categorias "
            + "WHERE nombre = ?";

    try (Connection cn = MysqlConexion.getConexion()) {

        if (cn == null) {
            throw new SQLException(
                    "No se pudo establecer la conexión con MySQL."
            );
        }

        try (PreparedStatement pstm = cn.prepareStatement(sqlSelect)) {

            pstm.setString(1, nombre);

            try (ResultSet rs = pstm.executeQuery()) {

                if (rs.next()) {

                    objeto = new Categoria();

                    objeto.setIdCategoria(rs.getInt("id_categoria"));
                    objeto.setNombre(rs.getString("nombre"));
                    objeto.setDescripcion(rs.getString("descripcion"));
                    objeto.setActivo(rs.getBoolean("activo"));
                }
            }
        }

    } catch (SQLException e) {
        throw new RuntimeException(
                "Error al buscar la categoría.", e
        );
    }

    return objeto;
    }

}
