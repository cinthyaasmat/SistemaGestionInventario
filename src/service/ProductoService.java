

package service;

import clases.Producto;

import dao.MySQLProductoDAO;
import dao.MySQLCategoriaDAO;

import interfaces.IProducto;
import interfaces.ICategoria;

import java.math.BigDecimal;

import java.util.List;

public class ProductoService {
    
    private final IProducto productoDAO;
    private final ICategoria categoriaDAO;

    public ProductoService() {
        this.productoDAO = new MySQLProductoDAO();
        this.categoriaDAO = new MySQLCategoriaDAO();
    }
    
    public void registrarProducto(Producto objeto) {

        // 1. Validar que el producto no sea nulo
        if (objeto == null) {
            throw new RuntimeException("El producto no puede estar vacío.");
        }

        // 2. Validar el código
        if (objeto.getCodigo() == null || objeto.getCodigo().trim().isEmpty()) {
            throw new RuntimeException("Ingrese el código del producto.");
        }

        // 3. Validar el nombre
        if (objeto.getNombre() == null || objeto.getNombre().trim().isEmpty()) {
            throw new RuntimeException("Ingrese el nombre del producto.");
        }

        // 4. Validar la categoría
        if (objeto.getCategoria() == null) {
            throw new RuntimeException("Seleccione una categoría.");
        }

        if (categoriaDAO.buscarPorId(objeto.getCategoria().getIdCategoria()) == null) {
            throw new RuntimeException("La categoría seleccionada no existe.");
        }

        // 5. Validar la unidad de medida
        if (objeto.getUnidadMedida() == null || objeto.getUnidadMedida().trim().isEmpty()) {
            throw new RuntimeException("Ingrese la unidad de medida.");
        }

        // 6. Validar los valores de stock
        if (objeto.getStockMinimo() == null || objeto.getStockMaximo() == null) {
            throw new RuntimeException("Los límites de stock son obligatorios.");
        }

        if (objeto.getStockMinimo().signum() < 0) {
            throw new RuntimeException("El stock mínimo no puede ser negativo.");
        }

        if (objeto.getStockMaximo().signum() <= 0) {
            throw new RuntimeException("El stock máximo debe ser mayor que cero.");
        }

        if (objeto.getStockMaximo().compareTo(objeto.getStockMinimo()) < 0) {
            throw new RuntimeException("El stock máximo no puede ser menor que el mínimo.");
        }

        // 7. El producto nuevo comienza sin existencias
        objeto.setStockActual(BigDecimal.ZERO);

        // 8. Registrar el producto
        productoDAO.registrar(objeto);
    }
    
    
    
    public void actualizarProducto(Producto objeto) {

    // 1. Validar que el producto no sea nulo
    if (objeto == null) {
        throw new RuntimeException("El producto no puede estar vacío.");
    }

    // 2. Validar que tenga un ID válido
    if (objeto.getIdProducto() <= 0) {
        throw new RuntimeException("El ID del producto no es válido.");
    }

    // 3. Comprobar que el producto exista
    Producto existente = productoDAO.buscarPorId(objeto.getIdProducto());

    if (existente == null) {
        throw new RuntimeException("El producto no existe.");
    }

    // 4. Validar el código
    if (objeto.getCodigo() == null || objeto.getCodigo().trim().isEmpty()) {
        throw new RuntimeException("Ingrese el código del producto.");
    }

    // 5. Validar el nombre
    if (objeto.getNombre() == null || objeto.getNombre().trim().isEmpty()) {
        throw new RuntimeException("Ingrese el nombre del producto.");
    }

    // 6. Validar la categoría
    if (objeto.getCategoria() == null) {
        throw new RuntimeException("Seleccione una categoría.");
    }

    if (categoriaDAO.buscarPorId(objeto.getCategoria().getIdCategoria()) == null) {
        throw new RuntimeException("La categoría seleccionada no existe.");
    }

    // 7. Validar la unidad de medida
    if (objeto.getUnidadMedida() == null || objeto.getUnidadMedida().trim().isEmpty()) {
        throw new RuntimeException("Ingrese la unidad de medida.");
    }

    // 8. Validar los límites de stock
    if (objeto.getStockMinimo() == null || objeto.getStockMaximo() == null) {
        throw new RuntimeException("Los límites de stock son obligatorios.");
    }

    if (objeto.getStockMinimo().signum() < 0) {
        throw new RuntimeException("El stock mínimo no puede ser negativo.");
    }

    if (objeto.getStockMaximo().signum() <= 0) {
        throw new RuntimeException("El stock máximo debe ser mayor que cero.");
    }

    if (objeto.getStockMaximo().compareTo(objeto.getStockMinimo()) < 0) {
        throw new RuntimeException("El stock máximo no puede ser menor que el mínimo.");
    }

    // 9. Conservar el stock actual del producto
    objeto.setStockActual(existente.getStockActual());

    // 10. Actualizar el producto
    productoDAO.actualizar(objeto);
    }
    
    
    
    public void desactivarProducto(int idProducto) {

    // 1. Validar el ID
    if (idProducto <= 0) {
        throw new RuntimeException("El ID del producto no es válido.");
    }

    // 2. Comprobar que el producto exista
    Producto objeto = productoDAO.buscarPorId(idProducto);

    if (objeto == null) {
        throw new RuntimeException("El producto no existe.");
    }

    // 3. Comprobar que esté activo
    if (!objeto.isActivo()) {
        throw new RuntimeException("El producto ya se encuentra desactivado.");
    }

    // 4. Desactivar el producto
    productoDAO.desactivar(idProducto);
    }
    
    
    
    public Producto buscarProductoPorId(int idProducto) {

    // 1. Validar el ID
    if (idProducto <= 0) {
        throw new RuntimeException("El ID del producto no es válido.");
    }

    // 2. Buscar el producto
    Producto objeto = productoDAO.buscarPorId(idProducto);

    // 3. Comprobar que exista
    if (objeto == null) {
        throw new RuntimeException("El producto no existe.");
    }

    // 4. Devolver el producto encontrado
    return objeto;
    }
    
    
    
    public List<Producto> listarProductos() {

    // 1. Obtener la lista de productos
    List<Producto> lista = productoDAO.listar();

    // 2. Devolver la lista
    return lista;
    }
    
    
    
    public Producto buscarProductoPorCodigo(String codigo) {

    // 1. Validar el código
    if (codigo == null || codigo.trim().isEmpty()) {
        throw new RuntimeException("Ingrese el código del producto.");
    }

    // 2. Buscar el producto por su código
    Producto objeto = productoDAO.buscarPorCodigo(codigo.trim());

    // 3. Comprobar que exista
    if (objeto == null) {
        throw new RuntimeException("No se encontró un producto con ese código.");
    }

    // 4. Devolver el producto encontrado
    return objeto;
    }
    
    
    
    public List<Producto> listarProductosConAlertas() {

    // 1. Consultar los productos que tienen alertas
    List<Producto> lista = productoDAO.listarProductosConAlertas();

    // 2. Devolver los resultados
    return lista;
    }
}
