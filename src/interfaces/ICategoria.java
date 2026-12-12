
package interfaces;

import clases.Categoria;
public interface ICategoria extends ICrud<Categoria>  {
    Categoria buscarPorNombre(String nombre);
}
