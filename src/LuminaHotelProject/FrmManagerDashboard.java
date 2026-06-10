package LuminaHotelProject;

public class FrmManagerDashboard extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrmManagerDashboard.class.getName());

    public FrmManagerDashboard(String username) {
        initComponents();
        txtloggedas.setText(username);
        
        // Make the window full screen by default
        this.setExtendedState(javax.swing.JFrame.MAXIMIZED_BOTH);
        
        // ==========================================
        // 1. LAYOUT & POSITIONING
        // ==========================================
        // Lock sizes so panels look clean and centered
        java.awt.Dimension roomCardSize = new java.awt.Dimension(1200, 260);
        java.awt.Dimension shopCardSize = new java.awt.Dimension(1200, 350);

        pnlRooms.setPreferredSize(roomCardSize);
        pnlRooms.setMaximumSize(roomCardSize);
        pnlRooms.setMinimumSize(roomCardSize);
        pnlRooms.setAlignmentX(java.awt.Component.CENTER_ALIGNMENT); 

        pnlShop.setPreferredSize(shopCardSize);
        pnlShop.setMaximumSize(shopCardSize);
        pnlShop.setMinimumSize(shopCardSize);
        pnlShop.setAlignmentX(java.awt.Component.CENTER_ALIGNMENT); 

        pnlBody.revalidate();
        pnlBody.repaint();

        // Tool to center text inside table cells
        javax.swing.table.DefaultTableCellRenderer centerRenderer = new javax.swing.table.DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(javax.swing.JLabel.CENTER);

        // ==========================================
        // 2. ROOMS MANAGEMENT TABLE SETUP
        // ==========================================
        String[] roomCols = {"Room Number", "Type", "Price Per Night (JD)", "Actions"};
        Object[][] roomData = {
            {"111", "Single", "35 JOD", "Edit"},
            {"219", "King size bed", "55 JOD", "Edit"},
            {"322", "Twin Beds", "60 JOD", "Edit"},
            {"429", "King size bed", "55 JOD", "Edit"},
            {"535", "Triple", "70 JOD", "Edit"}
        };
        
        // Create the table model using our data
        jTable1.setModel(new javax.swing.table.DefaultTableModel(roomData, roomCols) {
            @Override
            public boolean isCellEditable(int row, int column) { return column == 3; }
        });

        // Styling the table
        jTable1.setBackground(java.awt.Color.WHITE);
        jTable1.setFillsViewportHeight(true);
        jTable1.setShowHorizontalLines(true);
        jTable1.setShowVerticalLines(false);
        jTable1.setRowHeight(40);
        jTable1.getTableHeader().setBackground(java.awt.Color.WHITE);
        jTable1.getTableHeader().setReorderingAllowed(false);
        
        jTable1.getColumnModel().getColumn(1).setCellRenderer(centerRenderer);
        jTable1.getColumnModel().getColumn(2).setCellRenderer(centerRenderer);

        // Setup the 'Edit' buttons inside the table rows
        jTable1.getColumnModel().getColumn(3).setCellRenderer(new javax.swing.table.TableCellRenderer() {
            @Override
            public java.awt.Component getTableCellRendererComponent(javax.swing.JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                javax.swing.JButton btn = new javax.swing.JButton("Edit");
                btn.setBackground(java.awt.Color.WHITE);
                btn.setFocusable(false);
                return btn;
            }
        });

        class RoomButtonEditor extends javax.swing.AbstractCellEditor implements javax.swing.table.TableCellEditor {
            private final javax.swing.JButton button = new javax.swing.JButton("Edit");
            private int selectedRow;
            public RoomButtonEditor() {
                button.setBackground(java.awt.Color.WHITE);
                button.setFocusable(false);
                button.addActionListener(new java.awt.event.ActionListener() {
                    @Override
                    public void actionPerformed(java.awt.event.ActionEvent e) {
                        fireEditingStopped();
                        String roomNum = jTable1.getValueAt(selectedRow, 0).toString();
                        javax.swing.JOptionPane.showMessageDialog(null, "Opening Edit Screen for Room: " + roomNum);
                    }
                });
            }
            @Override
            public java.awt.Component getTableCellEditorComponent(javax.swing.JTable table, Object value, boolean isSelected, int row, int column) {
                this.selectedRow = row; return button;
            }
            @Override
            public Object getCellEditorValue() { return "Edit"; }
        }
        jTable1.getColumnModel().getColumn(3).setCellEditor(new RoomButtonEditor());

        // ==========================================
        // 3. SHOP INVENTORY TABLE SETUP
        // ==========================================
        String[] shopCols = {"Product Name", "Price (JD)", "Stock Level", "Actions"};
        Object[][] shopData = {
            {"Local SIM Card", "5 JD", "25 units", "Edit"},
            {"Dead Sea Mud Mask", "10 JD", "18 units", "Edit"},
            {"Petra Tour", "50 JD", "12 units", "Edit"}
        };
        
        jTable2.setModel(new javax.swing.table.DefaultTableModel(shopData, shopCols) {
            @Override
            public boolean isCellEditable(int row, int column) { return column == 3; }
        });

        jTable2.setBackground(java.awt.Color.WHITE);
        jTable2.setFillsViewportHeight(true);
        jTable2.setShowHorizontalLines(true);
        jTable2.setShowVerticalLines(false);
        jTable2.setRowHeight(40);
        jTable2.getTableHeader().setBackground(java.awt.Color.WHITE);
        jTable2.getTableHeader().setReorderingAllowed(false);
        
        jTable2.getColumnModel().getColumn(1).setCellRenderer(centerRenderer);
        jTable2.getColumnModel().getColumn(2).setCellRenderer(centerRenderer);

        jTable2.getColumnModel().getColumn(3).setCellRenderer(new javax.swing.table.TableCellRenderer() {
            @Override
            public java.awt.Component getTableCellRendererComponent(javax.swing.JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                javax.swing.JButton btn = new javax.swing.JButton("Edit");
                btn.setBackground(java.awt.Color.WHITE);
                btn.setFocusable(false);
                return btn;
            }
        });

        class ShopButtonEditor extends javax.swing.AbstractCellEditor implements javax.swing.table.TableCellEditor {
            private final javax.swing.JButton button = new javax.swing.JButton("Edit");
            private int selectedRow;
            public ShopButtonEditor() {
                button.setBackground(java.awt.Color.WHITE);
                button.setFocusable(false);
                button.addActionListener(new java.awt.event.ActionListener() {
                    @Override
                    public void actionPerformed(java.awt.event.ActionEvent e) {
                        fireEditingStopped();
                        String item = jTable2.getValueAt(selectedRow, 0).toString();
                        javax.swing.JOptionPane.showMessageDialog(null, "Update stock for: " + item);
                    }
                });
            }
            @Override
            public java.awt.Component getTableCellEditorComponent(javax.swing.JTable table, Object value, boolean isSelected, int row, int column) {
                this.selectedRow = row; return button;
            }
            @Override
            public Object getCellEditorValue() { return "Edit"; }
        }
        jTable2.getColumnModel().getColumn(3).setCellEditor(new ShopButtonEditor());
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlFooter = new javax.swing.JPanel();
        btnHome = new javax.swing.JButton();
        btnLogout = new javax.swing.JButton();
        pnlHeader = new javax.swing.JPanel();
        lblTitle = new javax.swing.JLabel();
        lbltitle2 = new javax.swing.JLabel();
        lblinas = new javax.swing.JLabel();
        txtloggedas = new javax.swing.JTextField();
        pnlBody = new javax.swing.JPanel();
        pnlRooms = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        pnlShop = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        pnlFooter.setBackground(new java.awt.Color(240, 240, 240));

        btnHome.setBackground(new java.awt.Color(51, 0, 255));
        btnHome.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnHome.setForeground(new java.awt.Color(242, 242, 242));
        btnHome.setText("Home");
        btnHome.setBorderPainted(false);
        btnHome.setOpaque(true);
        btnHome.setPreferredSize(new java.awt.Dimension(100, 30));
        btnHome.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHomeActionPerformed(evt);
            }
        });
        pnlFooter.add(btnHome);

        btnLogout.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnLogout.setForeground(new java.awt.Color(255, 0, 51));
        btnLogout.setText("Log out");
        btnLogout.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 0, 51)));
        btnLogout.setPreferredSize(new java.awt.Dimension(100, 30));
        btnLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLogoutActionPerformed(evt);
            }
        });
        pnlFooter.add(btnLogout);

        getContentPane().add(pnlFooter, java.awt.BorderLayout.SOUTH);

        pnlHeader.setBackground(new java.awt.Color(51, 0, 255));

        lblTitle.setFont(new java.awt.Font("Arial", 3, 16)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(242, 242, 242));
        lblTitle.setText("Lumina Hotel - Manager Dashboard");

        lbltitle2.setFont(new java.awt.Font("Arial", 2, 12)); // NOI18N
        lbltitle2.setForeground(new java.awt.Color(242, 242, 242));
        lbltitle2.setText("Back Office & Inventory Management");

        lblinas.setForeground(new java.awt.Color(242, 242, 242));
        lblinas.setText("Logged in as :");

        javax.swing.GroupLayout pnlHeaderLayout = new javax.swing.GroupLayout(pnlHeader);
        pnlHeader.setLayout(pnlHeaderLayout);
        pnlHeaderLayout.setHorizontalGroup(
            pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlHeaderLayout.createSequentialGroup()
                .addGap(41, 41, 41)
                .addGroup(pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlHeaderLayout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(lbltitle2)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(pnlHeaderLayout.createSequentialGroup()
                        .addComponent(lblTitle)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 507, Short.MAX_VALUE)
                        .addComponent(lblinas)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtloggedas, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(16, 16, 16))))
        );
        pnlHeaderLayout.setVerticalGroup(
            pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlHeaderLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTitle)
                    .addComponent(lblinas)
                    .addComponent(txtloggedas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lbltitle2)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        getContentPane().add(pnlHeader, java.awt.BorderLayout.NORTH);

        pnlBody.setLayout(new javax.swing.BoxLayout(pnlBody, javax.swing.BoxLayout.Y_AXIS));

        pnlRooms.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Rooms Managment", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 3, 14))); // NOI18N
        pnlRooms.setMaximumSize(new java.awt.Dimension(32767, 260));
        pnlRooms.setPreferredSize(new java.awt.Dimension(1200, 260));
        pnlRooms.setLayout(new java.awt.BorderLayout());

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Room Number", "Type", "Price Per Night", "Actions"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Object.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable1.setRowHeight(50);
        jTable1.setShowGrid(true);
        jScrollPane1.setViewportView(jTable1);

        pnlRooms.add(jScrollPane1, java.awt.BorderLayout.CENTER);

        pnlBody.add(pnlRooms);

        pnlShop.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Shop Inventory", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 14))); // NOI18N
        pnlShop.setLayout(new java.awt.BorderLayout());

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Product Name", "Price (JD)", "Stock Level", "Actions"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Object.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane2.setViewportView(jTable2);

        pnlShop.add(jScrollPane2, java.awt.BorderLayout.CENTER);

        pnlBody.add(pnlShop);

        getContentPane().add(pnlBody, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnHomeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHomeActionPerformed
 new FrmFrontdesk(txtloggedas.getText()).setVisible(true);
    this.dispose();
    }//GEN-LAST:event_btnHomeActionPerformed

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
        new FrmLogin().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnLogoutActionPerformed

    
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnHome;
    private javax.swing.JButton btnLogout;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable jTable2;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblinas;
    private javax.swing.JLabel lbltitle2;
    private javax.swing.JPanel pnlBody;
    private javax.swing.JPanel pnlFooter;
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JPanel pnlRooms;
    private javax.swing.JPanel pnlShop;
    private javax.swing.JTextField txtloggedas;
    // End of variables declaration//GEN-END:variables
}
