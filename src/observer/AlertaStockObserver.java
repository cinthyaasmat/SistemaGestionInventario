
package observer;

import clases.Producto;
import interfaces.IStockObs;

public class AlertaStockObserver implements IStockObs{
    
    @Override
    public void actualizar(Producto producto, String mensaje) {

        System.out.println("================================");
        System.out.println("       ALERTA DE INVENTARIO");
        System.out.println("================================");
        System.out.println("Producto: " + producto.getNombre());
        System.out.println("Código: " + producto.getCodigo());
        System.out.println("Stock actual: " + producto.getStockActual());
        System.out.println("Mensaje: " + mensaje);
        System.out.println("================================");
    }
}
