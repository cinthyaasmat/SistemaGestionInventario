
package clases;

import java.time.LocalDateTime;
import java.math.BigDecimal;

public abstract class Movimiento {
 
    private int idMovimiento;
    private Producto producto;
    private Usuario usuario;
    private BigDecimal cantidad;
    private BigDecimal stockAnterior;
    private BigDecimal stockPosterior;
    private LocalDateTime fecha;
    private String observacion;

    // Constructor vacío
    protected Movimiento() {
    }

    // Constructor para registrar un nuevo movimiento
    protected Movimiento(Producto producto, Usuario usuario,
                         BigDecimal cantidad, BigDecimal stockAnterior,
                         BigDecimal stockPosterior, String observacion) {

        this.producto = producto;
        this.usuario = usuario;
        this.cantidad = cantidad;
        this.stockAnterior = stockAnterior;
        this.stockPosterior = stockPosterior;
        this.observacion = observacion;
    }

    // Constructor completo
    protected Movimiento(int idMovimiento, Producto producto,
                         Usuario usuario, BigDecimal cantidad,
                         BigDecimal stockAnterior, BigDecimal stockPosterior,
                         LocalDateTime fecha, String observacion) {

        this.idMovimiento = idMovimiento;
        this.producto = producto;
        this.usuario = usuario;
        this.cantidad = cantidad;
        this.stockAnterior = stockAnterior;
        this.stockPosterior = stockPosterior;
        this.fecha = fecha;
        this.observacion = observacion;
    }

    // Getters y Setters
    public int getIdMovimiento() {
        return idMovimiento;
    }

    public void setIdMovimiento(int idMovimiento) {
        this.idMovimiento = idMovimiento;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public BigDecimal getCantidad() {
        return cantidad;
    }

    public void setCantidad(BigDecimal cantidad) {
        this.cantidad = cantidad;
    }

    public BigDecimal getStockAnterior() {
        return stockAnterior;
    }

    public void setStockAnterior(BigDecimal stockAnterior) {
        this.stockAnterior = stockAnterior;
    }

    public BigDecimal getStockPosterior() {
        return stockPosterior;
    }

    public void setStockPosterior(BigDecimal stockPosterior) {
        this.stockPosterior = stockPosterior;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    // Cada subclase define su propio tipo de movimiento
    public abstract String getTipo();
    
}
