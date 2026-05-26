
package vista;

import conexion.CreateConnection;
import controlador.ticketcontroller;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import modelo.ticketmodel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;
import java.awt.Color;
import javax.swing.ImageIcon;
import java.awt.Image;


public class ticketvista extends javax.swing.JFrame {
    
     CreateConnection connFactory= new CreateConnection();
     ticketcontroller controller= new ticketcontroller();
     ticketcontroller control = new ticketcontroller();
     DefaultTableModel tablamodel= new DefaultTableModel(new Object[]{"ID","ID_PARTIDO","AREA","CANTIDAD_TOTAL","PRECIO","ESTADO"},0);
    
    
    public ticketvista() {
        initComponents();
        
        this.setLocationRelativeTo(null);
        combopartidos();
        tabla();
        tablaticket.setModel(tablamodel);
        colores();
        ponerFondo();
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblid_partido = new javax.swing.JLabel();
        lblarea = new javax.swing.JLabel();
        lblcantidadt = new javax.swing.JLabel();
        lblprecio = new javax.swing.JLabel();
        lblestado = new javax.swing.JLabel();
        txtcantidadt = new javax.swing.JTextField();
        txtprecio = new javax.swing.JTextField();
        btnguardar = new javax.swing.JButton();
        btneliminar = new javax.swing.JButton();
        btnmodificar = new javax.swing.JButton();
        combopartidos = new javax.swing.JComboBox<>();
        btnregresar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaticket = new javax.swing.JTable();
        comboestado = new javax.swing.JComboBox<>();
        comboarea = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblid_partido.setFont(new java.awt.Font("Stencil", 0, 12)); // NOI18N
        lblid_partido.setForeground(new java.awt.Color(255, 255, 255));
        lblid_partido.setText("ID PARTIDO:");

        lblarea.setFont(new java.awt.Font("Showcard Gothic", 0, 12)); // NOI18N
        lblarea.setForeground(new java.awt.Color(255, 255, 255));
        lblarea.setText("AREA:");

        lblcantidadt.setFont(new java.awt.Font("Showcard Gothic", 0, 12)); // NOI18N
        lblcantidadt.setForeground(new java.awt.Color(255, 255, 255));
        lblcantidadt.setText("CANTIDAD TOTAL:");

        lblprecio.setFont(new java.awt.Font("Showcard Gothic", 0, 12)); // NOI18N
        lblprecio.setForeground(new java.awt.Color(255, 255, 255));
        lblprecio.setText("PRECIO:");

        lblestado.setFont(new java.awt.Font("Showcard Gothic", 0, 12)); // NOI18N
        lblestado.setForeground(new java.awt.Color(255, 255, 255));
        lblestado.setText("ESTADO:");

        btnguardar.setFont(new java.awt.Font("Serif", 0, 12)); // NOI18N
        btnguardar.setText("GUARDAR");
        btnguardar.addActionListener(this::btnguardarActionPerformed);

        btneliminar.setFont(new java.awt.Font("Serif", 0, 12)); // NOI18N
        btneliminar.setText("ELIMINAR");
        btneliminar.addActionListener(this::btneliminarActionPerformed);

        btnmodificar.setFont(new java.awt.Font("Serif", 0, 12)); // NOI18N
        btnmodificar.setText("MODIFICAR");
        btnmodificar.addActionListener(this::btnmodificarActionPerformed);

        combopartidos.addActionListener(this::combopartidosActionPerformed);

        btnregresar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/flecha.png"))); // NOI18N
        btnregresar.addActionListener(this::btnregresarActionPerformed);

        tablaticket.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tablaticket);

        comboestado.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "DISPONIBLE", "VENDIDO", "RESERVADO" }));
        comboestado.addActionListener(this::comboestadoActionPerformed);

        comboarea.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "TRIBUNA", "PREFERENCIA", "GENERAL" }));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addGroup(layout.createSequentialGroup()
                            .addGap(52, 52, 52)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(lblcantidadt, javax.swing.GroupLayout.DEFAULT_SIZE, 139, Short.MAX_VALUE)
                                .addComponent(lblarea, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(lblid_partido, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(lblprecio, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(lblestado, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGap(66, 66, 66)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(txtprecio)
                                .addComponent(txtcantidadt)
                                .addComponent(combopartidos, 0, 334, Short.MAX_VALUE)
                                .addComponent(comboestado, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(comboarea, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                        .addGroup(layout.createSequentialGroup()
                            .addGap(67, 67, 67)
                            .addComponent(btnguardar)
                            .addGap(42, 42, 42)
                            .addComponent(btneliminar)
                            .addGap(51, 51, 51)
                            .addComponent(btnmodificar)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 191, Short.MAX_VALUE)
                            .addComponent(btnregresar, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(67, 67, 67)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 598, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(70, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblid_partido)
                    .addComponent(combopartidos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblarea)
                    .addComponent(comboarea, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblcantidadt)
                    .addComponent(txtcantidadt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(36, 36, 36)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblprecio)
                    .addComponent(txtprecio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblestado)
                    .addComponent(comboestado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(38, 38, 38)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btnguardar)
                        .addComponent(btneliminar)
                        .addComponent(btnmodificar))
                    .addComponent(btnregresar))
                .addGap(39, 39, 39)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(51, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnguardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnguardarActionPerformed
         
        
            controller.guardarRegistro( 
                Integer.parseInt(combopartidos.getSelectedItem().toString()),
                comboarea.getSelectedItem().toString(),
                Integer.parseInt(txtcantidadt.getText()),
                Integer.parseInt(txtprecio.getText()), 
                comboestado.getSelectedItem().toString()                    
            ); 
        tabla();
        
    }//GEN-LAST:event_btnguardarActionPerformed

    private void btneliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btneliminarActionPerformed
       String id=JOptionPane.showInputDialog(null,"Ingrese id para eliminar");
        controller.eliminarRegistro(
                Integer.parseInt(id)
        );  
        
        tabla();
        
        
    }//GEN-LAST:event_btneliminarActionPerformed

    private void btnmodificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnmodificarActionPerformed
        String id=JOptionPane.showInputDialog(null,"Ingrese id para actualizar");
        controller.actaulziarRegistro(
                Integer.parseInt(id),
                Integer.parseInt(combopartidos.getSelectedItem().toString()),
                comboarea.getSelectedItem().toString(),
                Integer.parseInt(txtcantidadt.getText()),
                Integer.parseInt(txtprecio.getText()),
                comboestado.getSelectedItem().toString() 
                       
        );
        
      tabla();  
    }//GEN-LAST:event_btnmodificarActionPerformed

    private void btnregresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnregresarActionPerformed
         this.dispose();
    }//GEN-LAST:event_btnregresarActionPerformed

    private void combopartidosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_combopartidosActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_combopartidosActionPerformed

    private void comboestadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_comboestadoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_comboestadoActionPerformed

    
    
   //////////////////////// 
   public void combopartidos(){
        
        String sql="select id  from partido where estado='DISPONIBLE'";
        
        try(Connection conn=connFactory.getConnection();
                PreparedStatement ps= conn.prepareStatement(sql);
                ResultSet rs=ps.executeQuery()){
                   
            
            while(rs.next()){
                combopartidos.addItem(
                        rs.getString("id")
                );
            }
            
            
        }catch(SQLException e){
            e.printStackTrace();
        }
    }
    
    
    
    
    
    
   //////////////////////// 
    
    
    public void tabla(){
        tablamodel.setRowCount(0);
        for(ticketmodel tm : controller.mostrar()){
            tablamodel.addRow(new Object[]{
                tm.getId(),
                tm.getId_partido(),
                tm.getArea(),
                tm.getCantidad_total(),
                tm.getPrecio(),
                tm.getEstado(),
                
            });
        }
    }
    public void colores() {

    // Botón GUARDAR
    btnguardar.setBackground(new Color(46, 204, 113)); // verde
    btnguardar.setForeground(Color.WHITE);
    btnguardar.setOpaque(true);
    btnguardar.setContentAreaFilled(true);
    btnguardar.setFocusPainted(false);

    // Botón ELIMINAR
    btneliminar.setBackground(new Color(231, 76, 60)); // rojo
    btneliminar.setForeground(Color.WHITE);
    btneliminar.setOpaque(true);
    btneliminar.setContentAreaFilled(true);
    btneliminar.setFocusPainted(false);

    // Botón MODIFICAR
    btnmodificar.setBackground(new Color(241, 196, 15)); // amarillo
    btnmodificar.setForeground(Color.BLACK);
    btnmodificar.setOpaque(true);
    btnmodificar.setContentAreaFilled(true);
    btnmodificar.setFocusPainted(false);

    // Botón REGRESAR
    btnregresar.setBackground(new Color(149, 165, 166)); // gris
    btnregresar.setForeground(Color.WHITE);
    btnregresar.setOpaque(true);
    btnregresar.setContentAreaFilled(true);
    btnregresar.setFocusPainted(false);
}
    public void ponerFondo() {

    ImageIcon icono = new ImageIcon(getClass().getResource("/imagenes/Copa.jpg"));

    Image imagen = icono.getImage().getScaledInstance(
            getWidth(),
            getHeight(),
            Image.SCALE_SMOOTH
    );

    javax.swing.JLabel fondo = new javax.swing.JLabel(new ImageIcon(imagen));

    fondo.setBounds(0, 0, getWidth(), getHeight());

    getLayeredPane().add(fondo, javax.swing.JLayeredPane.FRAME_CONTENT_LAYER);

    ((javax.swing.JPanel) getContentPane()).setOpaque(false);
}
    
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
       
        java.awt.EventQueue.invokeLater(() -> new ticketvista().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btneliminar;
    private javax.swing.JButton btnguardar;
    private javax.swing.JButton btnmodificar;
    private javax.swing.JButton btnregresar;
    private javax.swing.JComboBox<String> comboarea;
    private javax.swing.JComboBox<String> comboestado;
    private javax.swing.JComboBox<String> combopartidos;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblarea;
    private javax.swing.JLabel lblcantidadt;
    private javax.swing.JLabel lblestado;
    private javax.swing.JLabel lblid_partido;
    private javax.swing.JLabel lblprecio;
    private javax.swing.JTable tablaticket;
    private javax.swing.JTextField txtcantidadt;
    private javax.swing.JTextField txtprecio;
    // End of variables declaration//GEN-END:variables
}
