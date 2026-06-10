
package LuminaHotelProject;

import java.awt.Color;

public class FrmLogin extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrmLogin.class.getName());

    public FrmLogin() {
        initComponents();
        java.net.URL imgURL = getClass().getResource("/LuminaHotelProject/images/logo.png");
if (imgURL != null) {
    lblLogo.setIcon(new javax.swing.ImageIcon(imgURL));
} else {
    lblLogo.setText("LUMINA"); // fallback if image not found
}
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblLogo = new javax.swing.JLabel();
        lbltitle = new javax.swing.JLabel();
        lbltitle2 = new javax.swing.JLabel();
        lblUsername = new javax.swing.JLabel();
        txtUsername = new javax.swing.JTextField();
        lblPassword = new javax.swing.JLabel();
        txtPassword = new javax.swing.JPasswordField();
        lblRole = new javax.swing.JLabel();
        cmbRole = new javax.swing.JComboBox<>();
        btnLogin = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Log In - Lumina Hotel");
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblLogo.setIcon(new javax.swing.ImageIcon("C:\\Users\\khale\\OneDrive\\Pictures\\Screenshots\\Screenshot 2026-05-21 172408.png")); // NOI18N
        lblLogo.setText("jLabel1");
        lblLogo.setAlignmentY(0.0F);
        getContentPane().add(lblLogo, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 0, 80, 80));

        lbltitle.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        lbltitle.setText("Lumina Hotel");
        getContentPane().add(lbltitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 80, 160, -1));

        lbltitle2.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        lbltitle2.setText("Managment System");
        getContentPane().add(lbltitle2, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 110, -1, 20));

        lblUsername.setText("Username");
        getContentPane().add(lblUsername, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 160, -1, -1));

        txtUsername.setForeground(new java.awt.Color(204, 204, 204));
        txtUsername.setText("Enter your username");
        txtUsername.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(153, 153, 153), 1, true));
        txtUsername.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtUsernameFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtUsernameFocusLost(evt);
            }
        });
        getContentPane().add(txtUsername, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 190, 400, 30));

        lblPassword.setText("Password");
        getContentPane().add(lblPassword, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 240, -1, -1));

        txtPassword.setForeground(new java.awt.Color(204, 204, 204));
        txtPassword.setText("Enter your password");
        txtPassword.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(153, 153, 153), 1, true));
        txtPassword.setEchoChar('\u0000');
        txtPassword.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtPasswordFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtPasswordFocusLost(evt);
            }
        });
        getContentPane().add(txtPassword, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 270, 400, 30));

        lblRole.setText("Role");
        getContentPane().add(lblRole, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 330, -1, -1));

        cmbRole.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Receptionist", "Manager" }));
        cmbRole.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(153, 153, 153), 1, true));
        cmbRole.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbRoleActionPerformed(evt);
            }
        });
        getContentPane().add(cmbRole, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 360, 400, 30));

        btnLogin.setBackground(new java.awt.Color(51, 51, 255));
        btnLogin.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        btnLogin.setForeground(new java.awt.Color(255, 255, 255));
        btnLogin.setText("Login");
        btnLogin.setBorderPainted(false);
        btnLogin.setFocusPainted(false);
        btnLogin.setOpaque(true);
        btnLogin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLoginActionPerformed(evt);
            }
        });
        getContentPane().add(btnLogin, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 414, 340, 40));
        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 10, 30, 520));
        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 460, 380, 70));

        getAccessibleContext().setAccessibleName("Log In - Lumina Hotel");

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void cmbRoleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbRoleActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbRoleActionPerformed

    private void txtUsernameFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtUsernameFocusGained
        
        if (txtUsername.getText().equals("Enter your username")) {
            txtUsername.setText("");
            txtUsername.setForeground(Color.BLACK);
        }
    }//GEN-LAST:event_txtUsernameFocusGained

    private void txtUsernameFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtUsernameFocusLost

       if (txtUsername.getText().isEmpty()) {
            txtUsername.setText("Enter your username");
            txtUsername.setForeground(Color.GRAY);
        }
    }//GEN-LAST:event_txtUsernameFocusLost

    private void txtPasswordFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtPasswordFocusGained

        if (String.valueOf(txtPassword.getPassword()).equals("Enter your password")) {
            txtPassword.setText("");
            txtPassword.setForeground(Color.BLACK);
            txtPassword.setEchoChar('*'); // Turn on the hidden dots
        }
    }//GEN-LAST:event_txtPasswordFocusGained

    private void txtPasswordFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtPasswordFocusLost

        if (String.valueOf(txtPassword.getPassword()).isEmpty()) {
            txtPassword.setEchoChar((char) 0); // Turn off the dots
            txtPassword.setText("Enter your password");
            txtPassword.setForeground(Color.GRAY);
        }
    }//GEN-LAST:event_txtPasswordFocusLost

    private void btnLoginActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLoginActionPerformed


 String username = txtUsername.getText();
    String password = String.valueOf(txtPassword.getPassword());
    String selectedRole = cmbRole.getSelectedItem().toString();

    // 1. Check for empty/placeholder fields
    if (username.trim().isEmpty() || password.trim().isEmpty() ||
        username.equals("Enter your username") || password.equals("Enter your password")) {

        javax.swing.JOptionPane.showMessageDialog(this,
            "Please enter both your Username and Password.",
            "Login Error",
            javax.swing.JOptionPane.ERROR_MESSAGE);
        return;
    }

    // 2. Credential check
    boolean validLogin = false;

    if (selectedRole.equals("Manager") && username.equals("jalal") && password.equals("manager123")) {
        validLogin = true;
    } else if (selectedRole.equals("Receptionist") && username.equals("khalid") && password.equals("khalid123")) {
        validLogin = true;
    }

    // 3. Show error if credentials are wrong
    if (!validLogin) {
        javax.swing.JOptionPane.showMessageDialog(this,
            "Incorrect username or password for the selected role.",
            "Login Failed",
            javax.swing.JOptionPane.ERROR_MESSAGE);
        return;
    }

    // 4. Open the correct dashboard
    if (selectedRole.equals("Manager")) {
        new FrmManagerDashboard(username).setVisible(true);
    } else {
        new FrmFrontdesk(username).setVisible(true);
    }

    this.dispose();

    }//GEN-LAST:event_btnLoginActionPerformed

   
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Windows".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new FrmLogin().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLogin;
    private javax.swing.JComboBox<String> cmbRole;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JLabel lblLogo;
    private javax.swing.JLabel lblPassword;
    private javax.swing.JLabel lblRole;
    private javax.swing.JLabel lblUsername;
    private javax.swing.JLabel lbltitle;
    private javax.swing.JLabel lbltitle2;
    private javax.swing.JPasswordField txtPassword;
    private javax.swing.JTextField txtUsername;
    // End of variables declaration//GEN-END:variables
}
