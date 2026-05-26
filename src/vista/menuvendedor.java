
package vista;
import java.awt.Color;
import javax.swing.ImageIcon;
import java.awt.Image;

public class menuvendedor extends javax.swing.JFrame {
   
    
    public menuvendedor() {
        initComponents();
        this.setLocationRelativeTo(null);
        colores();
        ponerFondo();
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
public void colores() {

    // Botón CARTELERA
    btncartelera.setBackground(new Color(52, 152, 219)); // azul
    btncartelera.setForeground(Color.WHITE);
    btncartelera.setOpaque(true);
    btncartelera.setFocusPainted(false);

    // Botón VENTA DE TICKETS
    jButton1.setBackground(new Color(46, 204, 113)); // verde
    jButton1.setForeground(Color.WHITE);
    jButton1.setOpaque(true);
    jButton1.setFocusPainted(false);

    // Botón CREAR CLIENTE
    btncliente.setBackground(new Color(155, 89, 182)); // morado
    btncliente.setForeground(Color.WHITE);
    btncliente.setOpaque(true);
    btncliente.setFocusPainted(false);

    // Botón SALIR
    jButton2.setBackground(new Color(231, 76, 60)); // rojo
    jButton2.setForeground(Color.WHITE);
    jButton2.setOpaque(true);
    jButton2.setFocusPainted(false);

    // Color del título
    jLabel1.setForeground(Color.WHITE);
}
   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btncartelera = new javax.swing.JButton();
        btncliente = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jButton2 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        btncartelera.setFont(new java.awt.Font("SimSun", 0, 12)); // NOI18N
        btncartelera.setText("CARTELERA");
        btncartelera.addActionListener(this::btncarteleraActionPerformed);

        btncliente.setFont(new java.awt.Font("SimSun", 0, 12)); // NOI18N
        btncliente.setText("CREAR CLIENTE");
        btncliente.addActionListener(this::btnclienteActionPerformed);

        jButton1.setFont(new java.awt.Font("SimSun", 0, 12)); // NOI18N
        jButton1.setText("VENTA TICKETS");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        jLabel1.setFont(new java.awt.Font("Showcard Gothic", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("MenÚ DEL VEndedor");

        jButton2.setFont(new java.awt.Font("Serif", 0, 12)); // NOI18N
        jButton2.setText("SALIR");
        jButton2.addActionListener(this::jButton2ActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(160, 160, 160)
                        .addComponent(jButton2))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(63, 63, 63)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 274, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btncartelera, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 23, Short.MAX_VALUE)
                .addComponent(jButton1)
                .addGap(18, 18, 18)
                .addComponent(btncliente)
                .addGap(15, 15, 15))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 63, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btncartelera)
                    .addComponent(jButton1)
                    .addComponent(btncliente))
                .addGap(34, 34, 34)
                .addComponent(jButton2)
                .addGap(24, 24, 24))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnclienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnclienteActionPerformed
        new clientesvista().setVisible(true);
    }//GEN-LAST:event_btnclienteActionPerformed

    private void btncarteleraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btncarteleraActionPerformed
        new cartelera().setVisible(true); 
    }//GEN-LAST:event_btncarteleraActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        new ingreso().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
       new ventavista().setVisible(true);
    }//GEN-LAST:event_jButton1ActionPerformed

    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(() -> new menuvendedor().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btncartelera;
    private javax.swing.JButton btncliente;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    // End of variables declaration//GEN-END:variables
}
