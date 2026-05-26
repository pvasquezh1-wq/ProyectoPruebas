
package vista;
import java.awt.Color;
import javax.swing.ImageIcon;
import java.awt.Image;


public class menuadministrador extends javax.swing.JFrame {
    
    
    public menuadministrador() {
        initComponents();
        this.setLocationRelativeTo(null);
        colores();
        ponerFondo();
    }
    public void colores() {

    // CREAR CLIENTE
    btnclientes.setBackground(new Color(52, 152, 219)); // azul
    btnclientes.setForeground(Color.WHITE);
    btnclientes.setOpaque(true);
    btnclientes.setFocusPainted(false);

    // CREAR PARTIDO
    btnpartidos.setBackground(new Color(46, 204, 113)); // verde
    btnpartidos.setForeground(Color.WHITE);
    btnpartidos.setOpaque(true);
    btnpartidos.setFocusPainted(false);

    // CREAR TICKETS
    btncreartickets.setBackground(new Color(155, 89, 182)); // morado
    btncreartickets.setForeground(Color.WHITE);
    btncreartickets.setOpaque(true);
    btncreartickets.setFocusPainted(false);

    // CREAR USUARIO
    btncrearusuario.setBackground(new Color(241, 196, 15)); // amarillo
    btncrearusuario.setForeground(Color.BLACK);
    btncrearusuario.setOpaque(true);
    btncrearusuario.setFocusPainted(false);

    // VENTA
    btnventa.setBackground(new Color(230, 126, 34)); // naranja
    btnventa.setForeground(Color.WHITE);
    btnventa.setOpaque(true);
    btnventa.setFocusPainted(false);

    // SALIR
    jButton1.setBackground(new Color(231, 76, 60)); // rojo
    jButton1.setForeground(Color.WHITE);
    jButton1.setOpaque(true);
    jButton1.setFocusPainted(false);
}
    public void ponerFondo() {

    ImageIcon icono = new ImageIcon(getClass().getResource("/imagenes/Estadio.jpg"));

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
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnpartidos = new javax.swing.JButton();
        btnclientes = new javax.swing.JButton();
        btncrearusuario = new javax.swing.JButton();
        btncreartickets = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        btnventa = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        btnpartidos.setFont(new java.awt.Font("SimSun", 0, 12)); // NOI18N
        btnpartidos.setText("CREAR PARTIDO");
        btnpartidos.addActionListener(this::btnpartidosActionPerformed);

        btnclientes.setFont(new java.awt.Font("SimSun", 0, 12)); // NOI18N
        btnclientes.setText("CREAR CLIENTE");
        btnclientes.addActionListener(this::btnclientesActionPerformed);

        btncrearusuario.setFont(new java.awt.Font("SimSun", 0, 12)); // NOI18N
        btncrearusuario.setText("CREAR USUARIO");
        btncrearusuario.addActionListener(this::btncrearusuarioActionPerformed);

        btncreartickets.setFont(new java.awt.Font("SimSun", 0, 12)); // NOI18N
        btncreartickets.setText("CREAR TICKETS");
        btncreartickets.addActionListener(this::btncrearticketsActionPerformed);

        jButton1.setFont(new java.awt.Font("Serif", 0, 12)); // NOI18N
        jButton1.setText("SALIR");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        btnventa.setFont(new java.awt.Font("SimSun", 0, 12)); // NOI18N
        btnventa.setText("VENTA");
        btnventa.addActionListener(this::btnventaActionPerformed);

        jLabel1.setFont(new java.awt.Font("Showcard Gothic", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("MENÚ DEL ADMINISTRADOR");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnclientes, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btncrearusuario, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnpartidos, javax.swing.GroupLayout.DEFAULT_SIZE, 119, Short.MAX_VALUE)
                    .addComponent(btnventa, javax.swing.GroupLayout.DEFAULT_SIZE, 119, Short.MAX_VALUE)
                    .addComponent(btncreartickets, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(27, 27, 27))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(157, 157, 157)
                        .addComponent(jButton1))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(61, 61, 61)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 259, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(71, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 45, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnpartidos)
                        .addGap(27, 27, 27)
                        .addComponent(btncreartickets)
                        .addGap(25, 25, 25))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(26, 26, 26)
                        .addComponent(btnclientes)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btncrearusuario)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                .addComponent(btnventa)
                .addGap(41, 41, 41)
                .addComponent(jButton1)
                .addGap(17, 17, 17))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnpartidosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnpartidosActionPerformed
        
        new partidosvista().setVisible(true);
        
    }//GEN-LAST:event_btnpartidosActionPerformed

    private void btnclientesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnclientesActionPerformed
        
        new clientesvista().setVisible(true);
        
    }//GEN-LAST:event_btnclientesActionPerformed

    private void btncrearusuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btncrearusuarioActionPerformed
       
        new usuariosvista().setVisible(true);
    }//GEN-LAST:event_btncrearusuarioActionPerformed

    private void btncrearticketsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btncrearticketsActionPerformed
       
        new ticketvista().setVisible(true);
    }//GEN-LAST:event_btncrearticketsActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        new ingreso().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void btnventaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnventaActionPerformed
       
        new ventavista().setVisible(true);
    }//GEN-LAST:event_btnventaActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(() -> new menuadministrador().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnclientes;
    private javax.swing.JButton btncreartickets;
    private javax.swing.JButton btncrearusuario;
    private javax.swing.JButton btnpartidos;
    private javax.swing.JButton btnventa;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    // End of variables declaration//GEN-END:variables
}
