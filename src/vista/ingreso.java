
package vista;

import controlador.usuarioscontroller;
import modelo.usuariosmodel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.awt.Color;
import javax.swing.ImageIcon;
import java.awt.Image;


public class ingreso extends javax.swing.JFrame {
    
    usuarioscontroller control = new usuarioscontroller();
    
    public ingreso() {
    initComponents();
    this.setLocationRelativeTo(null);
    colores();
    cargarEncabezado();
}

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        lblusuario = new javax.swing.JLabel();
        lblcontraseña = new javax.swing.JLabel();
        lblrol = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txtusuario = new javax.swing.JTextField();
        comborol = new javax.swing.JComboBox<>();
        btningresar = new javax.swing.JButton();
        txtcontra = new javax.swing.JPasswordField();
        lblEncabezado = new javax.swing.JLabel();

        jLabel1.setText("jLabel1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblusuario.setFont(new java.awt.Font("SimSun", 0, 12)); // NOI18N
        lblusuario.setText("USUARIO");

        lblcontraseña.setFont(new java.awt.Font("SimSun", 0, 12)); // NOI18N
        lblcontraseña.setText("CONTRASEÑA");

        lblrol.setFont(new java.awt.Font("SimSun", 0, 12)); // NOI18N
        lblrol.setText("PUESTO");

        comborol.setFont(new java.awt.Font("Serif", 0, 12)); // NOI18N
        comborol.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "ADMIN", "VENDEDOR" }));
        comborol.addActionListener(this::comborolActionPerformed);

        btningresar.setFont(new java.awt.Font("Serif", 0, 12)); // NOI18N
        btningresar.setText("INGRESAR");
        btningresar.addActionListener(this::btningresarActionPerformed);

        lblEncabezado.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/Encabezado mundial 2026.jpg"))); // NOI18N

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblEncabezado, javax.swing.GroupLayout.PREFERRED_SIZE, 439, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(39, 39, 39)
                                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(106, 106, 106)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(lblusuario, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblrol, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblcontraseña, javax.swing.GroupLayout.Alignment.LEADING))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtcontra, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtusuario, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(comborol, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(176, 176, 176)
                        .addComponent(btningresar)))
                .addContainerGap(26, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(lblEncabezado, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel4)
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblusuario)
                    .addComponent(txtusuario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtcontra, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblcontraseña))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(comborol, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblrol))
                .addGap(40, 40, 40)
                .addComponent(btningresar)
                .addContainerGap(65, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btningresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btningresarActionPerformed
    String usuario = txtusuario.getText();
    String password = String.valueOf(txtcontra.getPassword());
    String rol = comborol.getSelectedItem().toString();

    if (control.filtro(usuario, password, rol)) { 


        if (rol.equalsIgnoreCase("ADMIN")) {

            menuadministrador admin = new menuadministrador();
            admin.setVisible(true);
            this.dispose();

        } else if (rol.equalsIgnoreCase("VENDEDOR")) {

            menuvendedor vendedor = new menuvendedor();
            vendedor.setVisible(true);
            this.dispose();
        }

    } else {
        JOptionPane.showMessageDialog(this, "ERROR DE INGRESO");
    }
    }//GEN-LAST:event_btningresarActionPerformed
    
    public void colores() {
    
    // Fondo de la ventana
    getContentPane().setBackground(new Color(245, 247, 250));

    // Color del botón ingresar
    btningresar.setBackground(new Color(39, 174, 96)); // verde
    btningresar.setForeground(Color.WHITE);
    btningresar.setFocusPainted(false);
    btningresar.setBorderPainted(false);
    btningresar.setOpaque(true);
    btningresar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

    // Color de los textos
    lblusuario.setForeground(new Color(44, 62, 80));
    lblcontraseña.setForeground(new Color(44, 62, 80));
    lblrol.setForeground(new Color(44, 62, 80));

    // Letra más bonita
    lblusuario.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));
    lblcontraseña.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));
    lblrol.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));
    btningresar.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));

    // Color de las cajas
    txtusuario.setBackground(Color.WHITE);
    txtcontra.setBackground(Color.WHITE);
    comborol.setBackground(Color.WHITE);

    // Bordes de las cajas
    txtusuario.setBorder(javax.swing.BorderFactory.createLineBorder(new Color(149, 165, 166)));
    txtcontra.setBorder(javax.swing.BorderFactory.createLineBorder(new Color(149, 165, 166)));
}
    private void comborolActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_comborolActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_comborolActionPerformed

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
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(() -> new ingreso().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btningresar;
    private javax.swing.JComboBox<String> comborol;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel lblEncabezado;
    private javax.swing.JLabel lblcontraseña;
    private javax.swing.JLabel lblrol;
    private javax.swing.JLabel lblusuario;
    private javax.swing.JPasswordField txtcontra;
    private javax.swing.JTextField txtusuario;
    // End of variables declaration//GEN-END:variables
}
