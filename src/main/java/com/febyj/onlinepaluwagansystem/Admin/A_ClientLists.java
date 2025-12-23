package com.febyj.onlinepaluwagansystem.Admin;

import com.febyj.onlinepaluwagansystem.ActionButton.ClientDetailsActionButtonEditor;
import com.febyj.onlinepaluwagansystem.ActionButton.ClientDetailsActionButtonRenderer;
import java.awt.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.*;

public class A_ClientLists extends javax.swing.JFrame {

    private Connection connection;

    public A_ClientLists() {
        initComponents();
        connect(); 
        loadClientsToTable(); 
    }

    private void connect() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/e-paluwagan_database", "root", "");
            System.out.println("Database connection successful");
        } catch (ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(null, "Error loading database driver.", "Database Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error connecting to the database: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public final void loadClientsToTable() {
        DefaultTableModel model = new DefaultTableModel();
        model.setColumnIdentifiers(new String[] {"ID", "Username", "Status", "Action"});

        try (PreparedStatement pst = connection.prepareStatement("SELECT id, username, status FROM clients");
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getString("username"),
                    rs.getString("status")
                });
            }

            clientsTable.setModel(model);

            // REMOVE ALL BORDERS
            clientsScrollPane.setBorder(BorderFactory.createEmptyBorder());
            clientsTable.setBorder(BorderFactory.createEmptyBorder());

            // DISABLE SELECTIONS
            clientsTable.setRowSelectionAllowed(false);
            clientsTable.setColumnSelectionAllowed(false);
            clientsTable.setCellSelectionEnabled(false);
            clientsTable.setFocusable(false);

            // CUTOMIZE
            Color bgColor = new Color(244, 244, 244);
            clientsTable.setBackground(bgColor);
            clientsScrollPane.getViewport().setBackground(bgColor);
            clientsTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            clientsTable.setRowHeight(40);
            clientsTable.setShowGrid(false);
            clientsTable.setIntercellSpacing(new Dimension(0, 10));

            // HEADER CUSTOMIZE
            JTableHeader header = clientsTable.getTableHeader();
            header.setDefaultRenderer(new DefaultTableCellRenderer() {
                @Override
                public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                    JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                    label.setFont(new Font("Segoe UI", Font.BOLD, 16));
                    label.setBackground(new Color(245, 245, 245));
                    label.setForeground(Color.BLACK);
                    label.setHorizontalAlignment(SwingConstants.CENTER);
                    label.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
                    return label;
                }
            });
            header.setOpaque(true);
            header.setBackground(new Color(245, 245, 245));
            header.setBorder(BorderFactory.createEmptyBorder());

            // SET PREFERRED WIDTH FOR EACH COLUMN
            clientsTable.getColumnModel().getColumn(0).setPreferredWidth(80);
            clientsTable.getColumnModel().getColumn(1).setPreferredWidth(150);
            clientsTable.getColumnModel().getColumn(2).setPreferredWidth(150);
            clientsTable.getColumnModel().getColumn(3).setPreferredWidth(400);

            // CENTER TEXT IN COLUMNS
            DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
            centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
            clientsTable.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
            clientsTable.getColumnModel().getColumn(1).setCellRenderer(centerRenderer);
            clientsTable.getColumnModel().getColumn(2).setCellRenderer(centerRenderer);

            // CUSTOM RENDERER AND EDITOR FOR ACTION BUTTON
            clientsTable.getColumnModel().getColumn(3).setCellRenderer(new ClientDetailsActionButtonRenderer());
            clientsTable.getColumnModel().getColumn(3).setCellEditor(new ClientDetailsActionButtonEditor(new JCheckBox()));

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error loading clients: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jDayChooser1 = new com.toedter.calendar.JDayChooser();
        maiPanel = new javax.swing.JPanel();
        clientsScrollPane = new javax.swing.JScrollPane();
        clientsTable = new javax.swing.JTable();
        sidePanel = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        clientListBtn = new javax.swing.JButton();
        paluwaganPlansBtn = new javax.swing.JButton();
        releasePayoutBtn = new javax.swing.JButton();
        addPlanBtn = new javax.swing.JButton();
        signOut1 = new javax.swing.JLabel();
        dashboardBtn = new javax.swing.JButton();
        back2 = new javax.swing.JLabel();
        minimize2 = new javax.swing.JLabel();
        close2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(900, 601));
        setUndecorated(true);
        setResizable(false);

        maiPanel.setBackground(new java.awt.Color(244, 244, 244));
        maiPanel.setPreferredSize(new java.awt.Dimension(900, 500));

        clientsScrollPane.setBackground(new java.awt.Color(244, 244, 244));
        clientsScrollPane.setBorder(null);
        clientsScrollPane.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        clientsScrollPane.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);
        clientsScrollPane.setFocusable(false);
        clientsScrollPane.setOpaque(false);

        clientsTable.setBackground(new java.awt.Color(244, 244, 244));
        clientsTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Username", "Status", "Action"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        clientsTable.setRowHeight(40);
        clientsTable.getTableHeader().setReorderingAllowed(false);
        clientsScrollPane.setViewportView(clientsTable);
        if (clientsTable.getColumnModel().getColumnCount() > 0) {
            clientsTable.getColumnModel().getColumn(0).setResizable(false);
            clientsTable.getColumnModel().getColumn(1).setResizable(false);
            clientsTable.getColumnModel().getColumn(2).setResizable(false);
            clientsTable.getColumnModel().getColumn(3).setResizable(false);
        }

        sidePanel.setBackground(new java.awt.Color(51, 51, 51));
        sidePanel.setMaximumSize(new java.awt.Dimension(255, 601));
        sidePanel.setMinimumSize(new java.awt.Dimension(255, 601));
        sidePanel.setPreferredSize(new java.awt.Dimension(255, 601));

        jLabel1.setFont(new java.awt.Font("Segoe UI Black", 0, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("ADMIN");

        jLabel2.setFont(new java.awt.Font("Segoe UI Black", 0, 36)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Panel");

        clientListBtn.setBackground(new java.awt.Color(102, 102, 255));
        clientListBtn.setFont(new java.awt.Font("Segoe UI Light", 1, 14)); // NOI18N
        clientListBtn.setForeground(new java.awt.Color(255, 255, 255));
        clientListBtn.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\clientListIcon.png")); // NOI18N
        clientListBtn.setText("Client Lists");
        clientListBtn.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(118, 204, 118), 3, true));
        clientListBtn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        clientListBtn.setFocusPainted(false);
        clientListBtn.setFocusable(false);
        clientListBtn.setIconTextGap(10);
        clientListBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                clientListBtnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                clientListBtnMouseExited(evt);
            }
        });
        clientListBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clientListBtnActionPerformed(evt);
            }
        });

        paluwaganPlansBtn.setBackground(new java.awt.Color(51, 51, 51));
        paluwaganPlansBtn.setFont(new java.awt.Font("Segoe UI Light", 1, 14)); // NOI18N
        paluwaganPlansBtn.setForeground(new java.awt.Color(255, 255, 255));
        paluwaganPlansBtn.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\paluwaganPlanIcon.png")); // NOI18N
        paluwaganPlansBtn.setText("Paluwagan Plans");
        paluwaganPlansBtn.setBorder(null);
        paluwaganPlansBtn.setBorderPainted(false);
        paluwaganPlansBtn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        paluwaganPlansBtn.setFocusPainted(false);
        paluwaganPlansBtn.setFocusable(false);
        paluwaganPlansBtn.setIconTextGap(10);
        paluwaganPlansBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                paluwaganPlansBtnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                paluwaganPlansBtnMouseExited(evt);
            }
        });
        paluwaganPlansBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                paluwaganPlansBtnActionPerformed(evt);
            }
        });

        releasePayoutBtn.setBackground(new java.awt.Color(51, 51, 51));
        releasePayoutBtn.setFont(new java.awt.Font("Segoe UI Light", 1, 14)); // NOI18N
        releasePayoutBtn.setForeground(new java.awt.Color(255, 255, 255));
        releasePayoutBtn.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\releasePayoutIcon.png")); // NOI18N
        releasePayoutBtn.setText("Release Payout");
        releasePayoutBtn.setBorder(null);
        releasePayoutBtn.setBorderPainted(false);
        releasePayoutBtn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        releasePayoutBtn.setFocusPainted(false);
        releasePayoutBtn.setFocusable(false);
        releasePayoutBtn.setIconTextGap(10);
        releasePayoutBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                releasePayoutBtnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                releasePayoutBtnMouseExited(evt);
            }
        });
        releasePayoutBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                releasePayoutBtnActionPerformed(evt);
            }
        });

        addPlanBtn.setBackground(new java.awt.Color(118, 204, 118));
        addPlanBtn.setFont(new java.awt.Font("Segoe UI Light", 1, 14)); // NOI18N
        addPlanBtn.setForeground(new java.awt.Color(255, 255, 255));
        addPlanBtn.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\addPlanIcon.png")); // NOI18N
        addPlanBtn.setText("Add Plan");
        addPlanBtn.setBorder(null);
        addPlanBtn.setBorderPainted(false);
        addPlanBtn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        addPlanBtn.setFocusPainted(false);
        addPlanBtn.setFocusable(false);
        addPlanBtn.setIconTextGap(10);
        addPlanBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                addPlanBtnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                addPlanBtnMouseExited(evt);
            }
        });
        addPlanBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addPlanBtnActionPerformed(evt);
            }
        });

        signOut1.setFont(new java.awt.Font("Segoe UI Light", 1, 12)); // NOI18N
        signOut1.setForeground(new java.awt.Color(255, 102, 102));
        signOut1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        signOut1.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\signoutIcon.png")); // NOI18N
        signOut1.setText("Sign Out");
        signOut1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        signOut1.setIconTextGap(5);
        signOut1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                signOut1MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                signOut1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                signOut1MouseExited(evt);
            }
        });

        dashboardBtn.setBackground(new java.awt.Color(102, 102, 255));
        dashboardBtn.setFont(new java.awt.Font("Segoe UI Light", 1, 14)); // NOI18N
        dashboardBtn.setForeground(new java.awt.Color(255, 255, 255));
        dashboardBtn.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\dashboardIcon.png")); // NOI18N
        dashboardBtn.setText("Dashboard");
        dashboardBtn.setBorder(null);
        dashboardBtn.setBorderPainted(false);
        dashboardBtn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        dashboardBtn.setFocusPainted(false);
        dashboardBtn.setFocusable(false);
        dashboardBtn.setIconTextGap(10);
        dashboardBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                dashboardBtnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                dashboardBtnMouseExited(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt) {
                dashboardBtnMousePressed(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                dashboardBtnMouseReleased(evt);
            }
        });
        dashboardBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                dashboardBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout sidePanelLayout = new javax.swing.GroupLayout(sidePanel);
        sidePanel.setLayout(sidePanelLayout);
        sidePanelLayout.setHorizontalGroup(
            sidePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(sidePanelLayout.createSequentialGroup()
                .addGroup(sidePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(sidePanelLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(sidePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(sidePanelLayout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addGroup(sidePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(clientListBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(paluwaganPlansBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(releasePayoutBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(addPlanBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(signOut1, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(dashboardBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 25, Short.MAX_VALUE)))
                .addContainerGap())
        );
        sidePanelLayout.setVerticalGroup(
            sidePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(sidePanelLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(dashboardBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(clientListBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(paluwaganPlansBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(releasePayoutBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(addPlanBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(signOut1, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(9, 9, 9))
        );

        back2.setBackground(new java.awt.Color(0, 0, 0));
        back2.setFont(new java.awt.Font("Sans Serif Collection", 1, 24)); // NOI18N
        back2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        back2.setText("<");
        back2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        back2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                back2MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                back2MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                back2MouseExited(evt);
            }
        });

        minimize2.setFont(new java.awt.Font("Sans Serif Collection", 1, 36)); // NOI18N
        minimize2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        minimize2.setText("-");
        minimize2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        minimize2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                minimize2MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                minimize2MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                minimize2MouseExited(evt);
            }
        });

        close2.setFont(new java.awt.Font("Sans Serif Collection", 1, 18)); // NOI18N
        close2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        close2.setText("X");
        close2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        close2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                close2MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                close2MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                close2MouseExited(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("Segoe UI Black", 0, 36)); // NOI18N
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel3.setText("Client Lists");

        javax.swing.GroupLayout maiPanelLayout = new javax.swing.GroupLayout(maiPanel);
        maiPanel.setLayout(maiPanelLayout);
        maiPanelLayout.setHorizontalGroup(
            maiPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(maiPanelLayout.createSequentialGroup()
                .addComponent(sidePanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(maiPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(maiPanelLayout.createSequentialGroup()
                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 410, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(back2, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(minimize2, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(close2, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(clientsScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 624, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15))
        );
        maiPanelLayout.setVerticalGroup(
            maiPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(maiPanelLayout.createSequentialGroup()
                .addGroup(maiPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(maiPanelLayout.createSequentialGroup()
                        .addGroup(maiPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(close2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(minimize2, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                            .addComponent(back2, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                            .addGroup(maiPanelLayout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(18, 18, 18)
                        .addComponent(clientsScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 534, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(sidePanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(maiPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(maiPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 607, Short.MAX_VALUE)
        );

        setSize(new java.awt.Dimension(900, 601));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void close2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_close2MouseClicked
        String message =
        """
        <html>
            <div style='font-family: "Segoe UI", sans-serif;'>
                <h2 style='color: green; margin-top: -50px;'>Exit?</h2>
                <p style='font-weight: normal;'>Are you sure you want to exit?</p>
            </div>
        </html>
        """;

        JOptionPane optionPane = new JOptionPane(
            message,
            JOptionPane.QUESTION_MESSAGE,
            JOptionPane.YES_NO_OPTION
        );

        JDialog dialog = optionPane.createDialog(this, "Exit");
        dialog.setFocusableWindowState(false);  
        dialog.setVisible(true);

        Object selectedValue = optionPane.getValue();
        if (selectedValue instanceof Integer choice) {
            if (choice == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        }
    }//GEN-LAST:event_close2MouseClicked

    private void minimize2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_minimize2MouseClicked
        this.setState(JFrame.ICONIFIED);
    }//GEN-LAST:event_minimize2MouseClicked

    private void back2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_back2MouseClicked
        new A_Dashboard().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_back2MouseClicked

    private void clientListBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_clientListBtnMouseEntered
        clientListBtn.setBackground(new Color(72, 72, 225));
    }//GEN-LAST:event_clientListBtnMouseEntered

    private void clientListBtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_clientListBtnMouseExited
        clientListBtn.setBackground(new Color(102,102,255));
    }//GEN-LAST:event_clientListBtnMouseExited

    private void clientListBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clientListBtnActionPerformed
        new A_ClientLists().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_clientListBtnActionPerformed

    private void paluwaganPlansBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_paluwaganPlansBtnMouseEntered
        paluwaganPlansBtn.setBackground(new Color(102, 102, 102));
    }//GEN-LAST:event_paluwaganPlansBtnMouseEntered

    private void paluwaganPlansBtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_paluwaganPlansBtnMouseExited
        paluwaganPlansBtn.setBackground(new Color(51,51,51));
    }//GEN-LAST:event_paluwaganPlansBtnMouseExited

    private void paluwaganPlansBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_paluwaganPlansBtnActionPerformed
        new A_PaluwaganPlans().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_paluwaganPlansBtnActionPerformed

    private void releasePayoutBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_releasePayoutBtnMouseEntered
        releasePayoutBtn.setBackground(new Color(102, 102, 102));
    }//GEN-LAST:event_releasePayoutBtnMouseEntered

    private void releasePayoutBtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_releasePayoutBtnMouseExited
        releasePayoutBtn.setBackground(new Color(51,51,51));
    }//GEN-LAST:event_releasePayoutBtnMouseExited

    private void releasePayoutBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_releasePayoutBtnActionPerformed
        new A_PaluwaganActive().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_releasePayoutBtnActionPerformed

    private void addPlanBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_addPlanBtnMouseEntered
        addPlanBtn.setBackground(new Color(88, 174, 88));
    }//GEN-LAST:event_addPlanBtnMouseEntered

    private void addPlanBtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_addPlanBtnMouseExited
        addPlanBtn.setBackground(new Color(118,204,118));
    }//GEN-LAST:event_addPlanBtnMouseExited

    private void addPlanBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addPlanBtnActionPerformed
        A_Dashboard backAdminLanding = new A_Dashboard();
        backAdminLanding.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_addPlanBtnActionPerformed

    private void signOut1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_signOut1MouseClicked
       String message =
        """
        <html>
            <div style='font-family: "Segoe UI", sans-serif;'>
                <h2 style='color: green; margin-top: -50px;'>Signout?</h2>
                <p style='font-weight: normal;'>Are you sure you want to signout?</p>
            </div>
        </html>
        """;

        JOptionPane optionPane = new JOptionPane(
            message,
            JOptionPane.QUESTION_MESSAGE,
            JOptionPane.YES_NO_OPTION
        );

        JDialog dialog = optionPane.createDialog(this, "Signout");
        dialog.setFocusableWindowState(false);  
        dialog.setVisible(true);

        Object selectedValue = optionPane.getValue();
        if (selectedValue instanceof Integer choice) {
            if (choice == JOptionPane.YES_OPTION) {
                new A_Auth().setVisible(true);
                this.dispose();
            }
        }
    }//GEN-LAST:event_signOut1MouseClicked

    private void signOut1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_signOut1MouseEntered
        signOut1.setBackground(new Color(225, 72, 72));
        signOut1.setText("<html><u>Sign Out</u></html>");
    }//GEN-LAST:event_signOut1MouseEntered

    private void signOut1MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_signOut1MouseExited
        signOut1.setBackground(new Color(255,102,102));
        signOut1.setText("Sign Out");
    }//GEN-LAST:event_signOut1MouseExited

    private void dashboardBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_dashboardBtnMouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_dashboardBtnMouseEntered

    private void dashboardBtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_dashboardBtnMouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_dashboardBtnMouseExited

    private void dashboardBtnMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_dashboardBtnMousePressed
        // TODO add your handling code here:
    }//GEN-LAST:event_dashboardBtnMousePressed

    private void dashboardBtnMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_dashboardBtnMouseReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_dashboardBtnMouseReleased

    private void dashboardBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dashboardBtnActionPerformed
        new A_Dashboard().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_dashboardBtnActionPerformed

    private void close2MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_close2MouseExited
        close2.setForeground(new Color(0,0,0));
    }//GEN-LAST:event_close2MouseExited

    private void close2MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_close2MouseEntered
        close2.setForeground(new Color(255,102,102));
    }//GEN-LAST:event_close2MouseEntered

    private void minimize2MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_minimize2MouseEntered
        minimize2.setForeground(new Color(200, 200, 200));
    }//GEN-LAST:event_minimize2MouseEntered

    private void minimize2MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_minimize2MouseExited
        minimize2.setForeground(new Color(0, 0, 0));
    }//GEN-LAST:event_minimize2MouseExited

    private void back2MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_back2MouseEntered
        back2.setForeground(new Color(200, 200, 200));
    }//GEN-LAST:event_back2MouseEntered

    private void back2MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_back2MouseExited
        back2.setForeground(new Color(0, 0, 0));
    }//GEN-LAST:event_back2MouseExited

    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(A_ClientLists.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(A_ClientLists.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(A_ClientLists.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(A_ClientLists.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new A_ClientLists().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addPlanBtn;
    private javax.swing.JLabel back2;
    private javax.swing.JButton clientListBtn;
    private javax.swing.JScrollPane clientsScrollPane;
    private javax.swing.JTable clientsTable;
    private javax.swing.JLabel close2;
    private javax.swing.JButton dashboardBtn;
    private com.toedter.calendar.JDayChooser jDayChooser1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel maiPanel;
    private javax.swing.JLabel minimize2;
    private javax.swing.JButton paluwaganPlansBtn;
    private javax.swing.JButton releasePayoutBtn;
    private javax.swing.JPanel sidePanel;
    private javax.swing.JLabel signOut1;
    // End of variables declaration//GEN-END:variables
}
