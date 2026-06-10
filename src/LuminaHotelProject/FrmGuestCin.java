package LuminaHotelProject;

public class FrmGuestCin extends javax.swing.JFrame {
    
    String loggedInUser;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrmGuestCin.class.getName());

    public FrmGuestCin(String username) {
        initComponents();
        
        cmbRoomnum.removeAllItems();

for (int i = 1; i <= 20; i++) {
    String status = FrmFrontdesk.roomStatuses[i];
    if (status == null || status.equals("Available")) {
        cmbRoomnum.addItem("Room " + i);
    }
}

// If no rooms are available, disable the confirm button
if (cmbRoomnum.getItemCount() == 0) {
    cmbRoomnum.addItem("No Rooms Available");
    btnConfirm.setEnabled(false);
}
        
        
        this.loggedInUser = username; // Keep track of who is logged in
        this.setExtendedState(javax.swing.JFrame.MAXIMIZED_BOTH);
        
        // Add hints to text boxes
        addPlaceholder(txtName, "Enter guest's full name");
        addPlaceholder(txtNationality, "Enter nationality");
        addPlaceholder(txtID, "Enter passport or ID number");
    }

    // Helper method to create clean placeholder text for inputs
    private void addPlaceholder(javax.swing.JTextField textField, String placeholder) {
        textField.setText(placeholder);
        textField.setForeground(new java.awt.Color(160, 160, 160)); 

        textField.addFocusListener(new java.awt.event.FocusListener() {
            @Override
            public void focusGained(java.awt.event.FocusEvent e) {
                if (textField.getText().equals(placeholder)) {
                    textField.setText("");
                    textField.setForeground(java.awt.Color.BLACK); 
                }
            }

            @Override
            public void focusLost(java.awt.event.FocusEvent e) {
                if (textField.getText().isEmpty()) {
                    textField.setText(placeholder);
                    textField.setForeground(new java.awt.Color(160, 160, 160));
                }
            }
        });
    }
    
 @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        btnBack = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        lblName = new javax.swing.JLabel();
        lblNationality = new javax.swing.JLabel();
        lblID = new javax.swing.JLabel();
        lblRoomnum = new javax.swing.JLabel();
        txtID = new javax.swing.JTextField();
        txtName = new javax.swing.JTextField();
        txtNationality = new javax.swing.JTextField();
        cmbRoomnum = new javax.swing.JComboBox<>();
        jPanel5 = new javax.swing.JPanel();
        chktrip = new javax.swing.JCheckBox();
        chkSim = new javax.swing.JCheckBox();
        chkMask = new javax.swing.JCheckBox();
        lblTotalDue = new javax.swing.JLabel();
        lblTotal = new javax.swing.JLabel();
        btnConfirm = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setLayout(new java.awt.BorderLayout());

        jPanel2.setBackground(new java.awt.Color(51, 0, 255));

        btnBack.setBackground(new java.awt.Color(51, 0, 255));
        btnBack.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnBack.setForeground(new java.awt.Color(255, 255, 255));
        btnBack.setText("<- Back ");
        btnBack.setBorderPainted(false);
        btnBack.setOpaque(true);
        btnBack.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBackActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Times New Roman", 3, 16)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Guest Check In & POS");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnBack)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnBack)
                    .addComponent(jLabel1))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel1.add(jPanel2, java.awt.BorderLayout.NORTH);

        jPanel3.setLayout(new java.awt.GridLayout(1, 2));

        jPanel6.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Guest Information", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Times New Roman", 1, 14))); // NOI18N
        jPanel6.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblName.setText("Full Name");
        jPanel6.add(lblName, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 50, -1, -1));

        lblNationality.setText("Nationality");
        jPanel6.add(lblNationality, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 140, -1, -1));

        lblID.setText("Passport / ID Number");
        jPanel6.add(lblID, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 240, -1, -1));

        lblRoomnum.setText("Assigend Room Number");
        jPanel6.add(lblRoomnum, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 340, -1, -1));
        jPanel6.add(txtID, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 280, 330, -1));
        jPanel6.add(txtName, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 80, 330, -1));
        jPanel6.add(txtNationality, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 170, 330, -1));

        cmbRoomnum.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Room 1", "Room 2", "Room 3", "Room 4", "Room 5", "Room 6", "Room 7", " " }));
        cmbRoomnum.setPreferredSize(new java.awt.Dimension(64, 22));
        jPanel6.add(cmbRoomnum, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 380, 330, -1));

        jPanel3.add(jPanel6);

        jPanel5.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Extra Charges", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Times New Roman", 1, 14))); // NOI18N
        jPanel5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        chktrip.setText("Petra & Wadi Rum 2 days trip                                   250jd");
        chktrip.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 204, 204), 2, true));
        chktrip.setBorderPainted(true);
        chktrip.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chktripActionPerformed(evt);
            }
        });
        jPanel5.add(chktrip, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 180, 320, -1));

        chkSim.setText("Local Sim Card 20gb                                                15jd");
        chkSim.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 204, 204), 2, true));
        chkSim.setBorderPainted(true);
        chkSim.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chkSimActionPerformed(evt);
            }
        });
        jPanel5.add(chkSim, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 80, 320, -1));

        chkMask.setText("DeadSea Mud Mask                                                   5jd");
        chkMask.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 204, 204), 2, true));
        chkMask.setBorderPainted(true);
        chkMask.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chkMaskActionPerformed(evt);
            }
        });
        jPanel5.add(chkMask, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 130, 320, -1));

        lblTotalDue.setFont(new java.awt.Font("Segoe UI Black", 1, 14)); // NOI18N
        lblTotalDue.setText("Total Due :");
        lblTotalDue.setToolTipText("");
        jPanel5.add(lblTotalDue, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 270, -1, -1));

        lblTotal.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblTotal.setForeground(new java.awt.Color(51, 0, 255));
        lblTotal.setText("0JOD");
        jPanel5.add(lblTotal, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 270, 70, 20));

        btnConfirm.setBackground(new java.awt.Color(51, 0, 255));
        btnConfirm.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnConfirm.setForeground(new java.awt.Color(255, 255, 255));
        btnConfirm.setText("Confirm Check In");
        btnConfirm.setBorderPainted(false);
        btnConfirm.setOpaque(true);
        btnConfirm.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConfirmActionPerformed(evt);
            }
        });
        jPanel5.add(btnConfirm, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 340, 340, 40));

        jPanel3.add(jPanel5);

        jPanel1.add(jPanel3, java.awt.BorderLayout.CENTER);

        getContentPane().add(jPanel1, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void chkSimActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chkSimActionPerformed
        updateTotal();
    }//GEN-LAST:event_chkSimActionPerformed

    private void btnConfirmActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConfirmActionPerformed
// 1. Get the room number as an integer
        String selectedRoomText = cmbRoomnum.getSelectedItem().toString().replaceAll("[^0-9]", "");
        int roomNumber = Integer.parseInt(selectedRoomText);

        // 2. Security Check to prevent double-booking
        String currentStatus = FrmFrontdesk.roomStatuses[roomNumber];

        if (currentStatus != null && (currentStatus.equals("Occupied") || currentStatus.equals("Cleaning"))) {
            javax.swing.JOptionPane.showMessageDialog(this, 
                "Error: Room " + roomNumber + " is currently " + currentStatus + ". Please select another room.", 
                "Room Unavailable", 
                javax.swing.JOptionPane.ERROR_MESSAGE);
            return; // Stops check-in if room is taken
        }

        // 3. Mark room as occupied and save to text file
        FrmFrontdesk.roomStatuses[roomNumber] = "Occupied"; 
        FrmFrontdesk.saveMemory();

        // 4. Create the final receipt popup
        String totalDue = lblTotal.getText(); 
        String guestName = txtName.getText();

        String receiptMessage = "Check-In Successful!\n\n"
                              + "Guest Name: " + guestName + "\n"
                              + "Room: " + roomNumber + "\n"
                              + "Total Due: " + totalDue;

        javax.swing.JOptionPane.showMessageDialog(this, 
            receiptMessage, 
            "Transaction Complete", 
            javax.swing.JOptionPane.INFORMATION_MESSAGE);

        // 5. Safely return to Front Desk
        new FrmFrontdesk(loggedInUser).setVisible(true);
        this.dispose();    }//GEN-LAST:event_btnConfirmActionPerformed

    private void chkMaskActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chkMaskActionPerformed
        updateTotal();
    }//GEN-LAST:event_chkMaskActionPerformed

    private void chktripActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chktripActionPerformed
        updateTotal();       
    }//GEN-LAST:event_chktripActionPerformed

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
// Return safely to the Front Desk without changing any room statuses
         new FrmFrontdesk(loggedInUser).setVisible(true);

            this.dispose();
    }//GEN-LAST:event_btnBackActionPerformed

    public void updateTotal() {
   int total = 0;

        // Adds standard prices to total based on checkboxes
        if (chkSim.isSelected()) {
            total += 15;
        }
        if (chkMask.isSelected()) {
            total += 5;
        }
        if (chktrip.isSelected()) {
            total += 250;
        }

        // Show the calculation on screen
        lblTotal.setText(total + " JD");
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnConfirm;
    private javax.swing.JCheckBox chkMask;
    private javax.swing.JCheckBox chkSim;
    private javax.swing.JCheckBox chktrip;
    private javax.swing.JComboBox<String> cmbRoomnum;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JLabel lblID;
    private javax.swing.JLabel lblName;
    private javax.swing.JLabel lblNationality;
    private javax.swing.JLabel lblRoomnum;
    private javax.swing.JLabel lblTotal;
    private javax.swing.JLabel lblTotalDue;
    private javax.swing.JTextField txtID;
    private javax.swing.JTextField txtName;
    private javax.swing.JTextField txtNationality;
    // End of variables declaration//GEN-END:variables
}
