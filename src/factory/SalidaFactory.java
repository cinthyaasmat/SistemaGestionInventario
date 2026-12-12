
package factory;

import clases.Salida;
import clases.Movimiento;
import clases.Producto;
import clases.Usuario;
import java.math.BigDecimal;

public class SalidaFactory extends MovimientoFactory{
    
    
    @Override
    public Movimiento crearMovimiento(
            Producto producto,
            Usuario usuario,
            BigDecimal cantidad,
            BigDecimal stockAnterior,
            BigDecimal stockPosterior,
            String observacion
    ) {

        return new Salida(
                producto,
                usuario,
                cantidad,
                stockAnterior,
                stockPosterior,
                observacion
        );
    }
}
