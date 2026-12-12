
package facade;

import service.InventarioService;
import service.ProductoService;
import service.CategoriaService;

import clases.Producto;
import clases.Categoria;
import clases.Usuario;

import java.math.BigDecimal;
import java.util.List;

public class InventarioFacade {

    private final InventarioService inventarioService;
    private final ProductoService productoService;
    private final CategoriaService categoriaService;

    public InventarioFacade() {
        this.inventarioService = new InventarioService();
        this.productoService = new ProductoService();
        this.categoriaService = new CategoriaService();
    }

    // GESTIÓN DE PRODUCTOS

    public void registrarProducto(Producto objeto) {
        productoService.registrarProducto(objeto);
    }

    public void actualizarProducto(Producto objeto) {
        productoService.actualizarProducto(objeto);
    }

    public void desactivarProducto(int idProducto) {
        productoService.desactivarProducto(idProducto);
    }

    public Producto buscarProductoPorId(int idProducto) {
        return productoService.buscarProductoPorId(idProducto);
    }

    public List<Producto> listarProductos() {
        return productoService.listarProductos();
    }

    public Producto buscarProductoPorCodigo(String codigo) {
        return productoService.buscarProductoPorCodigo(codigo);
    }

    public List<Producto> listarProductosConAlertas() {
        return productoService.listarProductosConAlertas();
    }

    // GESTIÓN DE CATEGORÍAS

    public void registrarCategoria(Categoria objeto) {
        categoriaService.registrarCategoria(objeto);
    }

    public void actualizarCategoria(Categoria objeto) {
        categoriaService.actualizarCategoria(objeto);
    }

    public void desactivarCategoria(int idCategoria) {
        categoriaService.desactivarCategoria(idCategoria);
    }

    public Categoria buscarCategoriaPorId(int idCategoria) {
        return categoriaService.buscarCategoriaPorId(idCategoria);
    }

    public List<Categoria> listarCategorias() {
        return categoriaService.listarCategorias();
    }

    // MOVIMIENTOS DE INVENTARIO

    public void registrarEntrada(Producto producto, Usuario usuario,
            BigDecimal cantidad, String observacion) {

        inventarioService.registrarEntrada(
                producto, usuario, cantidad, observacion
        );
    }

    public void registrarSalida(Producto producto, Usuario usuario,
            BigDecimal cantidad, String observacion) {

        inventarioService.registrarSalida(
                producto, usuario, cantidad, observacion
        );
    }
}

