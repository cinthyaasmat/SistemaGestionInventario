
package factory;

import clases.Entrada;
import clases.Movimiento;
import clases.Producto;
import clases.Usuario;
import java.math.BigDecimal;

public class EntradaFactory extends MovimientoFactory{
    
     @Override
    public Movimiento crearMovimiento(
            Producto producto,
            Usuario usuario,
            BigDecimal cantidad,
            BigDecimal stockAnterior,
            BigDecimal stockPosterior,
            String observacion
    ) {

        return new Entrada(
                producto,
                usuario,
                cantidad,
                stockAnterior,
                stockPosterior,
                observacion
        );
    }
}


