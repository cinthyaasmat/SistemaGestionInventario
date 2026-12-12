
package controller;

import clases.Usuario;
import service.SesionService;

public class SesionController {
        
    private final SesionService sesionService;

    public SesionController() {
        this.sesionService = new SesionService();
    }

    public Usuario iniciarSesion(String usuario, String contrasenia) {
        return sesionService.iniciarSesion(usuario, contrasenia);
    }
    
}
