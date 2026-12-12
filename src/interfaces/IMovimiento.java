
package interfaces;

import clases.Movimiento;
import java.util.List;

import java.sql.Connection;

public interface IMovimiento {
    
    void registrar(Movimiento objeto);
    
    void registrar(Connection cn, Movimiento objeto);

    Movimiento buscarPorId(int id);

    List<Movimiento> listar();

    List<Movimiento> listarPorProducto(int idProducto);

    List<Movimiento> listarPorUsuario(int idUsuario);
}
