
package vista;
import controlador.partidoscontroller;
import modelo.partidosmodel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.awt.Color;
import javax.swing.ImageIcon;
import java.awt.Image;


public class partidosvista extends javax.swing.JFrame {
    
    partidoscontroller controller= new partidoscontroller();
    
    DefaultTableModel tablamodel= new DefaultTableModel(new Object[]{"ID","LOCAL","VISITANTE","FECHA","ESTADIO","CIUDAD","CAPACIDAD","ESTADO"},0);
    
    public partidosvista() {
        initComponents();
        tabla();
        tablapartidos.setModel(tablamodel);
        this.setLocationRelativeTo(null);
        colores();
        ponerFondo();
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        local = new javax.swing.JLabel();
        vicitante = new javax.swing.JLabel();
        fecha = new javax.swing.JLabel();
        estado = new javax.swing.JLabel();
        estadio = new javax.swing.JLabel();
        ciudad = new javax.swing.JLabel();
        capacidad = new javax.swing.JLabel();
        txtlocal = new javax.swing.JTextField();
        titulo = new javax.swing.JToggleButton();
        txtvisitante = new javax.swing.JTextField();
        txtfecha = new javax.swing.JTextField();
        txtestadio = new javax.swing.JTextField();
        txtciudad = new javax.swing.JTextField();
        txtcapacidad = new javax.swing.JTextField();
        txtestado = new javax.swing.JTextField();
        btnguardar = new javax.swing.JButton();
        btneliminar = new javax.swing.JButton();
        btnactualizar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablapartidos = new javax.swing.JTable();
        btnbuscar = new javax.swing.JButton();
        btnregresar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        local.setFont(new java.awt.Font("Showcard Gothic", 0, 12)); // NOI18N
        local.setText("EQUIPO LOCAL:");

        vicitante.setFont(new java.awt.Font("Showcard Gothic", 0, 12)); // NOI18N
        vicitante.setText("EQUIPO VICITANTE:");

        fecha.setFont(new java.awt.Font("Showcard Gothic", 0, 12)); // NOI18N
        fecha.setText("FECHA Y HORA:");

        estado.setFont(new java.awt.Font("Showcard Gothic", 0, 12)); // NOI18N
        estado.setText("ESTADO:");

        estadio.setFont(new java.awt.Font("Showcard Gothic", 0, 12)); // NOI18N
        estadio.setText("ESTADIO: ");

        ciudad.setFont(new java.awt.Font("Showcard Gothic", 0, 12)); // NOI18N
        ciudad.setText("CIUDAD: ");

        capacidad.setFont(new java.awt.Font("Showcard Gothic", 0, 12)); // NOI18N
        capacidad.setText("CAPACIDAD DEL ESTADIO:");

        txtlocal.addActionListener(this::txtlocalActionPerformed);

        titulo.setFont(new java.awt.Font("Stencil", 0, 18)); // NOI18N
        titulo.setText("GESTIÓN DE PARTIDOS");
        titulo.addActionListener(this::tituloActionPerformed);

        btnguardar.setFont(new java.awt.Font("Serif", 0, 12)); // NOI18N
        btnguardar.setText("GUARDAR");
        btnguardar.addActionListener(this::btnguardarActionPerformed);

        btneliminar.setFont(new java.awt.Font("Serif", 0, 12)); // NOI18N
        btneliminar.setText("ELIMINAR");
        btneliminar.addActionListener(this::btneliminarActionPerformed);

        btnactualizar.setFont(new java.awt.Font("Serif", 0, 12)); // NOI18N
        btnactualizar.setText("ACTUALIZAR");
        btnactualizar.addActionListener(this::btnactualizarActionPerformed);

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

        btnbuscar.setFont(new java.awt.Font("Serif", 0, 12)); // NOI18N
        btnbuscar.setText("BUSCAR");
        btnbuscar.addActionListener(this::btnbuscarActionPerformed);

        btnregresar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/flecha.png"))); // NOI18N
        btnregresar.addActionListener(this::btnregresarActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 852, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(76, 76, 76)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(estado, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(capacidad)
                            .addComponent(ciudad, javax.swing.GroupLayout.PREFERRED_SIZE, 143, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(estadio, javax.swing.GroupLayout.PREFERRED_SIZE, 143, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(fecha, javax.swing.GroupLayout.PREFERRED_SIZE, 143, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(vicitante)
                            .addComponent(local, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtlocal)
                    .addComponent(txtvisitante)
                    .addComponent(txtfecha)
                    .addComponent(txtestadio)
                    .addComponent(txtciudad)
                    .addComponent(txtcapacidad)
                    .addComponent(txtestado, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnguardar, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnactualizar))
                        .addGap(46, 46, 46)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btneliminar, javax.swing.GroupLayout.DEFAULT_SIZE, 99, Short.MAX_VALUE)
                            .addComponent(btnbuscar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(16, 16, 16))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(btnregresar, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(96, 96, 96))))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(titulo, javax.swing.GroupLayout.PREFERRED_SIZE, 297, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(278, 278, 278))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(titulo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 27, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(local)
                    .addComponent(txtlocal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(vicitante)
                            .addComponent(txtvisitante, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btneliminar)
                            .addComponent(btnguardar))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(11, 11, 11)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(txtfecha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(fecha))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(txtestadio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(estadio)))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(30, 30, 30)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(btnactualizar)
                                    .addComponent(btnbuscar))))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtciudad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(ciudad, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtcapacidad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(capacidad))
                        .addGap(12, 12, 12))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(btnregresar)
                        .addGap(33, 33, 33)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtestado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(estado))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(38, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void tituloActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tituloActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tituloActionPerformed

    private void txtlocalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtlocalActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtlocalActionPerformed

    private void btnguardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnguardarActionPerformed
        
        controller.guardarRegistro(
                txtlocal.getText(),
                txtvisitante.getText(),
                txtfecha.getText(),
                txtestadio.getText(),
                txtciudad.getText(),
                Integer.parseInt(txtcapacidad.getText()),
                txtestado.getText()
                       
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

    private void btnactualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnactualizarActionPerformed
        String id=JOptionPane.showInputDialog(null,"Ingrese id para actualizar");
        controller.actaulziarRegistro(
                Integer.parseInt(id),
                txtlocal.getText(),
                txtvisitante.getText(),
                txtfecha.getText(),
                txtestadio.getText(),
                txtciudad.getText(),
                Integer.parseInt(txtcapacidad.getText()),
                txtestado.getText()
        );  
        tabla();
    }//GEN-LAST:event_btnactualizarActionPerformed

    private void btnbuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnbuscarActionPerformed
        String id=JOptionPane.showInputDialog(null,"Ingrese id a buscar");
        buscar(Integer.parseInt(id));  
         
    }//GEN-LAST:event_btnbuscarActionPerformed

    private void btnregresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnregresarActionPerformed
        this.dispose();
    }//GEN-LAST:event_btnregresarActionPerformed

    
    public void buscar(int id){
        tablamodel.setRowCount(0);
        for(partidosmodel sm : controller.buscar(id)){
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
    public void colores() {

    // Fondo de la ventana
    getContentPane().setBackground(new Color(240, 244, 248));

    // Título
    titulo.setBackground(new Color(25, 55, 109));
    titulo.setForeground(Color.WHITE);
    titulo.setOpaque(true);
    titulo.setFocusPainted(false);
    titulo.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 16));

    // Botón GUARDAR
    btnguardar.setBackground(new Color(46, 204, 113));
    btnguardar.setForeground(Color.WHITE);
    btnguardar.setOpaque(true);
    btnguardar.setFocusPainted(false);

    // Botón ELIMINAR
    btneliminar.setBackground(new Color(231, 76, 60));
    btneliminar.setForeground(Color.WHITE);
    btneliminar.setOpaque(true);
    btneliminar.setFocusPainted(false);

    // Botón ACTUALIZAR
    btnactualizar.setBackground(new Color(241, 196, 15));
    btnactualizar.setForeground(Color.BLACK);
    btnactualizar.setOpaque(true);
    btnactualizar.setFocusPainted(false);

    // Botón BUSCAR
    btnbuscar.setBackground(new Color(52, 152, 219));
    btnbuscar.setForeground(Color.WHITE);
    btnbuscar.setOpaque(true);
    btnbuscar.setFocusPainted(false);

    // Botón REGRESAR
    btnregresar.setBackground(new Color(149, 165, 166));
    btnregresar.setForeground(Color.WHITE);
    btnregresar.setOpaque(true);
    btnregresar.setFocusPainted(false);

    // Labels
    local.setForeground(new Color(44, 62, 80));
    vicitante.setForeground(new Color(44, 62, 80));
    fecha.setForeground(new Color(44, 62, 80));
    estadio.setForeground(new Color(44, 62, 80));
    ciudad.setForeground(new Color(44, 62, 80));
    capacidad.setForeground(new Color(44, 62, 80));
    estado.setForeground(new Color(44, 62, 80));

    // Cajas de texto
    txtlocal.setBackground(Color.WHITE);
    txtvisitante.setBackground(Color.WHITE);
    txtfecha.setBackground(Color.WHITE);
    txtestadio.setBackground(Color.WHITE);
    txtciudad.setBackground(Color.WHITE);
    txtcapacidad.setBackground(Color.WHITE);
    txtestado.setBackground(Color.WHITE);

    // Tabla
    tablapartidos.setBackground(new Color(232, 245, 233));
    tablapartidos.setForeground(Color.BLACK);
    tablapartidos.setGridColor(new Color(76, 175, 80));
    tablapartidos.setSelectionBackground(new Color(255, 224, 130));
    tablapartidos.setSelectionForeground(Color.BLACK);
    tablapartidos.setFillsViewportHeight(true);

    // Fondo del scroll de la tabla
    jScrollPane1.getViewport().setBackground(new Color(232, 245, 233));

    // Encabezado de la tabla
    tablapartidos.getTableHeader().setOpaque(false);
    tablapartidos.getTableHeader().setBackground(new Color(27, 94, 32));
    tablapartidos.getTableHeader().setForeground(Color.WHITE);
    tablapartidos.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));
}
    
    public static void main(String args[]) {
       
        java.awt.EventQueue.invokeLater(() -> new partidosvista().setVisible(true));
    }
 
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnactualizar;
    private javax.swing.JButton btnbuscar;
    private javax.swing.JButton btneliminar;
    private javax.swing.JButton btnguardar;
    private javax.swing.JButton btnregresar;
    private javax.swing.JLabel capacidad;
    private javax.swing.JLabel ciudad;
    private javax.swing.JLabel estadio;
    private javax.swing.JLabel estado;
    private javax.swing.JLabel fecha;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel local;
    private javax.swing.JTable tablapartidos;
    private javax.swing.JToggleButton titulo;
    private javax.swing.JTextField txtcapacidad;
    private javax.swing.JTextField txtciudad;
    private javax.swing.JTextField txtestadio;
    private javax.swing.JTextField txtestado;
    private javax.swing.JTextField txtfecha;
    private javax.swing.JTextField txtlocal;
    private javax.swing.JTextField txtvisitante;
    private javax.swing.JLabel vicitante;
    // End of variables declaration//GEN-END:variables
}
