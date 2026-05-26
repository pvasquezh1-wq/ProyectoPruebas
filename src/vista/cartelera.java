
package vista;

import controlador.partidoscontroller;
import modelo.partidosmodel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.awt.Color;
import javax.swing.ImageIcon;
import java.awt.Image;


public class cartelera extends javax.swing.JFrame {
    
    partidoscontroller controller= new partidoscontroller();
    
    DefaultTableModel tablamodel= new DefaultTableModel(new Object[]{"ID","LOCAL","VISITANTE","FECHA","ESTADIO","CIUDAD","CAPACIDAD","ESTADO"},0);
    
   
    public cartelera() {
        initComponents();
        tabla();
        tablapartidos.setModel(tablamodel);
        this.setLocationRelativeTo(null);
        colores();
        cargarEncabezado();
        ponerFondo();
    }
     public void colores() {

    // Color del fondo de la tabla
    tablapartidos.setBackground(new Color(232, 245, 233)); // verde claro
    tablapartidos.setForeground(Color.BLACK);

    // Esto hace que se vea el color aunque la tabla tenga pocos datos
    tablapartidos.setFillsViewportHeight(true);
    jScrollPane1.getViewport().setBackground(new Color(232, 245, 233));

    // Color de las líneas
    tablapartidos.setGridColor(new Color(76, 175, 80));

    // Color cuando seleccionas una fila
    tablapartidos.setSelectionBackground(new Color(255, 224, 130));
    tablapartidos.setSelectionForeground(Color.BLACK);

    // Color del encabezado de la tabla
    tablapartidos.getTableHeader().setOpaque(false);
    tablapartidos.getTableHeader().setBackground(new Color(27, 94, 32)); // verde oscuro
    tablapartidos.getTableHeader().setForeground(Color.WHITE);
    jScrollPane1.setOpaque(false);
    jScrollPane1.getViewport().setOpaque(false);
    tablapartidos.setOpaque(false);
    tablapartidos.setFillsViewportHeight(false);
}
      public void ponerFondo() {

    java.net.URL url = getClass().getResource("/imagenes/Paises.jpg");

    if (url == null) {
        JOptionPane.showMessageDialog(this, "No se encontró la imagen Fondo.jpg");
        return;
    }

    ImageIcon icono = new ImageIcon(url);

    Image imagen = icono.getImage().getScaledInstance(
            getWidth(),
            getHeight(),
            Image.SCALE_SMOOTH
    );

    javax.swing.JLabel fondo = new javax.swing.JLabel(new ImageIcon(imagen));
    fondo.setBounds(0, 0, getWidth(), getHeight());

    getLayeredPane().add(fondo, Integer.valueOf(Integer.MIN_VALUE));

    ((javax.swing.JPanel) getContentPane()).setOpaque(false);

    repaint();
}
public void cargarEncabezado() {

    ImageIcon icono = new ImageIcon(getClass().getResource("/imagenes/Encabezado mundial 2026.jpg"));

    Image imagen = icono.getImage().getScaledInstance(
            lblEncabezado.getWidth(),
            lblEncabezado.getHeight(),
            Image.SCALE_SMOOTH
    );

    lblEncabezado.setIcon(new ImageIcon(imagen));

    // Texto encima de la imagen
    lblEncabezado.setText("CARTELERA");

    // Centrar texto sobre la imagen
    lblEncabezado.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
    lblEncabezado.setVerticalTextPosition(javax.swing.SwingConstants.CENTER);

    // Centrar todo el contenido del label
    lblEncabezado.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
    lblEncabezado.setVerticalAlignment(javax.swing.SwingConstants.CENTER);

    // Color y letra del texto
    lblEncabezado.setForeground(java.awt.Color.WHITE);
    lblEncabezado.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 32));
}
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        tablapartidos = new javax.swing.JTable();
        lblEncabezado = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        tablapartidos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tablapartidos);

        lblEncabezado.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/Encabezado mundial 2026.jpg"))); // NOI18N

        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/flecha.png"))); // NOI18N
        jButton1.addActionListener(this::jButton1ActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 725, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 52, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(394, 394, 394))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(lblEncabezado, javax.swing.GroupLayout.PREFERRED_SIZE, 622, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(87, 87, 87))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblEncabezado, javax.swing.GroupLayout.PREFERRED_SIZE, 189, Short.MAX_VALUE)
                .addGap(21, 21, 21)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 365, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jButton1)
                .addGap(14, 14, 14))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        
        this.dispose();
        
    }//GEN-LAST:event_jButton1ActionPerformed

     public void tabla(){
        tablamodel.setRowCount(0);
        for(partidosmodel sm : controller.mostrar()){
            tablamodel.addRow(new Object[]{
                sm.getId(),
                sm.getElocal(),
                sm.getEvisitante(),
                sm.getFec(),
                sm.getEst(),
                sm.getCiu(),
                sm.getCap(),
                sm.getSta(),
                
            });
        }
    }
     
    public static void main(String args[]) {
       
        java.awt.EventQueue.invokeLater(() -> new cartelera().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblEncabezado;
    private javax.swing.JTable tablapartidos;
    // End of variables declaration//GEN-END:variables
}
