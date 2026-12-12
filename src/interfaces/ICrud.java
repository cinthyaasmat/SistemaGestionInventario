
package interfaces;

import java.util.List;

public interface ICrud <T>{
    void registrar(T objeto);

    void actualizar(T objeto);

    void desactivar(int id);

    T buscarPorId(int id);

    List<T> listar();
}
