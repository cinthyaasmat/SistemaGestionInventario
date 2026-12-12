
package controller;

import facade.InventarioFacade;
import clases.Producto;
import java.util.List;

public class ProductoController {

    private final InventarioFacade inventarioFacade;

    public ProductoController() {
        this.inventarioFacade = new InventarioFacade();
    }

    public void registrarProducto(Producto objeto) {
        inventarioFacade.registrarProducto(objeto);
    }

    public void actualizarProducto(Producto objeto) {
        inventarioFacade.actualizarProducto(objeto);
    }

    public void desactivarProducto(int idProducto) {
        inventarioFacade.desactivarProducto(idProducto);
    }

    public Producto buscarProductoPorId(int idProducto) {
        return inventarioFacade.buscarProductoPorId(idProducto);
    }

    public Producto buscarProductoPorCodigo(String codigo) {
        return inventarioFacade.buscarProductoPorCodigo(codigo);
    }

    public List<Producto> listarProductos() {
        return inventarioFacade.listarProductos();
    }

    public List<Producto> listarProductosConAlertas() {
        return inventarioFacade.listarProductosConAlertas();
    }
}
