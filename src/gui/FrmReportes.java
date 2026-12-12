/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package gui;

import clases.Producto;
import clases.Movimiento;
import controller.ProductoController;
import controller.MovimientoController;
import java.util.List;
import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;
import javax.swing.JOptionPane;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author USER
 */
public class FrmReportes extends javax.swing.JFrame {

    private final ProductoController productoController =
            new ProductoController();

    private final MovimientoController movimientoController =
            new MovimientoController();

    private List<Producto> listaProductos = new ArrayList<>();

    private List<Movimiento> listaMovimientos = new ArrayList<>();

    /**
     * Creates new form FrmReportes
     */
    public FrmReportes() {
        initComponents();
    }
    
    private void configurarTabla(String[] columnas) {

    DefaultTableModel modelo = new DefaultTableModel(columnas, 0) {
        @Override
        public boolean isCellEditable(int fila, int columna) {
            return false;
        }
    };

    tblReporte.setModel(modelo);
    }
    
    
    
    private void generarReporteInventario() {

    String[] columnas = {
        "ID", "Código", "Producto", "Categoría",
        "Unidad", "Stock actual", "Stock mínimo",
        "Stock máximo", "Estado"
    };

    configurarTabla(columnas);

    DefaultTableModel modelo =
            (DefaultTableModel) tblReporte.getModel();

    listaProductos = productoController.listarProductos();

    for (Producto producto : listaProductos) {

        modelo.addRow(new Object[]{
            producto.getIdProducto(),
            producto.getCodigo(),
            producto.getNombre(),
            producto.getCategoria().getNombre(),
            producto.getUnidadMedida(),
            producto.getStockActual(),
            producto.getStockMinimo(),
            producto.getStockMaximo(),
            producto.isActivo() ? "Activo" : "Inactivo"
        });
    }
    }
    
    
    private void generarReporteMovimientos() {

    String[] columnas = {
        "ID", "Fecha", "Tipo", "Producto", "Usuario",
        "Cantidad", "Stock anterior", "Stock posterior",
        "Observación"
    };

    configurarTabla(columnas);

    DefaultTableModel modelo =
            (DefaultTableModel) tblReporte.getModel();

    listaMovimientos = movimientoController.listarMovimientos();

    DateTimeFormatter formato =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    for (Movimiento movimiento : listaMovimientos) {

        modelo.addRow(new Object[]{
            movimiento.getIdMovimiento(),
            movimiento.getFecha().format(formato),
            movimiento.getTipo(),
            movimiento.getProducto().getNombre(),
            movimiento.getUsuario().getNombre() + " "
                    + movimiento.getUsuario().getApellido(),
            movimiento.getCantidad(),
            movimiento.getStockAnterior(),
            movimiento.getStockPosterior(),
            movimiento.getObservacion()
        });
    }
    }
    
    
    private void generarReporteAlertas() {

    String[] columnas = {
        "ID", "Código", "Producto", "Categoría",
        "Stock actual", "Stock mínimo", "Stock máximo",
        "Tipo de alerta"
    };

    configurarTabla(columnas);

    DefaultTableModel modelo =
            (DefaultTableModel) tblReporte.getModel();

    listaProductos = productoController.listarProductosConAlertas();

    for (Producto producto : listaProductos) {

        String tipoAlerta;

        if (producto.getStockActual().compareTo(
                producto.getStockMinimo()) < 0) {

            tipoAlerta = "Stock bajo";

        } else {

            tipoAlerta = "Stock excedido";
        }

        modelo.addRow(new Object[]{
            producto.getIdProducto(),
            producto.getCodigo(),
            producto.getNombre(),
            producto.getCategoria().getNombre(),
            producto.getStockActual(),
            producto.getStockMinimo(),
            producto.getStockMaximo(),
            tipoAlerta
        });
    }
    }
    
    
    private void generarReporte() {

    String tipoReporte =
            cmbTipoReporte.getSelectedItem().toString();

    try {

        switch (tipoReporte) {

            case "Inventario actual":
                generarReporteInventario();
                break;

            case "Movimientos de inventario":
                generarReporteMovimientos();
                break;

            case "Alertas de stock":
                generarReporteAlertas();
                break;

            default:
                JOptionPane.showMessageDialog(
                        this,
                        "Seleccione un tipo de reporte."
                );
                break;
        }

    } catch (RuntimeException e) {

        JOptionPane.showMessageDialog(
                this,
                "Error al generar el reporte: " + e.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE
        );
    }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        cmbTipoReporte = new javax.swing.JComboBox<>();
        btnGenerar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblReporte = new javax.swing.JTable();
        btnVolver = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("SIPADI - Reportes de inventario");
        setResizable(false);

        jLabel1.setText("REPORTE DE INVENTARIO");

        jLabel2.setText("Tipo de reporte:");

        jLabel3.setText("Resultado del reporte:");

        cmbTipoReporte.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Inventario actual", "Movimientos de inventario", "Alertas de stock" }));

        btnGenerar.setText("Generar");
        btnGenerar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGenerarActionPerformed(evt);
            }
        });

        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });

        tblReporte.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Código", "Producto", "Categoría", "Unidad", "Stock act", "Stock min", "Stock max", "Estado"
            }
        ));
        jScrollPane1.setViewportView(tblReporte);

        btnVolver.setText("Volver");
        btnVolver.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVolverActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(btnGenerar)
                            .addComponent(jLabel2))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(46, 46, 46)
                                .addComponent(btnLimpiar)
                                .addGap(45, 45, 45)
                                .addComponent(btnVolver))
                            .addGroup(layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(cmbTipoReporte, javax.swing.GroupLayout.PREFERRED_SIZE, 166, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addComponent(jLabel3))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 608, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel1)
                .addGap(23, 23, 23)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(cmbTipoReporte, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnGenerar)
                    .addComponent(btnLimpiar)
                    .addComponent(btnVolver))
                .addGap(18, 18, 18)
                .addComponent(jLabel3)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 198, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnGenerarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGenerarActionPerformed

    if (cmbTipoReporte.getSelectedItem() == null) {
        JOptionPane.showMessageDialog(
                this,
                "Seleccione un tipo de reporte.",
                "Aviso",
                JOptionPane.WARNING_MESSAGE
        );
        return;
    }

    generarReporte();

    }//GEN-LAST:event_btnGenerarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed

    configurarTabla(new String[]{
        "ID", "Código", "Producto", "Categoría",
        "Unidad", "Stock actual", "Stock mínimo",
        "Stock máximo", "Estado"
    });

    cmbTipoReporte.setSelectedIndex(0);

    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverActionPerformed

    this.dispose();
    
    }//GEN-LAST:event_btnVolverActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(FrmReportes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FrmReportes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FrmReportes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FrmReportes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FrmReportes().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnGenerar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnVolver;
    private javax.swing.JComboBox<String> cmbTipoReporte;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblReporte;
    // End of variables declaration//GEN-END:variables
}
