

package service;

import dao.MySQLUsuarioDAO;
import interfaces.IUsuario;
import clases.Usuario;

public class SesionService {
    
    private final IUsuario usuarioDAO;

    public SesionService() {
        this.usuarioDAO = new MySQLUsuarioDAO();
    }
    
    
    public Usuario iniciarSesion(String usuario, String contrasenia) {

        
    if (usuario == null || usuario.trim().isEmpty()) {
        throw new RuntimeException("Ingrese su nombre de usuario.");
    }

    if (contrasenia == null || contrasenia.isEmpty()) {
        throw new RuntimeException("Ingrese su contraseña.");
    }

    // 1. Buscar al usuario por su nombre de usuario
    Usuario objeto = usuarioDAO.buscarPorUsuario(usuario);

    // 2. Comprobar que el usuario exista
    if (objeto == null) {
        throw new RuntimeException("El usuario no existe.");
    }

    // 3. Comprobar que el usuario esté activo
    if (!objeto.isActivo()) {
        throw new RuntimeException("El usuario se encuentra desactivado.");
    }

    // 4. Comprobar la contraseña
    if (!objeto.getContrasenia().equals(contrasenia)) {
        throw new RuntimeException("La contraseña es incorrecta.");
    }

    // 5. Devolver el usuario autenticado
    return objeto;
}
    
}
