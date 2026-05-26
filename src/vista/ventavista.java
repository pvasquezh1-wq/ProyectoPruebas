package vista;

import java.sql.*;
import conexion.CreateConnection;
import controlador.ventacontroller;
import modelo.ventamodel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;


public class ventavista extends javax.swing.JFrame {
    
    CreateConnection connFactory= new CreateConnection();
    ventacontroller controller = new ventacontroller();
    
    DefaultTableModel tablamodel= new DefaultTableModel(new Object[]{"NO. VENTA","FECHA_COMPRA","NOMBRE_CLIENTE","NOMBRE_VENDEDOR","PARTIDO","AREA","CANTIDAD"},0);
    
    
    
    public ventavista() {
        initComponents();
        tablaventa.setModel(tablamodel);
        clientescombo(); // colocamos los metodos en el contructor para que se ejecunten de primero
        vendedorcombo();
        partidoscombo();
        partidoscombo.addActionListener(this::partidoscomboActionPerformed); // cuando se cambia de partido actualiza las areas XD
        areacombo();
        tabla();
        
        
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        combocliente = new javax.swing.JComboBox<>();
        combousuario = new javax.swing.JComboBox<>();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaventa = new javax.swing.JTable();
        lblid_partido = new javax.swing.JLabel();
        btnguardar = new javax.swing.JButton();
        partidoscombo = new javax.swing.JComboBox<>();
        btnregresar = new javax.swing.JButton();
        lblcantidad = new javax.swing.JLabel();
        txtcantidad = new javax.swing.JTextField();
        lblarea = new javax.swing.JLabel();
        areacombo = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("CLIENTE:");

        jLabel2.setText("VENDEDOR:");

        tablaventa.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tablaventa);

        lblid_partido.setText("ID PARTIDO:");

        btnguardar.setText("GUARDAR");
        btnguardar.addActionListener(this::btnguardarActionPerformed);

        btnregresar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/flecha.png"))); // NOI18N
        btnregresar.addActionListener(this::btnregresarActionPerformed);

        lblcantidad.setText("NUMERO DE TIKET:");

        lblarea.setText("AREA:");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(17, 17, 17)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 75, Short.MAX_VALUE)
                                    .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, 75, Short.MAX_VALUE)
                                    .addComponent(lblarea, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGap(35, 35, 35)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(combocliente, 0, 131, Short.MAX_VALUE)
                                    .addComponent(combousuario, 0, 131, Short.MAX_VALUE)
                                    .addComponent(areacombo, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGap(78, 78, 78)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(lblid_partido)
                                        .addGap(18, 18, 18)
                                        .addComponent(partidoscombo, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(lblcantidad)
                                        .addGap(18, 18, 18)
                                        .addComponent(txtcantidad, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE))))
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 723, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(283, 283, 283)
                        .addComponent(btnguardar, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(95, 95, 95)
                        .addComponent(btnregresar, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(28, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(46, 46, 46)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(combocliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1)
                    .addComponent(lblid_partido)
                    .addComponent(partidoscombo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(combousuario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel2))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblcantidad)
                        .addComponent(txtcantidad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblarea)
                    .addComponent(areacombo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(51, 51, 51)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 236, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnguardar, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnregresar, javax.swing.GroupLayout.Alignment.TRAILING))
                .addContainerGap(85, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnguardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnguardarActionPerformed
        controller.guardarRegistro(  
        combocliente.getSelectedItem().toString(),
        combousuario.getSelectedItem().toString(),
        Integer.parseInt(partidoscombo.getSelectedItem().toString()),
        areacombo.getSelectedItem().toString(),
        Integer.parseInt(txtcantidad.getText())
    );

    tabla();
    areacombo();
    }    
    
    
    
    
    
    
    // combo para buscar por nombre en la tabla de cliente
    public void clientescombo(){
        
        String sql="select nombre  from cliente";
        
        try(Connection conn=connFactory.getConnection();
                PreparedStatement ps= conn.prepareStatement(sql);
                ResultSet rs=ps.executeQuery()){
                   
            
            while(rs.next()){
                combocliente.addItem(
                        rs.getString("nombre")
                );
            }
            
            
        }catch(SQLException e){
            e.printStackTrace();
        }
    }
    
    
    //combo para buscar por nombre en la tabla usuario
    public void vendedorcombo(){
        
        String sql="select username from usuario where estado='ACTIVO'";
        
        try(Connection conn=connFactory.getConnection();
                PreparedStatement ps= conn.prepareStatement(sql);
                ResultSet rs=ps.executeQuery()){
                 
            while(rs.next()){
                combousuario.addItem(
                        rs.getString("username")
                );
            }
            
            
        }catch(SQLException e){
            e.printStackTrace();
        }
    }//GEN-LAST:event_btnguardarActionPerformed

    
    // boton para regresar a una pantalla anterior
    private void btnregresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnregresarActionPerformed

        this.dispose();

    }//GEN-LAST:event_btnregresarActionPerformed

    
    // evento del combo de partidos
        private void partidoscomboActionPerformed(java.awt.event.ActionEvent evt) {                                              
        areacombo();
}
    
        
    //combo para buscar el id de los partidos
    public void partidoscombo(){
        String sql="select id from partido where estado='DISPONIBLE'";
        
        try(Connection conn=connFactory.getConnection();
                PreparedStatement ps= conn.prepareStatement(sql);
                ResultSet rs=ps.executeQuery()){
                 
            while(rs.next()){
                partidoscombo.addItem(
                        rs.getString("id")
                );
            }
            
            
        }catch(SQLException e){
            e.printStackTrace();
        }
       
    }
    
    
    //combo para buscar el area de los partidos
    public void areacombo(){
        
        areacombo.removeAllItems();

       String sql = "select area from ticket where estado='DISPONIBLE' and id_partido = ?";
        
        try(Connection conn = connFactory.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)){
        
        ps.setInt(1, Integer.parseInt(partidoscombo.getSelectedItem().toString()));
        
        ResultSet rs = ps.executeQuery();
                 
        while(rs.next()){
            areacombo.addItem(rs.getString("area"));
        }
            
    }catch(SQLException e){
        e.printStackTrace();
    }
    }
                                           

    // tabla para mostrar los datos
    public void tabla(){
        tablamodel.setRowCount(0);
        for(ventamodel vm : controller.mostrar()){
            tablamodel.addRow(new Object[]{
                vm.getId(),
                vm.getFecha_compra(),
                vm.getNombre_cliente(),
                vm.getNombre_usuario(),
                vm.getId_partido(),
                vm.getArea(),
                vm.getCantidad()
            });
        }
    }
    
    
    
    
    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> new ventavista().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> areacombo;
    private javax.swing.JButton btnguardar;
    private javax.swing.JButton btnregresar;
    private javax.swing.JComboBox<String> combocliente;
    private javax.swing.JComboBox<String> combousuario;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblarea;
    private javax.swing.JLabel lblcantidad;
    private javax.swing.JLabel lblid_partido;
    private javax.swing.JComboBox<String> partidoscombo;
    private javax.swing.JTable tablaventa;
    private javax.swing.JTextField txtcantidad;
    // End of variables declaration//GEN-END:variables
}

