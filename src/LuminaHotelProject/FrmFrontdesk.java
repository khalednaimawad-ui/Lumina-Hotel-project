package LuminaHotelProject;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javax.swing.Timer;

public class FrmFrontdesk extends javax.swing.JFrame {
    
    // Global array to track the live status of Rooms 1 through 20
    public static String[] roomStatuses = new String[21];
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrmFrontdesk.class.getName());

    public FrmFrontdesk(String username) {
        initComponents();
        txtloggedas.setText(username);
        
        // 1. Load data from the text file first so we know which rooms are full
        loadMemory();
        
        // 2. Color the buttons based on the loaded data
        refreshRoomColors();
        
        // 3. Make all room buttons clickable for checkouts and cleaning
        setupRoomClickers();

        pnlHeader.setBounds(0, 0, this.getWidth(), pnlHeader.getHeight());
        
        // Timer to update the live clock every second
        Timer timer = new Timer(1000, e -> {
            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE, MMMM dd, yyyy • hh:mm a");
            lblDateTime.setText(now.format(formatter));
        });
        timer.start();
        
        
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlHeader = new javax.swing.JPanel();
        lblmaimtitle = new javax.swing.JLabel();
        lblDateTime = new javax.swing.JLabel();
        lbllogname = new javax.swing.JLabel();
        txtloggedas = new javax.swing.JTextField();
        lbltitle = new javax.swing.JLabel();
        btn5 = new javax.swing.JButton();
        btn1 = new javax.swing.JButton();
        btn2 = new javax.swing.JButton();
        btn3 = new javax.swing.JButton();
        btn4 = new javax.swing.JButton();
        btn10 = new javax.swing.JButton();
        btn6 = new javax.swing.JButton();
        btn7 = new javax.swing.JButton();
        btn8 = new javax.swing.JButton();
        btn9 = new javax.swing.JButton();
        btn15 = new javax.swing.JButton();
        btn11 = new javax.swing.JButton();
        btn12 = new javax.swing.JButton();
        btn13 = new javax.swing.JButton();
        btn14 = new javax.swing.JButton();
        btn20 = new javax.swing.JButton();
        btn16 = new javax.swing.JButton();
        btn17 = new javax.swing.JButton();
        btn18 = new javax.swing.JButton();
        btn19 = new javax.swing.JButton();
        pnlGreen = new javax.swing.JPanel();
        lblavailable = new javax.swing.JLabel();
        lbloccupied = new javax.swing.JLabel();
        pnlred = new javax.swing.JPanel();
        pnlorange = new javax.swing.JPanel();
        lblcleaning = new javax.swing.JLabel();
        pQuick = new javax.swing.JPanel();
        lblquick = new javax.swing.JLabel();
        btnNewwalkin = new javax.swing.JButton();
        btnEnd = new javax.swing.JButton();
        btnLogout = new javax.swing.JButton();
        pRooms = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Front Desk");
        addComponentListener(new java.awt.event.ComponentAdapter() {
            public void componentResized(java.awt.event.ComponentEvent evt) {
                formComponentResized(evt);
            }
        });
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        pnlHeader.setBackground(new java.awt.Color(51, 0, 255));

        lblmaimtitle.setFont(new java.awt.Font("Times New Roman", 3, 20)); // NOI18N
        lblmaimtitle.setForeground(new java.awt.Color(255, 255, 255));
        lblmaimtitle.setText("Lumina Hotel - Front Desk");

        lblDateTime.setFont(new java.awt.Font("Times New Roman", 2, 12)); // NOI18N
        lblDateTime.setForeground(new java.awt.Color(255, 255, 255));

        lbllogname.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        lbllogname.setForeground(new java.awt.Color(255, 255, 255));
        lbllogname.setText("Logged in as :");

        txtloggedas.setEditable(false);
        txtloggedas.setBackground(new java.awt.Color(51, 0, 255));
        txtloggedas.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N

        javax.swing.GroupLayout pnlHeaderLayout = new javax.swing.GroupLayout(pnlHeader);
        pnlHeader.setLayout(pnlHeaderLayout);
        pnlHeaderLayout.setHorizontalGroup(
            pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlHeaderLayout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblmaimtitle)
                    .addComponent(lblDateTime, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 535, Short.MAX_VALUE)
                .addComponent(lbllogname)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtloggedas, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18))
        );
        pnlHeaderLayout.setVerticalGroup(
            pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlHeaderLayout.createSequentialGroup()
                .addGroup(pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlHeaderLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(lblmaimtitle)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblDateTime, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlHeaderLayout.createSequentialGroup()
                        .addGap(23, 23, 23)
                        .addGroup(pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbllogname)
                            .addComponent(txtloggedas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(15, Short.MAX_VALUE))
        );

        getContentPane().add(pnlHeader, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 0, -1, -1));

        lbltitle.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lbltitle.setText("Room status overview");
        getContentPane().add(lbltitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 90, 170, 20));

        btn5.setBackground(new java.awt.Color(255, 51, 0));
        btn5.setForeground(new java.awt.Color(242, 242, 242));
        btn5.setText("Room 5");
        btn5.setBorderPainted(false);
        btn5.setOpaque(true);
        getContentPane().add(btn5, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 160, 110, 70));

        btn1.setBackground(new java.awt.Color(0, 204, 51));
        btn1.setForeground(new java.awt.Color(242, 242, 242));
        btn1.setText("Room 1");
        btn1.setBorderPainted(false);
        btn1.setOpaque(true);
        getContentPane().add(btn1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 160, 110, 70));

        btn2.setBackground(new java.awt.Color(255, 153, 0));
        btn2.setForeground(new java.awt.Color(242, 242, 242));
        btn2.setText("Room 2");
        btn2.setBorderPainted(false);
        btn2.setOpaque(true);
        getContentPane().add(btn2, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 160, 110, 70));

        btn3.setBackground(new java.awt.Color(255, 51, 0));
        btn3.setForeground(new java.awt.Color(242, 242, 242));
        btn3.setText("Room 3");
        btn3.setBorderPainted(false);
        btn3.setOpaque(true);
        getContentPane().add(btn3, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 160, 110, 70));

        btn4.setBackground(new java.awt.Color(0, 204, 51));
        btn4.setForeground(new java.awt.Color(242, 242, 242));
        btn4.setText("Room 4");
        btn4.setBorderPainted(false);
        btn4.setOpaque(true);
        getContentPane().add(btn4, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 160, 110, 70));

        btn10.setBackground(new java.awt.Color(255, 51, 0));
        btn10.setForeground(new java.awt.Color(242, 242, 242));
        btn10.setText("Room 10");
        btn10.setBorderPainted(false);
        btn10.setOpaque(true);
        getContentPane().add(btn10, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 250, 110, 70));

        btn6.setBackground(new java.awt.Color(0, 204, 51));
        btn6.setForeground(new java.awt.Color(242, 242, 242));
        btn6.setText("Room 6");
        btn6.setBorderPainted(false);
        btn6.setOpaque(true);
        getContentPane().add(btn6, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 250, 110, 70));

        btn7.setBackground(new java.awt.Color(255, 153, 0));
        btn7.setForeground(new java.awt.Color(242, 242, 242));
        btn7.setText("Room 7");
        btn7.setBorderPainted(false);
        btn7.setOpaque(true);
        getContentPane().add(btn7, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 250, 110, 70));

        btn8.setBackground(new java.awt.Color(255, 51, 0));
        btn8.setForeground(new java.awt.Color(242, 242, 242));
        btn8.setText("Room 8");
        btn8.setBorderPainted(false);
        btn8.setOpaque(true);
        getContentPane().add(btn8, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 250, 110, 70));

        btn9.setBackground(new java.awt.Color(0, 204, 51));
        btn9.setForeground(new java.awt.Color(242, 242, 242));
        btn9.setText("Room 9");
        btn9.setBorderPainted(false);
        btn9.setOpaque(true);
        getContentPane().add(btn9, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 250, 110, 70));

        btn15.setBackground(new java.awt.Color(255, 51, 0));
        btn15.setForeground(new java.awt.Color(242, 242, 242));
        btn15.setText("Room 15");
        btn15.setBorderPainted(false);
        btn15.setOpaque(true);
        getContentPane().add(btn15, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 340, 110, 70));

        btn11.setBackground(new java.awt.Color(0, 204, 51));
        btn11.setForeground(new java.awt.Color(242, 242, 242));
        btn11.setText("Room 11");
        btn11.setBorderPainted(false);
        btn11.setOpaque(true);
        getContentPane().add(btn11, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 340, 110, 70));

        btn12.setBackground(new java.awt.Color(255, 153, 0));
        btn12.setForeground(new java.awt.Color(242, 242, 242));
        btn12.setText("Room 12");
        btn12.setBorderPainted(false);
        btn12.setOpaque(true);
        getContentPane().add(btn12, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 340, 110, 70));

        btn13.setBackground(new java.awt.Color(255, 51, 0));
        btn13.setForeground(new java.awt.Color(242, 242, 242));
        btn13.setText("Room 13");
        btn13.setBorderPainted(false);
        btn13.setOpaque(true);
        getContentPane().add(btn13, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 340, 110, 70));

        btn14.setBackground(new java.awt.Color(0, 204, 51));
        btn14.setForeground(new java.awt.Color(242, 242, 242));
        btn14.setText("Room 14");
        btn14.setBorderPainted(false);
        btn14.setOpaque(true);
        getContentPane().add(btn14, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 340, 110, 70));

        btn20.setBackground(new java.awt.Color(255, 51, 0));
        btn20.setForeground(new java.awt.Color(242, 242, 242));
        btn20.setText("Room 20");
        btn20.setBorderPainted(false);
        btn20.setOpaque(true);
        getContentPane().add(btn20, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 430, 110, 70));

        btn16.setBackground(new java.awt.Color(0, 204, 51));
        btn16.setForeground(new java.awt.Color(242, 242, 242));
        btn16.setText("Room 16");
        btn16.setBorderPainted(false);
        btn16.setOpaque(true);
        getContentPane().add(btn16, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 430, 110, 70));

        btn17.setBackground(new java.awt.Color(255, 153, 0));
        btn17.setForeground(new java.awt.Color(242, 242, 242));
        btn17.setText("Room 17");
        btn17.setBorderPainted(false);
        btn17.setOpaque(true);
        getContentPane().add(btn17, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 430, 110, 70));

        btn18.setBackground(new java.awt.Color(255, 51, 0));
        btn18.setForeground(new java.awt.Color(242, 242, 242));
        btn18.setText("Room 18");
        btn18.setBorderPainted(false);
        btn18.setOpaque(true);
        getContentPane().add(btn18, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 430, 110, 70));

        btn19.setBackground(new java.awt.Color(0, 204, 51));
        btn19.setForeground(new java.awt.Color(242, 242, 242));
        btn19.setText("Room 19");
        btn19.setBorderPainted(false);
        btn19.setOpaque(true);
        getContentPane().add(btn19, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 430, 110, 70));

        pnlGreen.setBackground(new java.awt.Color(0, 204, 51));

        javax.swing.GroupLayout pnlGreenLayout = new javax.swing.GroupLayout(pnlGreen);
        pnlGreen.setLayout(pnlGreenLayout);
        pnlGreenLayout.setHorizontalGroup(
            pnlGreenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 10, Short.MAX_VALUE)
        );
        pnlGreenLayout.setVerticalGroup(
            pnlGreenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 10, Short.MAX_VALUE)
        );

        getContentPane().add(pnlGreen, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 120, 10, 10));

        lblavailable.setText("Available");
        getContentPane().add(lblavailable, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 110, -1, 30));

        lbloccupied.setText("occupied");
        getContentPane().add(lbloccupied, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 110, -1, 30));

        pnlred.setBackground(new java.awt.Color(255, 51, 0));

        javax.swing.GroupLayout pnlredLayout = new javax.swing.GroupLayout(pnlred);
        pnlred.setLayout(pnlredLayout);
        pnlredLayout.setHorizontalGroup(
            pnlredLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 10, Short.MAX_VALUE)
        );
        pnlredLayout.setVerticalGroup(
            pnlredLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 10, Short.MAX_VALUE)
        );

        getContentPane().add(pnlred, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 120, -1, -1));

        pnlorange.setBackground(new java.awt.Color(255, 153, 0));

        javax.swing.GroupLayout pnlorangeLayout = new javax.swing.GroupLayout(pnlorange);
        pnlorange.setLayout(pnlorangeLayout);
        pnlorangeLayout.setHorizontalGroup(
            pnlorangeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 10, Short.MAX_VALUE)
        );
        pnlorangeLayout.setVerticalGroup(
            pnlorangeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 10, Short.MAX_VALUE)
        );

        getContentPane().add(pnlorange, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 120, 10, 10));

        lblcleaning.setText("cleaning");
        getContentPane().add(lblcleaning, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 110, -1, 30));

        pQuick.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        lblquick.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblquick.setText("Quick Actions");

        btnNewwalkin.setBackground(new java.awt.Color(51, 0, 255));
        btnNewwalkin.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnNewwalkin.setForeground(new java.awt.Color(255, 255, 255));
        btnNewwalkin.setText("New Walk-In");
        btnNewwalkin.setBorderPainted(false);
        btnNewwalkin.setOpaque(true);
        btnNewwalkin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNewwalkinActionPerformed(evt);
            }
        });

        btnEnd.setText("End Of Shift Report");
        btnEnd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEndActionPerformed(evt);
            }
        });

        btnLogout.setForeground(new java.awt.Color(255, 0, 0));
        btnLogout.setText("Log Out");
        btnLogout.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 0, 0)));
        btnLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLogoutActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pQuickLayout = new javax.swing.GroupLayout(pQuick);
        pQuick.setLayout(pQuickLayout);
        pQuickLayout.setHorizontalGroup(
            pQuickLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pQuickLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(pQuickLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnEnd, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnLogout, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblquick)
                    .addComponent(btnNewwalkin, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(30, Short.MAX_VALUE))
        );
        pQuickLayout.setVerticalGroup(
            pQuickLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pQuickLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblquick)
                .addGap(18, 18, 18)
                .addComponent(btnNewwalkin)
                .addGap(18, 18, 18)
                .addComponent(btnEnd)
                .addGap(18, 18, 18)
                .addComponent(btnLogout, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(384, Short.MAX_VALUE))
        );

        getContentPane().add(pQuick, new org.netbeans.lib.awtextra.AbsoluteConstraints(800, 70, 200, 540));

        pRooms.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        getContentPane().add(pRooms, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 80, 790, 440));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void formComponentResized(java.awt.event.ComponentEvent evt) {//GEN-FIRST:event_formComponentResized

  pnlHeader.setSize(this.getWidth(), pnlHeader.getHeight());
        
        int headerRightEdge = this.getWidth() - 240; 
        lbllogname.setLocation(headerRightEdge, lbllogname.getY());        
        txtloggedas.setLocation(headerRightEdge + 90, txtloggedas.getY()); 

        int sidebarX = this.getWidth() - 215; 
        pQuick.setBounds(sidebarX, pQuick.getY(), 200, pQuick.getHeight());

        int roomsWidth = sidebarX - pRooms.getX() - 20;
        int roomsHeight = this.getHeight() - pRooms.getY() - 100; 
        pRooms.setBounds(pRooms.getX(), pRooms.getY(), roomsWidth, roomsHeight);
    }//GEN-LAST:event_formComponentResized

    private void btnNewwalkinActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNewwalkinActionPerformed
        new FrmGuestCin(txtloggedas.getText()).setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnNewwalkinActionPerformed

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed

        new FrmLogin().setVisible(true);


        this.dispose();
        
        
    }//GEN-LAST:event_btnLogoutActionPerformed

    private void btnEndActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEndActionPerformed
        // TODO add your handling code here:private void btnEndActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEndActionPerformed

    int available = 0, occupied = 0, cleaning = 0;

    for (int i = 1; i <= 20; i++) {
        if (roomStatuses[i] == null || roomStatuses[i].equals("Available")) {
            available++;
        } else if (roomStatuses[i].equals("Occupied")) {
            occupied++;
        } else if (roomStatuses[i].equals("Cleaning")) {
            cleaning++;
        }
    }

    String report = "===== END OF SHIFT REPORT =====\n"
                  + "Receptionist : " + txtloggedas.getText() + "\n"
                  + "Date         : " + java.time.LocalDate.now() + "\n\n"
                  + "--- Room Summary ---\n"
                  + "Available Rooms  : " + available + "\n"
                  + "Occupied Rooms   : " + occupied + "\n"
                  + "Cleaning Rooms   : " + cleaning + "\n\n"
                  + "================================";

    javax.swing.JOptionPane.showMessageDialog(this,
        report,
        "End of Shift Report",
        javax.swing.JOptionPane.INFORMATION_MESSAGE);

//GEN-LAST:event_btnEndActionPerformed
    }//GEN-LAST:event_btnEndActionPerformed

// Logic Engine: Handles the hotel lifecycle (Available -> Occupied -> Cleaning -> Available)
    public void handleRoomClick(int roomNumber) {
        String status = roomStatuses[roomNumber];

        if (status != null && status.equals("Occupied")) {
            // Room is red, ask to check out
            int answer = javax.swing.JOptionPane.showConfirmDialog(this, 
                "Check out the guest from Room " + roomNumber + " and send to cleaning?", 
                "Checkout Process", 
                javax.swing.JOptionPane.YES_NO_OPTION);
            
            if (answer == javax.swing.JOptionPane.YES_OPTION) {
                roomStatuses[roomNumber] = "Cleaning";
                saveMemory(); // Update the text file
                refreshRoomColors(); // Update the screen
            }
            
        } else if (status != null && status.equals("Cleaning")) {
            // Room is orange, ask if housekeeping is finished
            int answer = javax.swing.JOptionPane.showConfirmDialog(this, 
                "Is housekeeping finished with Room " + roomNumber + "?", 
                "Cleaning Process", 
                javax.swing.JOptionPane.YES_NO_OPTION);
            
            if (answer == javax.swing.JOptionPane.YES_OPTION) {
                roomStatuses[roomNumber] = "Available";
                saveMemory(); // Update the text file
                refreshRoomColors(); // Update the screen
            }
            
        } else {
            // Room is green, tell them to use the Check-In button
            javax.swing.JOptionPane.showMessageDialog(this, 
                "Room " + roomNumber + " is currently Available.\nPlease use the 'New Walk-In' button to check a guest in.", 
                "Room Status", 
                javax.swing.JOptionPane.INFORMATION_MESSAGE);
        }
    }

// Links the handleRoomClick logic to all 20 UI buttons using a loop
    public void setupRoomClickers() {
        javax.swing.JButton[] roomButtons = {
            null, 
            btn1,  btn2,  btn3,  btn4,  btn5, 
            btn6,  btn7,  btn8,  btn9,  btn10, 
            btn11, btn12, btn13, btn14, btn15, 
            btn16, btn17, btn18, btn19, btn20
        };

        for (int i = 1; i <= 20; i++) {
            final int roomNum = i; 
            roomButtons[i].addActionListener(e -> handleRoomClick(roomNum));
        }
    }
    
    // Reads the saved memory text file to remember room states after app restart
    public static void loadMemory() {
        try {
            java.io.File file = new java.io.File("LuminaMemory.txt");
            if (file.exists()) {
                java.util.Scanner reader = new java.util.Scanner(file);
                for (int i = 1; i <= 20; i++) {
                    if (reader.hasNextLine()) {
                        // .trim() removes invisible line breaks so the string matches perfectly
                        roomStatuses[i] = reader.nextLine().trim();
                    }
                }
                reader.close();
            } else {
                // If it's the very first time launching, create the default states
                for (int i = 1; i <= 20; i++) {
                    roomStatuses[i] = "Available";
                }
                roomStatuses[2] = "Cleaning";
                roomStatuses[3] = "Occupied";
                saveMemory(); 
            }
        } catch (Exception e) {
            System.out.println("Error loading memory: " + e.getMessage());
        }
    }

    // Writes the current room statuses to a text file for safe keeping
    public static void saveMemory() {
        try {
            java.io.FileWriter writer = new java.io.FileWriter("LuminaMemory.txt");
            for (int i = 1; i <= 20; i++) {
                if (roomStatuses[i] == null) {
                    writer.write("Available\n");
                } else {
                    writer.write(roomStatuses[i].trim() + "\n"); 
                }
            }
            writer.close();
        } catch (Exception e) {
            System.out.println("Error saving memory: " + e.getMessage());
        }
    }
    
    // Updates the visual color of all 20 buttons based on the text array
    public void refreshRoomColors() {
        javax.swing.JButton[] roomButtons = {
            null, 
            btn1,  btn2,  btn3,  btn4,  btn5, 
            btn6,  btn7,  btn8,  btn9,  btn10, 
            btn11, btn12, btn13, btn14, btn15, 
            btn16, btn17, btn18, btn19, btn20
        };

        for (int i = 1; i <= 20; i++) {
            if (roomStatuses[i] != null) {
                if (roomStatuses[i].equals("Occupied")) {
                    roomButtons[i].setBackground(new java.awt.Color(255, 51, 0));   // Red
                } else if (roomStatuses[i].equals("Cleaning")) {
                    roomButtons[i].setBackground(new java.awt.Color(255, 153, 0));  // Orange
                } else {
                    roomButtons[i].setBackground(new java.awt.Color(0, 204, 51));   // Green
                }
            }
        }
    }
   

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn1;
    private javax.swing.JButton btn10;
    private javax.swing.JButton btn11;
    private javax.swing.JButton btn12;
    private javax.swing.JButton btn13;
    private javax.swing.JButton btn14;
    private javax.swing.JButton btn15;
    private javax.swing.JButton btn16;
    private javax.swing.JButton btn17;
    private javax.swing.JButton btn18;
    private javax.swing.JButton btn19;
    private javax.swing.JButton btn2;
    private javax.swing.JButton btn20;
    private javax.swing.JButton btn3;
    private javax.swing.JButton btn4;
    private javax.swing.JButton btn5;
    private javax.swing.JButton btn6;
    private javax.swing.JButton btn7;
    private javax.swing.JButton btn8;
    private javax.swing.JButton btn9;
    private javax.swing.JButton btnEnd;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnNewwalkin;
    private javax.swing.JLabel lblDateTime;
    private javax.swing.JLabel lblavailable;
    private javax.swing.JLabel lblcleaning;
    private javax.swing.JLabel lbllogname;
    private javax.swing.JLabel lblmaimtitle;
    private javax.swing.JLabel lbloccupied;
    private javax.swing.JLabel lblquick;
    private javax.swing.JLabel lbltitle;
    private javax.swing.JPanel pQuick;
    private javax.swing.JPanel pRooms;
    private javax.swing.JPanel pnlGreen;
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JPanel pnlorange;
    private javax.swing.JPanel pnlred;
    private javax.swing.JTextField txtloggedas;
    // End of variables declaration//GEN-END:variables
}
