
package controller;

import facade.InventarioFacade;
import clases.Categoria;
import java.util.List;

public class CategoriaController {

    private final InventarioFacade inventarioFacade;

    public CategoriaController() {
        this.inventarioFacade = new InventarioFacade();
    }

    public void registrarCategoria(Categoria objeto) {
        inventarioFacade.registrarCategoria(objeto);
    }

    public void actualizarCategoria(Categoria objeto) {
        inventarioFacade.actualizarCategoria(objeto);
    }

    public void desactivarCategoria(int idCategoria) {
        inventarioFacade.desactivarCategoria(idCategoria);
    }

    public Categoria buscarCategoriaPorId(int idCategoria) {
        return inventarioFacade.buscarCategoriaPorId(idCategoria);
    }

    public List<Categoria> listarCategorias() {
        return inventarioFacade.listarCategorias();
    }
}
