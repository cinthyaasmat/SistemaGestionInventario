
package dao;

import clases.Rol;
import clases.Usuario;
import interfaces.IUsuario;
import utils.MysqlConexion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;


public class MySQLUsuarioDAO implements IUsuario {

    @Override
    public void registrar(Usuario objeto) {
        
        String sqlInsert = "INSERT INTO usuarios "
            + "(id_rol, nombre, apellido, usuario, "
            + "`contraseña`, correo, activo) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?)";

    try (Connection cn = MysqlConexion.getConexion()) {

        if (cn == null) {
            throw new SQLException(
                    "No se pudo establecer la conexión con MySQL."
            );
        }

        try (PreparedStatement pstm = cn.prepareStatement(sqlInsert)) {

            pstm.setInt(1, objeto.getRol().getIdRol());
            pstm.setString(2, objeto.getNombre());
            pstm.setString(3, objeto.getApellido());
            pstm.setString(4, objeto.getUsuario());
            pstm.setString(5, objeto.getContrasenia());
            pstm.setString(6, objeto.getCorreo());
            pstm.setBoolean(7, objeto.isActivo());

            int resultado = pstm.executeUpdate();

            if (resultado != 1) {
                throw new SQLException(
                        "No se pudo registrar el usuario."
                );
            }
        }

    } catch (SQLException e) {
        throw new RuntimeException(
                "Error al registrar el usuario.", e
        );
    }
    
    }
    
     
    
    @Override
    public void actualizar(Usuario objeto) {
        
        
    String sqlUpdate = "UPDATE usuarios SET "
            + "id_rol = ?, "
            + "nombre = ?, "
            + "apellido = ?, "
            + "usuario = ?, "
            + "`contraseña` = ?, "
            + "correo = ?, "
            + "activo = ? WHERE id_usuario = ?";

    try (Connection cn = MysqlConexion.getConexion()) {

        if (cn == null) {
            throw new SQLException(
                    "No se pudo establecer la conexión con MySQL."
            );
        }

        try (PreparedStatement pstm = cn.prepareStatement(sqlUpdate)) {

            pstm.setInt(1, objeto.getRol().getIdRol());
            pstm.setString(2, objeto.getNombre());
            pstm.setString(3, objeto.getApellido());
            pstm.setString(4, objeto.getUsuario());
            pstm.setString(5, objeto.getContrasenia());
            pstm.setString(6, objeto.getCorreo());
            pstm.setBoolean(7, objeto.isActivo());
            pstm.setInt(8, objeto.getIdUsuario());

            int resultado = pstm.executeUpdate();

            if (resultado != 1) {
                throw new SQLException(
                        "No se pudo actualizar el usuario."
                );
            }
        }

    } catch (SQLException e) {
        throw new RuntimeException(
                "Error al actualizar el usuario.", e
        );
    }
        
    }
    
    
    
    @Override
    public void desactivar(int id) {
        
    String sqlUpdate = "UPDATE usuarios "
            + "SET activo = FALSE "
            + "WHERE id_usuario = ?";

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
                        "No se pudo desactivar el usuario."
                );
            }
        }

    } catch (SQLException e) {
        throw new RuntimeException(
                "Error al desactivar el usuario.", e
        );
    }
    }

    
    
    @Override
    public Usuario buscarPorId(int id) {
        
    Usuario usuario = null;

    String sqlSelect = "SELECT * FROM usuarios "
            + "WHERE id_usuario = ?";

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

                    usuario = new Usuario();

                    usuario.setIdUsuario(rs.getInt("id_usuario"));
                    usuario.setNombre(rs.getString("nombre"));
                    usuario.setApellido(rs.getString("apellido"));
                    usuario.setUsuario(rs.getString("usuario"));
                    usuario.setContrasenia(rs.getString("contraseña"));
                    usuario.setCorreo(rs.getString("correo"));
                    usuario.setActivo(rs.getBoolean("activo"));

                }
            }
        }

    } catch (SQLException e) {
        throw new RuntimeException(
                "Error al buscar el usuario.", e
        );
    }

    return usuario;
    }

    
    
    @Override
    public List<Usuario> listar() {
        
    List<Usuario> lista = new ArrayList<>();

    String sqlSelect = "SELECT * FROM usuarios";

    try (Connection cn = MysqlConexion.getConexion()) {

        if (cn == null) {
            throw new SQLException(
                    "No se pudo establecer la conexión con MySQL."
            );
        }

        try (PreparedStatement pstm = cn.prepareStatement(sqlSelect);
             ResultSet rs = pstm.executeQuery()) {

            while (rs.next()) {

                Usuario usuario = new Usuario();

                usuario.setIdUsuario(rs.getInt("id_usuario"));
                usuario.setNombre(rs.getString("nombre"));
                usuario.setApellido(rs.getString("apellido"));
                usuario.setUsuario(rs.getString("usuario"));
                usuario.setContrasenia(rs.getString("contraseña"));
                usuario.setCorreo(rs.getString("correo"));
                usuario.setActivo(rs.getBoolean("activo"));

                lista.add(usuario);
            }
        }

    } catch (SQLException e) {
        throw new RuntimeException(
                "Error al listar los usuarios.", e
        );
    }

    return lista;
    }
    
    @Override
    public Usuario buscarPorUsuario(String usuario) {
        
    Usuario resultado = null;

    String sqlSelect = "SELECT "
            + "u.id_usuario, u.id_rol, u.nombre, u.apellido, "
            + "u.usuario, u.`contraseña`, u.correo, u.activo, "
            + "u.fecha_creacion, u.fecha_actualizacion, "
            + "r.nombre AS nombre_rol, "
            + "r.descripcion AS descripcion_rol, "
            + "r.fecha_creacion AS fecha_creacion_rol "
            + "FROM usuarios u "
            + "INNER JOIN roles r ON u.id_rol = r.id_rol "
            + "WHERE u.usuario = ?";

    try (Connection cn = MysqlConexion.getConexion()) {

        if (cn == null) {
            throw new SQLException(
                    "No se pudo establecer la conexión con MySQL."
            );
        }

        try (PreparedStatement pstm = cn.prepareStatement(sqlSelect)) {

            pstm.setString(1, usuario);

            try (ResultSet rs = pstm.executeQuery()) {

                if (rs.next()) {

                    resultado = new Usuario();

                    resultado.setIdUsuario(rs.getInt("id_usuario"));
                    resultado.setNombre(rs.getString("nombre"));
                    resultado.setApellido(rs.getString("apellido"));
                    resultado.setUsuario(rs.getString("usuario"));
                    resultado.setContrasenia(rs.getString("contraseña"));
                    resultado.setCorreo(rs.getString("correo"));
                    resultado.setActivo(rs.getBoolean("activo"));

                    java.sql.Timestamp fechaCreacion =
                            rs.getTimestamp("fecha_creacion");

                    if (fechaCreacion != null) {
                        resultado.setFechaCreacion(
                                fechaCreacion.toLocalDateTime()
                        );
                    }

                    java.sql.Timestamp fechaActualizacion =
                            rs.getTimestamp("fecha_actualizacion");

                    if (fechaActualizacion != null) {
                        resultado.setFechaActualizacion(
                                fechaActualizacion.toLocalDateTime()
                        );
                    }

                    Rol rol = new Rol();

                    rol.setIdRol(rs.getInt("id_rol"));
                    rol.setNombre(rs.getString("nombre_rol"));
                    rol.setDescripcion(rs.getString("descripcion_rol"));

                    java.sql.Timestamp fechaCreacionRol =
                            rs.getTimestamp("fecha_creacion_rol");

                    if (fechaCreacionRol != null) {
                        rol.setFechaCreacion(
                                fechaCreacionRol.toLocalDateTime()
                        );
                    }

                    resultado.setRol(rol);
                }
            }
        }

    } catch (SQLException e) {
        throw new RuntimeException(
                "Error al buscar el usuario.", e
        );
    }

    return resultado;
    }
}
