
package factory;

import clases.Movimiento;
import clases.Producto;
import clases.Usuario;
import java.math.BigDecimal;

public abstract class MovimientoFactory {
        
    public abstract Movimiento crearMovimiento(
            Producto producto,
            Usuario usuario,
            BigDecimal cantidad,
            BigDecimal stockAnterior,
            BigDecimal stockPosterior,
            String observacion
    );
}
