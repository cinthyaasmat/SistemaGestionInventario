
package clases;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Entrada extends Movimiento{
    
        // Constructor vacío
    public Entrada() {
        super();
    }

    // Constructor para registrar una entrada
    public Entrada(Producto producto, Usuario usuario,
                   BigDecimal cantidad, BigDecimal stockAnterior,
                   BigDecimal stockPosterior, String observacion) {

        super(producto, usuario, cantidad, stockAnterior,
              stockPosterior, observacion);
    }

    // Constructor completo
    public Entrada(int idMovimiento, Producto producto,
                   Usuario usuario, BigDecimal cantidad,
                   BigDecimal stockAnterior, BigDecimal stockPosterior,
                   LocalDateTime fecha, String observacion) {

        super(idMovimiento, producto, usuario, cantidad,
              stockAnterior, stockPosterior, fecha, observacion);
    }

    @Override
    public String getTipo() {
        return "ENTRADA";
    }
    
}
