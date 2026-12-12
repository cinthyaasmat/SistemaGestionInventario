

package interfaces;

import clases.Usuario;
public interface IUsuario extends ICrud<Usuario>{
    
    Usuario buscarPorUsuario(String usuario);
}
