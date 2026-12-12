
package clases;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Salida extends Movimiento{
    
    // Constructor vacío
    public Salida() {
        super();
    }

    // Constructor para registrar una salida
    public Salida(Producto producto, Usuario usuario,
                  BigDecimal cantidad, BigDecimal stockAnterior,
                  BigDecimal stockPosterior, String observacion) {

        super(producto, usuario, cantidad, stockAnterior,
              stockPosterior, observacion);
    }

    // Constructor completo
    public Salida(int idMovimiento, Producto producto,
                  Usuario usuario, BigDecimal cantidad,
                  BigDecimal stockAnterior, BigDecimal stockPosterior,
                  LocalDateTime fecha, String observacion) {

        super(idMovimiento, producto, usuario, cantidad,
              stockAnterior, stockPosterior, fecha, observacion);
    }

    @Override
    public String getTipo() {
        return "SALIDA";
    }
}
