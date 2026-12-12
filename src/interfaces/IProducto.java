
package interfaces;

import clases.Producto;
import java.util.List;

import java.sql.Connection;
import java.math.BigDecimal;

public interface IProducto extends ICrud<Producto>{
    
    Producto buscarPorCodigo(String codigo);

    List<Producto> listarProductosConAlertas();
    
    Producto buscarPorId(Connection cn, int id);

    void actualizarStock(Connection cn, int idProducto, BigDecimal nuevoStock);
}
