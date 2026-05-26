
package vista;

import controlador.clientescontroller;
import modelo.clientesmodel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.awt.Color;
import javax.swing.ImageIcon;
import java.awt.Image;


public class clientesvista extends javax.swing.JFrame {
    
    
    clientescontroller controller= new clientescontroller();
    DefaultTableModel tablamodel= new DefaultTableModel(new Object[]{"ID","NOMBRE","APELLIDO","TELEFONO","EMAIL","DIRECCION"},0);
     
    
    public clientesvista() {
        initComponents();
        tabla();
        tablaclientes.setModel(tablamodel);  
        this.setLocationRelativeTo(null);
        colores();
        cargarEncabezado();
        ponerFondo();
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        nombre = new javax.swing.JLabel();
        apellido = new javax.swing.JLabel();
        telefono = new javax.swing.JLabel();
        email = new javax.swing.JLabel();
        direccion = new javax.swing.JLabel();
        txtnombre = new javax.swing.JTextField();
        txtapellido = new javax.swing.JTextField();
        txttelefono = new javax.swing.JTextField();
        txtemail = new javax.swing.JTextField();
        txtdireccion = new javax.swing.JTextField();
        btnguardar = new javax.swing.JButton();
        btneliminar = new javax.swing.JButton();
        btnmodificar = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tablaclientes = new javax.swing.JTable();
        btnbuscar = new javax.swing.JButton();
        btnregrsar = new javax.swing.JButton();
        lblEncabezado = new javax.swing.JLabel();

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(jTable1);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(255, 255, 153));
        setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        nombre.setFont(new java.awt.Font("SimSun", 0, 12)); // NOI18N
        nombre.setText("NOMBRE:");

        apellido.setFont(new java.awt.Font("SimSun", 0, 12)); // NOI18N
        apellido.setText("APELLIDO:");

        telefono.setFont(new java.awt.Font("SimSun", 0, 12)); // NOI18N
        telefono.setText("TELEFONO:");

        email.setFont(new java.awt.Font("SimSun", 0, 12)); // NOI18N
        email.setText("EMAIL: ");

        direccion.setFont(new java.awt.Font("SimSun", 0, 12)); // NOI18N
        direccion.setText("DIRECCION:");

        btnguardar.setFont(new java.awt.Font("Tempus Sans ITC", 0, 12)); // NOI18N
        btnguardar.setText("GUARDAR");
        btnguardar.addActionListener(this::btnguardarActionPerformed);

        btneliminar.setFont(new java.awt.Font("Tempus Sans ITC", 0, 12)); // NOI18N
        btneliminar.setText("ELIMINAR");
        btneliminar.addActionListener(this::btneliminarActionPerformed);

        btnmodificar.setFont(new java.awt.Font("Tempus Sans ITC", 0, 12)); // NOI18N
        btnmodificar.setText("MODIFICAR");
        btnmodificar.addActionListener(this::btnmodificarActionPerformed);

        tablaclientes.setFont(new java.awt.Font("Serif", 0, 12)); // NOI18N
        tablaclientes.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane2.setViewportView(tablaclientes);

        btnbuscar.setFont(new java.awt.Font("Tempus Sans ITC", 0, 12)); // NOI18N
        btnbuscar.setText("BUSCAR");
        btnbuscar.addActionListener(this::btnbuscarActionPerformed);

        btnregrsar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/flecha.png"))); // NOI18N
        btnregrsar.addActionListener(this::btnregrsarActionPerformed);

        lblEncabezado.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/Encabezado mundial 2026.jpg"))); // NOI18N

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(13, 13, 13)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblEncabezado)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(nombre, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(telefono, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(direccion, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(txttelefono, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 180, Short.MAX_VALUE)
                                    .addComponent(txtnombre, javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtdireccion))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(apellido, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(email, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(11, 11, 11)
                                .addComponent(btneliminar)
                                .addGap(50, 50, 50)
                                .addComponent(btnguardar)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 36, Short.MAX_VALUE)
                                .addComponent(btnmodificar)
                                .addGap(12, 12, 12)))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtemail, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtapellido, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(28, 28, 28)
                                .addComponent(btnbuscar)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnregrsar, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addContainerGap(48, Short.MAX_VALUE))))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 563, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(33, 33, 33))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(lblEncabezado, javax.swing.GroupLayout.PREFERRED_SIZE, 290, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(nombre)
                    .addComponent(txtnombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(apellido)
                    .addComponent(txtapellido, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(telefono)
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(direccion)
                            .addComponent(txtdireccion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(txttelefono, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(email)
                        .addComponent(txtemail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(23, 23, 23)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btneliminar)
                        .addComponent(btnguardar)
                        .addComponent(btnmodificar)
                        .addComponent(btnbuscar))
                    .addComponent(btnregrsar))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 196, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(56, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    
    
    
    private void btnguardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnguardarActionPerformed
        
        controller.guardarRegistro(
                txtnombre.getText(),
                txtapellido.getText(),
                Integer.parseInt(txttelefono.getText()),
                txtemail.getText(),
                txtdireccion.getText()
                       
        );
        txtnombre.setText("");
        txtapellido.setText("");
        txttelefono.setText("");
        txtemail.setText("");
        txtdireccion.setText("");
        tabla();
    }//GEN-LAST:event_btnguardarActionPerformed
    public void colores() {

    // Fondo de la ventana
    getContentPane().setBackground(new Color(245, 247, 250));
    
    // Colores de etiquetas
    nombre.setForeground(new Color(52, 73, 94));
    apellido.setForeground(new Color(52, 73, 94));
    telefono.setForeground(new Color(52, 73, 94));
    email.setForeground(new Color(52, 73, 94));
    direccion.setForeground(new Color(52, 73, 94));

    // Colores de botones
    btnguardar.setBackground(new Color(46, 204, 113));
    btnguardar.setForeground(Color.WHITE);

    btneliminar.setBackground(new Color(231, 76, 60));
    btneliminar.setForeground(Color.WHITE);

    btnmodificar.setBackground(new Color(241, 196, 15));
    btnmodificar.setForeground(Color.BLACK);

    btnbuscar.setBackground(new Color(52, 152, 219));
    btnbuscar.setForeground(Color.WHITE);

    btnregrsar.setBackground(new Color(149, 165, 166));
    btnregrsar.setForeground(Color.WHITE);

    // Colores de cajas de texto
    txtnombre.setBackground(Color.WHITE);
    txtapellido.setBackground(Color.WHITE);
    txttelefono.setBackground(Color.WHITE);
    txtemail.setBackground(Color.WHITE);
    txtdireccion.setBackground(Color.WHITE);

    // Color de tabla
    tablaclientes.setBackground(Color.WHITE);
    tablaclientes.setGridColor(new Color(220, 220, 220));
    tablaclientes.setSelectionBackground(new Color(174, 214, 241));
    tablaclientes.setSelectionForeground(Color.BLACK);

    // Color del encabezado de la tabla
    tablaclientes.getTableHeader().setBackground(new Color(52, 73, 94));
    tablaclientes.getTableHeader().setForeground(Color.WHITE);
}
    private void btneliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btneliminarActionPerformed
       
       String id=JOptionPane.showInputDialog(null,"Ingrese id a eliminar");
        controller.eliminarRegistro(
                Integer.parseInt(id)
                
        ); 
       tabla();    
    }//GEN-LAST:event_btneliminarActionPerformed

    private void btnmodificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnmodificarActionPerformed
      
        String id=JOptionPane.showInputDialog(null,"Ingrese id a actualizar");
        controller.actaulziarRegistro(
                Integer.parseInt(id),
                txtnombre.getText(),
                txtapellido.getText(),
                Integer.parseInt(txttelefono.getText()),
                txtemail.getText(),
                txtdireccion.getText()
                       
        );
        tabla();
    }//GEN-LAST:event_btnmodificarActionPerformed

    private void btnbuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnbuscarActionPerformed

        String nombre=JOptionPane.showInputDialog(null,"Ingrese nombre a buscar");
        buscar(nombre);  
        
    }//GEN-LAST:event_btnbuscarActionPerformed

    private void btnregrsarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnregrsarActionPerformed
        
        this.dispose();
        
    }//GEN-LAST:event_btnregrsarActionPerformed

    
    
    
    ////////////////////////////////////////////////////////////////////////////
    
    
    public void buscar(String nombre){
        tablamodel.setRowCount(0);
        for(clientesmodel cm : controller.buscar(nombre)){
            tablamodel.addRow(new Object[]{
                cm.getId(),
                cm.getNombre(),
                cm.getApellido(),
                cm.getTelefono(),
                cm.getEmail(),
                cm.getDireccion(),        
            });
        }    
    }
    
    
    public void tabla(){
        tablamodel.setRowCount(0);
        for(clientesmodel cm : controller.mostrar()){
            tablamodel.addRow(new Object[]{
                cm.getId(),
                cm.getNombre(),
                cm.getApellido(),
                cm.getTelefono(),
                cm.getEmail(),
                cm.getDireccion(),    
            });
        }
    }
    
    
    
    public static void main(String args[])
    {
       
        java.awt.EventQueue.invokeLater(() -> new clientesvista().setVisible(true));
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
    lblEncabezado.setText("GESTIÓN DE CLIENTES");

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
   public void ponerFondo() {

    ImageIcon icono = new ImageIcon(getClass().getResource("/imagenes/Paises.jpg"));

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

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel apellido;
    private javax.swing.JButton btnbuscar;
    private javax.swing.JButton btneliminar;
    private javax.swing.JButton btnguardar;
    private javax.swing.JButton btnmodificar;
    private javax.swing.JButton btnregrsar;
    private javax.swing.JLabel direccion;
    private javax.swing.JLabel email;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JLabel lblEncabezado;
    private javax.swing.JLabel nombre;
    private javax.swing.JTable tablaclientes;
    private javax.swing.JLabel telefono;
    private javax.swing.JTextField txtapellido;
    private javax.swing.JTextField txtdireccion;
    private javax.swing.JTextField txtemail;
    private javax.swing.JTextField txtnombre;
    private javax.swing.JTextField txttelefono;
    // End of variables declaration//GEN-END:variables
}
