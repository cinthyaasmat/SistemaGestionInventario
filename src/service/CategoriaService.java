
package service;

import clases.Categoria;
import dao.MySQLCategoriaDAO;
import interfaces.ICategoria;
import java.util.List;

public class CategoriaService {
    
    private final ICategoria categoriaDAO;

    public CategoriaService() {
        this.categoriaDAO = new MySQLCategoriaDAO();
    }

    public void registrarCategoria(Categoria objeto) {

        if (objeto == null) {
            throw new RuntimeException("La categoría no puede estar vacía.");
        }

        if (objeto.getNombre() == null || objeto.getNombre().trim().isEmpty()) {
            throw new RuntimeException("Ingrese el nombre de la categoría.");
        }

        if (categoriaDAO.buscarPorNombre(objeto.getNombre().trim()) != null) {
            throw new RuntimeException("Ya existe una categoría con ese nombre.");
        }

        objeto.setNombre(objeto.getNombre().trim());

        categoriaDAO.registrar(objeto);
    }

    public void actualizarCategoria(Categoria objeto) {

        if (objeto == null || objeto.getIdCategoria() <= 0) {
            throw new RuntimeException("La categoría no es válida.");
        }

        Categoria existente = categoriaDAO.buscarPorId(objeto.getIdCategoria());

        if (existente == null) {
            throw new RuntimeException("La categoría no existe.");
        }

        if (objeto.getNombre() == null || objeto.getNombre().trim().isEmpty()) {
            throw new RuntimeException("Ingrese el nombre de la categoría.");
        }

        Categoria repetida = categoriaDAO.buscarPorNombre(objeto.getNombre().trim());

        if (repetida != null && repetida.getIdCategoria() != objeto.getIdCategoria()) {
            throw new RuntimeException("Ya existe otra categoría con ese nombre.");
        }

        objeto.setNombre(objeto.getNombre().trim());

        categoriaDAO.actualizar(objeto);
    }

    public void desactivarCategoria(int idCategoria) {

        if (idCategoria <= 0) {
            throw new RuntimeException("El ID de la categoría no es válido.");
        }

        Categoria objeto = categoriaDAO.buscarPorId(idCategoria);

        if (objeto == null) {
            throw new RuntimeException("La categoría no existe.");
        }

        if (!objeto.isActivo()) {
            throw new RuntimeException("La categoría ya está desactivada.");
        }

        categoriaDAO.desactivar(idCategoria);
    }

    public Categoria buscarCategoriaPorId(int idCategoria) {

        if (idCategoria <= 0) {
            throw new RuntimeException("El ID de la categoría no es válido.");
        }

        Categoria objeto = categoriaDAO.buscarPorId(idCategoria);

        if (objeto == null) {
            throw new RuntimeException("La categoría no existe.");
        }

        return objeto;
    }

    public List<Categoria> listarCategorias() {
        return categoriaDAO.listar();
    }
    
}
