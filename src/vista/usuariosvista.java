
package vista;

import controlador.usuarioscontroller;
import modelo.usuariosmodel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.clientesmodel;
import java.awt.Color;
import javax.swing.ImageIcon;
import java.awt.Image;


public class usuariosvista extends javax.swing.JFrame {
    
    
    usuarioscontroller controller = new usuarioscontroller();
    DefaultTableModel tablamodel= new DefaultTableModel(new Object[]{"ID","USUARIO","CONTRASEÑA","ROL","ESTADO"},0);
     
    
    public usuariosvista() {
        initComponents();
        tabla();
        tablausuarios.setModel(tablamodel);
        this.setLocationRelativeTo(null); //PARA CENTRAR LA PANTALLITA
        cargarEncabezado();
        colores();
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblusuario = new javax.swing.JLabel();
        lblcontraseña = new javax.swing.JLabel();
        lblrol = new javax.swing.JLabel();
        lblestado = new javax.swing.JLabel();
        txtusuario = new javax.swing.JTextField();
        txtcontraseña = new javax.swing.JTextField();
        btnguardar = new javax.swing.JButton();
        btneliminar = new javax.swing.JButton();
        btnactualizar = new javax.swing.JButton();
        btnregresar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablausuarios = new javax.swing.JTable();
        txtrol = new javax.swing.JComboBox<>();
        txtestado = new javax.swing.JComboBox<>();
        lblEncabezado = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblusuario.setFont(new java.awt.Font("SimSun", 0, 12)); // NOI18N
        lblusuario.setText("USUARIO:");

        lblcontraseña.setFont(new java.awt.Font("SimSun", 0, 12)); // NOI18N
        lblcontraseña.setText("CONTRASEÑA:");

        lblrol.setFont(new java.awt.Font("SimSun", 0, 12)); // NOI18N
        lblrol.setText("PUESTO:");

        lblestado.setFont(new java.awt.Font("SimSun", 0, 12)); // NOI18N
        lblestado.setText("ESTADO: ");

        btnguardar.setFont(new java.awt.Font("Serif", 0, 12)); // NOI18N
        btnguardar.setText("GUARDAR");
        btnguardar.addActionListener(this::btnguardarActionPerformed);

        btneliminar.setFont(new java.awt.Font("Serif", 0, 12)); // NOI18N
        btneliminar.setText("ELIMINAR");
        btneliminar.addActionListener(this::btneliminarActionPerformed);

        btnactualizar.setFont(new java.awt.Font("Serif", 0, 12)); // NOI18N
        btnactualizar.setText("ACTUALIZAR");
        btnactualizar.addActionListener(this::btnactualizarActionPerformed);

        btnregresar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/flecha.png"))); // NOI18N
        btnregresar.addActionListener(this::btnregresarActionPerformed);

        tablausuarios.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tablausuarios);

        txtrol.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "ADMIN", "VENDEDOR" }));

        txtestado.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "ACTIVO", "INACTIVO" }));

        lblEncabezado.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblEncabezado.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/Encabezado mundial 2026.jpg"))); // NOI18N

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(btnregresar, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addGroup(layout.createSequentialGroup()
                                    .addGap(54, 54, 54)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(lblcontraseña, javax.swing.GroupLayout.DEFAULT_SIZE, 87, Short.MAX_VALUE)
                                            .addComponent(lblusuario, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(lblrol, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(lblestado, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                        .addComponent(btnguardar))
                                    .addGap(57, 57, 57)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(layout.createSequentialGroup()
                                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                                .addComponent(txtusuario)
                                                .addComponent(txtcontraseña, javax.swing.GroupLayout.DEFAULT_SIZE, 140, Short.MAX_VALUE)
                                                .addComponent(txtrol, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(txtestado, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                            .addGap(0, 0, Short.MAX_VALUE))
                                        .addGroup(layout.createSequentialGroup()
                                            .addComponent(btneliminar)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(btnactualizar)
                                            .addGap(20, 20, 20))))
                                .addGroup(layout.createSequentialGroup()
                                    .addGap(17, 17, 17)
                                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(0, 10, Short.MAX_VALUE))
                    .addComponent(lblEncabezado, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblEncabezado, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblusuario)
                    .addComponent(txtusuario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblcontraseña)
                    .addComponent(txtcontraseña, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblrol)
                    .addComponent(txtrol, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblestado)
                    .addComponent(txtestado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnguardar)
                    .addComponent(btneliminar)
                    .addComponent(btnactualizar))
                .addGap(35, 35, 35)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 292, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnregresar, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    
    
    
    
    private void btnguardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnguardarActionPerformed
        controller.guardarRegistro(
                txtusuario.getText(),
                txtcontraseña.getText(),
                txtrol.getSelectedItem().toString(),
                txtestado.getSelectedItem().toString()
                       
        );
        limpiardatos();
        tabla(); 
    }//GEN-LAST:event_btnguardarActionPerformed

    private void btneliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btneliminarActionPerformed
       
        String id=JOptionPane.showInputDialog(null,"Ingrese id a eliminar");
        controller.eliminarRegistro(
                Integer.parseInt(id)
                
        ); 
        tabla();
    }//GEN-LAST:event_btneliminarActionPerformed

    private void btnactualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnactualizarActionPerformed
       
        String id=JOptionPane.showInputDialog(null,"Ingrese id a actualizar");
        controller.actualizarRegristro(
                Integer.parseInt(id),
                txtusuario.getText(),
                txtcontraseña.getText(),
                txtrol.getSelectedItem().toString(),
                txtestado.getSelectedItem().toString()
                       
        );
        limpiardatos();
        tabla();   
    }//GEN-LAST:event_btnactualizarActionPerformed

    private void btnregresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnregresarActionPerformed
       
        this.dispose(); // PARA REGRESAR A LA PANTALLA ANTERIOR
         
    }//GEN-LAST:event_btnregresarActionPerformed

    public void limpiardatos(){
        txtusuario.setText("");
        txtcontraseña.setText("");
    }
    
    
    ////////////////////////////////////////////////////////////////////////////
    
    
    
    public void tabla(){
        tablamodel.setRowCount(0);
        for(usuariosmodel UsarioM : controller.mostrar()){
            tablamodel.addRow(new Object[]{
                UsarioM.getId(),
                UsarioM.getUsername(),
                UsarioM.getPassword(),
                UsarioM.getRol(),
                UsarioM.getEstado()     
            });
        }
    }
    
    public void colores() {

    // GUARDAR
    btnguardar.setBackground(new Color(46, 204, 113)); // verde
    btnguardar.setForeground(Color.WHITE);
    btnguardar.setOpaque(true);
    btnguardar.setContentAreaFilled(true);
    btnguardar.setFocusPainted(false);

    // ELIMINAR
    btneliminar.setBackground(new Color(231, 76, 60)); // rojo
    btneliminar.setForeground(Color.WHITE);
    btneliminar.setOpaque(true);
    btneliminar.setContentAreaFilled(true);
    btneliminar.setFocusPainted(false);

    // ACTUALIZAR
    btnactualizar.setBackground(new Color(241, 196, 15)); // amarillo
    btnactualizar.setForeground(Color.BLACK);
    btnactualizar.setOpaque(true);
    btnactualizar.setContentAreaFilled(true);
    btnactualizar.setFocusPainted(false);

    // REGRESAR
    btnregresar.setBackground(new Color(149, 165, 166)); // gris
    btnregresar.setForeground(Color.WHITE);
    btnregresar.setOpaque(true);
    btnregresar.setContentAreaFilled(true);
    btnregresar.setFocusPainted(false);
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
    lblEncabezado.setText("USUARIOS");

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
    
    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(() -> new usuariosvista().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnactualizar;
    private javax.swing.JButton btneliminar;
    private javax.swing.JButton btnguardar;
    private javax.swing.JButton btnregresar;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblEncabezado;
    private javax.swing.JLabel lblcontraseña;
    private javax.swing.JLabel lblestado;
    private javax.swing.JLabel lblrol;
    private javax.swing.JLabel lblusuario;
    private javax.swing.JTable tablausuarios;
    private javax.swing.JTextField txtcontraseña;
    private javax.swing.JComboBox<String> txtestado;
    private javax.swing.JComboBox<String> txtrol;
    private javax.swing.JTextField txtusuario;
    // End of variables declaration//GEN-END:variables
}
