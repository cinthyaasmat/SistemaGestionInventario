
package controller;

import facade.InventarioFacade;
import clases.Producto;
import clases.Usuario;
import java.math.BigDecimal;

public class InventarioController {

    private final InventarioFacade inventarioFacade;

    public InventarioController() {
        this.inventarioFacade = new InventarioFacade();
    }

    public void registrarEntrada(Producto producto, Usuario usuario,
            BigDecimal cantidad, String observacion) {

        inventarioFacade.registrarEntrada(
                producto, usuario, cantidad, observacion
        );
    }

    public void registrarSalida(Producto producto, Usuario usuario,
            BigDecimal cantidad, String observacion) {

        inventarioFacade.registrarSalida(
                producto, usuario, cantidad, observacion
        );
    }
}
