package com.febyj.onlinepaluwagansystem.Client;

import java.awt.*;
import java.sql.*;
import java.text.*;
import javax.swing.*;
import javax.swing.table.*;

public final class C_Home extends javax.swing.JFrame {
    private int loggedInClientId;
    private Connection connection;
    
    private DefaultTableModel activePaluwaganTableModel;
    private DefaultTableModel contributionTableModel;
    private DefaultTableModel releasedPayoutTableModel;

    public C_Home(int clientId) {
        this.loggedInClientId = clientId;
        initComponents();
        Connect();
        DisplayWelcomeMessage();
        initializeActivePaluwaganTable();
        initializeContributionHistoryTable();
        initializeReleasedPayoutTable();
        populateActivePaluwaganTable();
        populateContributionHistoryTable();
        populateReleasedPayoutTable();
    }

    public C_Home() {
        initComponents();
        Connect();
        DisplayWelcomeMessage();
        initializeActivePaluwaganTable();
        initializeContributionHistoryTable();
        populateActivePaluwaganTable();
        populateContributionHistoryTable();
    }

    public void Connect() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/e-paluwagan_database", "root", "");
            System.out.println("Database connection successful");
        } catch (ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(null, "Error loading database driver.", "Database Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error connecting to the database: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void DisplayWelcomeMessage() {
        String username = "User";
        if (connection != null && loggedInClientId > 0) {
            String selectQuery = "SELECT username FROM clients WHERE id = ?";
            try (PreparedStatement pstmt = connection.prepareStatement(selectQuery)) {
                pstmt.setInt(1, loggedInClientId);
                ResultSet rs = pstmt.executeQuery();
                if (rs.next()) {
                    username = rs.getString("username");
                }else {
                    JOptionPane.showMessageDialog(this, "Client ID " + loggedInClientId + " not found.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Error fetching username: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            }
        }
        if (userLabel != null) {
            userLabel.setText(username);
            userLabel.setForeground(new Color(118, 204, 118));
        }
    }

    private void initializeActivePaluwaganTable() {
        String[] columns = {"Plan ID", "Plan Name", "Contributions Left"};
        activePaluwaganTableModel = new DefaultTableModel(columns, 0);
        activePaluwaganTable.setModel(activePaluwaganTableModel);
        activePaluwaganTable.setFillsViewportHeight(true);
        activePaluwaganTable.setRowHeight(28);
        activePaluwaganTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        activePaluwaganTable.setShowGrid(false);
        activePaluwaganTable.setBackground(Color.WHITE);

        // CUSTOM CELLS
        activePaluwaganTable.setRowSelectionAllowed(false);
        activePaluwaganTable.setCellSelectionEnabled(false);
        activePaluwaganTable.setColumnSelectionAllowed(false);
        activePaluwaganTable.setFocusable(false);
        
        // ALTERNATE COLOR FOR ROWS
        DefaultTableCellRenderer customRenderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                c.setBackground(row % 2 == 0 ? Color.WHITE : new Color(245, 245, 245)); 
                setHorizontalAlignment(SwingConstants.CENTER); 
                return c;
            }
        };

        // COLUMN SIZES
        TableColumnModel columnModel = activePaluwaganTable.getColumnModel();
        columnModel.getColumn(0).setPreferredWidth(80);
        columnModel.getColumn(1).setPreferredWidth(200);
        columnModel.getColumn(2).setPreferredWidth(120);

        // CENTER ROW TEXT
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);

        // APPLY CENTER ROW TEXT
        for (int i = 0; i < columnModel.getColumnCount(); i++) {
            columnModel.getColumn(i).setCellRenderer(customRenderer);
        }

        // CUSTOM HEADER
        JTableHeader header = activePaluwaganTable.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 14));
        header.setBackground(new Color(118, 204, 118));
        header.setForeground(Color.WHITE);

        activePaluwaganTable.repaint();
    }

    private void initializeContributionHistoryTable() {
        String[] columns = {"Plan ID", "Payment ID", "Payment Amount", "Payment Date", "Payment Method"};
        contributionTableModel = new DefaultTableModel(columns, 0);
        contributionHistoryTable.setModel(contributionTableModel);
        contributionHistoryTable.setFillsViewportHeight(true);
        contributionHistoryTable.setRowHeight(28);
        contributionHistoryTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        contributionHistoryTable.setShowGrid(false);
        contributionHistoryTable.setBackground(Color.WHITE);

        // COLUMN SIZES
        TableColumnModel columnModel = contributionHistoryTable.getColumnModel();
        columnModel.getColumn(0).setPreferredWidth(80);
        columnModel.getColumn(1).setPreferredWidth(80);
        columnModel.getColumn(2).setPreferredWidth(120);
        columnModel.getColumn(3).setPreferredWidth(120);
        columnModel.getColumn(4).setPreferredWidth(100);

        // CUSTOM CELLS
        contributionHistoryTable.setRowSelectionAllowed(false);
        contributionHistoryTable.setCellSelectionEnabled(false);
        contributionHistoryTable.setColumnSelectionAllowed(false);
        contributionHistoryTable.setFocusable(false);

        // ALTERNATE COLOR FOR ROWS
        DefaultTableCellRenderer customRenderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                c.setBackground(row % 2 == 0 ? Color.WHITE : new Color(245, 245, 245)); 
                setHorizontalAlignment(SwingConstants.CENTER); 
                return c;
            }
        };

        // APPLY CUSTOM RENDERER TO ALL COLUMNS
        for (int i = 0; i < columnModel.getColumnCount(); i++) {
            columnModel.getColumn(i).setCellRenderer(customRenderer);
        }

        // CUSTOM HEADER
        JTableHeader header = contributionHistoryTable.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 14));
        header.setBackground(new Color(102, 102, 255));
        header.setForeground(Color.WHITE);

        contributionHistoryTable.repaint();
    }

    // POPULATE ACTIVE PALUWAGAN TABLE FOR THE LOGGED-IN CLIENT, THOSE NON-RELEASED PLANS
    private void populateActivePaluwaganTable() {
        activePaluwaganTableModel.setRowCount(0);
        System.out.println("Active Plan For ID: " + loggedInClientId);
        if (connection == null || loggedInClientId <= 0) {
            JOptionPane.showMessageDialog(this, "Not logged in or database not connected.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // FETCH ONLY NON-RELEASED ACTIVE PLANS
        String query = "SELECT paluwagan_id, paluwagan_name, contributions_left FROM paluwagan_active WHERE client_id = ? AND status != 'released'";

        try (PreparedStatement pstmt = connection.prepareStatement(query)) {
            pstmt.setInt(1, loggedInClientId);
            ResultSet rs = pstmt.executeQuery();
            int rowCount = 0;
            while (rs.next()) {
                rowCount++;
                int planId = rs.getInt("paluwagan_id");
                String planName = rs.getString("paluwagan_name");
                int contributionsLeft = rs.getInt("contributions_left");
                activePaluwaganTableModel.addRow(new Object[]{planId, planName, contributionsLeft});
            }
            System.out.println("ID: " + loggedInClientId + " No Active plans found");
            if (rowCount == 0) {
                activePaluwaganTableModel.addRow(new Object[]{"", "No Active Paluwagan Yet", ""});
            }
            activePaluwaganTableModel.fireTableDataChanged();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error fetching plans: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void populateContributionHistoryTable() {
        contributionTableModel.setRowCount(0);
        System.out.println("Contribution History For ID: " + loggedInClientId);
        if (connection == null || loggedInClientId <= 0) {
            JOptionPane.showMessageDialog(this, "Not logged in or database not connected.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String query = "SELECT p.paluwagan_id, p.payment_id, p.contributions_amount, p.payment_date, p.payment_method FROM paluwagan_payments p WHERE p.client_id = ? ORDER BY p.payment_date DESC";

        try (PreparedStatement pstmt = connection.prepareStatement(query)) {
            pstmt.setInt(1, loggedInClientId);
            ResultSet rs = pstmt.executeQuery();
            int rowCount = 0;
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
            while (rs.next()) {
                rowCount++;
                int planId = rs.getInt("paluwagan_id");
                int paymentId = rs.getInt("payment_id");
                double amount = rs.getDouble("contributions_amount");
                Date paymentDate = rs.getDate("payment_date");
                String paymentMethod = rs.getString("payment_method");
                if (paymentMethod != null && !paymentMethod.isEmpty()) {
                    paymentMethod = paymentMethod.substring(0, 1).toUpperCase() + paymentMethod.substring(1).toLowerCase();
                } else {
                    paymentMethod = "Unknown";
                }
                contributionTableModel.addRow(new Object[]{planId, paymentId, String.format("%.2f", amount),
                    paymentDate != null ? dateFormat.format(paymentDate) : "N/A", paymentMethod});
            }
            System.out.println("Contribution history rows found: " + rowCount);
            if (rowCount == 0) {
                contributionTableModel.addRow(new Object[]{"", "", "No Payments Yet", "", ""});
            }
            contributionTableModel.fireTableDataChanged();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error fetching contribution history: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    // INITIALIZE RELEASED PAYOUT TABLE FOR CLIENT
    private void initializeReleasedPayoutTable() {
        String[] columns = {"Plan ID", "Payout ID", "Payout Amount", "Payout Date"};
        releasedPayoutTableModel = new DefaultTableModel(columns, 0);
        releasedPayoutTable.setModel(releasedPayoutTableModel);
        releasedPayoutTable.setFillsViewportHeight(true);
        releasedPayoutTable.setRowHeight(28);
        releasedPayoutTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        releasedPayoutTable.setShowGrid(false);
        releasedPayoutTable.setBackground(Color.WHITE);

        // CUSTOM CELLS
        releasedPayoutTable.setRowSelectionAllowed(false);
        releasedPayoutTable.setCellSelectionEnabled(false);
        releasedPayoutTable.setColumnSelectionAllowed(false);
        releasedPayoutTable.setFocusable(false);

        // ALTERNATE COLOR FOR ROWS
        DefaultTableCellRenderer customRenderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                c.setBackground(row % 2 == 0 ? Color.WHITE : new Color(245, 245, 245));
                setHorizontalAlignment(SwingConstants.CENTER);
                return c;
            }
        };

        // COLUMN SIZES
        TableColumnModel columnModel = releasedPayoutTable.getColumnModel();
        columnModel.getColumn(0).setPreferredWidth(80); // Plan ID
        columnModel.getColumn(1).setPreferredWidth(80); // Payout ID
        columnModel.getColumn(2).setPreferredWidth(120); // Payout Amount
        columnModel.getColumn(3).setPreferredWidth(120); // Payout Date

        // APPLY CUSTOM RENDERER TO ALL COLUMNS
        for (int i = 0; i < columnModel.getColumnCount(); i++) {
            columnModel.getColumn(i).setCellRenderer(customRenderer);
        }

        // CUSTOM HEADER
        JTableHeader header = releasedPayoutTable.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 14));
        header.setBackground(new Color(102, 102, 255)); // Match contributionHistoryTable
        header.setForeground(Color.WHITE);

        releasedPayoutTable.repaint();
    }
    
    // POPULATE RELEASED PAYOUT TABLE FOR LOGGED-IN CLIENT
    private void populateReleasedPayoutTable() {
        releasedPayoutTableModel.setRowCount(0);
        System.out.println("Released Payouts For ID: " + loggedInClientId);
        if (connection == null || loggedInClientId <= 0) {
            JOptionPane.showMessageDialog(this, "Not logged in or database not connected.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String query = "SELECT paluwagan_id, payout_id, payout_amount, payout_date FROM paluwagan_payout WHERE client_id = ? ORDER BY payout_date DESC";

        try (PreparedStatement pstmt = connection.prepareStatement(query)) {
            pstmt.setInt(1, loggedInClientId);
            ResultSet rs = pstmt.executeQuery();
            int rowCount = 0;
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
            while (rs.next()) {
                rowCount++;
                int planId = rs.getInt("paluwagan_id");
                int payoutId = rs.getInt("payout_id");
                double amount = rs.getDouble("payout_amount");
                Date payoutDate = rs.getDate("payout_date");
                releasedPayoutTableModel.addRow(new Object[]{
                    planId,
                    payoutId,
                    String.format("%.2f", amount),
                    payoutDate != null ? dateFormat.format(payoutDate) : "N/A"
                });
            }
            System.out.println("Released payout rows found: " + rowCount);
            if (rowCount == 0) {
                releasedPayoutTableModel.addRow(new Object[]{"", "", "No Payouts Yet", ""});
            }
            releasedPayoutTableModel.fireTableDataChanged();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error fetching released payouts: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        maiPanel = new javax.swing.JPanel();
        sidePanel = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        myProfileBtn = new javax.swing.JButton();
        browsePaluwaganBtn = new javax.swing.JButton();
        myPaluwaganBtn = new javax.swing.JButton();
        signOut1 = new javax.swing.JLabel();
        homeBtn = new javax.swing.JButton();
        close = new javax.swing.JLabel();
        minimize = new javax.swing.JLabel();
        back = new javax.swing.JLabel();
        userLabel = new javax.swing.JLabel();
        welcomeMessageLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        viewAllBtn = new javax.swing.JButton();
        activePaluwaganScroll = new javax.swing.JScrollPane();
        activePaluwaganTable = new javax.swing.JTable();
        contributionHistoryScroll = new javax.swing.JScrollPane();
        contributionHistoryTable = new javax.swing.JTable();
        jLabel4 = new javax.swing.JLabel();
        payNowBtn = new javax.swing.JButton();
        contributionHistoryScroll1 = new javax.swing.JScrollPane();
        releasedPayoutTable = new javax.swing.JTable();
        jLabel7 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(900, 600));
        setUndecorated(true);
        setResizable(false);

        maiPanel.setBackground(new java.awt.Color(244, 244, 244));

        sidePanel.setBackground(new java.awt.Color(51, 51, 51));
        sidePanel.setMaximumSize(new java.awt.Dimension(255, 601));
        sidePanel.setMinimumSize(new java.awt.Dimension(255, 601));

        jLabel1.setFont(new java.awt.Font("Segoe UI Black", 0, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("CLIENT");

        jLabel2.setFont(new java.awt.Font("Segoe UI Black", 0, 36)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Panel");

        myProfileBtn.setBackground(new java.awt.Color(102, 102, 255));
        myProfileBtn.setFont(new java.awt.Font("Segoe UI Light", 1, 14)); // NOI18N
        myProfileBtn.setForeground(new java.awt.Color(255, 255, 255));
        myProfileBtn.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\profileIcon.png")); // NOI18N
        myProfileBtn.setText("My Profile");
        myProfileBtn.setBorder(null);
        myProfileBtn.setBorderPainted(false);
        myProfileBtn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        myProfileBtn.setFocusPainted(false);
        myProfileBtn.setFocusable(false);
        myProfileBtn.setIconTextGap(10);
        myProfileBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                myProfileBtnMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                myProfileBtnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                myProfileBtnMouseExited(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt) {
                myProfileBtnMousePressed(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                myProfileBtnMouseReleased(evt);
            }
        });
        myProfileBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                myProfileBtnActionPerformed(evt);
            }
        });

        browsePaluwaganBtn.setBackground(new java.awt.Color(51, 51, 51));
        browsePaluwaganBtn.setFont(new java.awt.Font("Segoe UI Light", 1, 14)); // NOI18N
        browsePaluwaganBtn.setForeground(new java.awt.Color(255, 255, 255));
        browsePaluwaganBtn.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\paluwaganPlanIcon.png")); // NOI18N
        browsePaluwaganBtn.setText("Browse Plans");
        browsePaluwaganBtn.setBorder(null);
        browsePaluwaganBtn.setBorderPainted(false);
        browsePaluwaganBtn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        browsePaluwaganBtn.setFocusPainted(false);
        browsePaluwaganBtn.setFocusable(false);
        browsePaluwaganBtn.setIconTextGap(10);
        browsePaluwaganBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                browsePaluwaganBtnMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                browsePaluwaganBtnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                browsePaluwaganBtnMouseExited(evt);
            }
        });
        browsePaluwaganBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                browsePaluwaganBtnActionPerformed(evt);
            }
        });

        myPaluwaganBtn.setBackground(new java.awt.Color(51, 51, 51));
        myPaluwaganBtn.setFont(new java.awt.Font("Segoe UI Light", 1, 14)); // NOI18N
        myPaluwaganBtn.setForeground(new java.awt.Color(255, 255, 255));
        myPaluwaganBtn.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\releasePayoutIcon.png")); // NOI18N
        myPaluwaganBtn.setText("My Paluwagan");
        myPaluwaganBtn.setBorder(null);
        myPaluwaganBtn.setBorderPainted(false);
        myPaluwaganBtn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        myPaluwaganBtn.setFocusPainted(false);
        myPaluwaganBtn.setFocusable(false);
        myPaluwaganBtn.setIconTextGap(10);
        myPaluwaganBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                myPaluwaganBtnMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                myPaluwaganBtnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                myPaluwaganBtnMouseExited(evt);
            }
        });
        myPaluwaganBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                myPaluwaganBtnActionPerformed(evt);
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

        homeBtn.setBackground(new java.awt.Color(102, 102, 255));
        homeBtn.setFont(new java.awt.Font("Segoe UI Light", 1, 14)); // NOI18N
        homeBtn.setForeground(new java.awt.Color(255, 255, 255));
        homeBtn.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\homeIcon.png")); // NOI18N
        homeBtn.setText("Home");
        homeBtn.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(118, 204, 118), 3));
        homeBtn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        homeBtn.setFocusPainted(false);
        homeBtn.setFocusable(false);
        homeBtn.setIconTextGap(10);
        homeBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                homeBtnMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                homeBtnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                homeBtnMouseExited(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt) {
                homeBtnMousePressed(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                homeBtnMouseReleased(evt);
            }
        });
        homeBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                homeBtnActionPerformed(evt);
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
                            .addComponent(myProfileBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(browsePaluwaganBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(myPaluwaganBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(signOut1, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(homeBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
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
                .addComponent(homeBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(browsePaluwaganBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(myPaluwaganBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 261, Short.MAX_VALUE)
                .addComponent(myProfileBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(signOut1, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(9, 9, 9))
        );

        close.setFont(new java.awt.Font("Sans Serif Collection", 1, 18)); // NOI18N
        close.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        close.setText("X");
        close.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        close.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                closeMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                closeMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                closeMouseExited(evt);
            }
        });

        minimize.setFont(new java.awt.Font("Sans Serif Collection", 1, 36)); // NOI18N
        minimize.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        minimize.setText("-");
        minimize.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        minimize.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                minimizeMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                minimizeMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                minimizeMouseExited(evt);
            }
        });

        back.setBackground(new java.awt.Color(0, 0, 0));
        back.setFont(new java.awt.Font("Sans Serif Collection", 1, 24)); // NOI18N
        back.setForeground(new java.awt.Color(153, 153, 153));
        back.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        back.setText("<");
        back.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        back.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                backMouseClicked(evt);
            }
        });

        userLabel.setFont(new java.awt.Font("Segoe UI Black", 0, 36)); // NOI18N
        userLabel.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        userLabel.setText("User");

        welcomeMessageLabel1.setFont(new java.awt.Font("Segoe UI Black", 0, 36)); // NOI18N
        welcomeMessageLabel1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        welcomeMessageLabel1.setText("Welcome");

        jLabel3.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        jLabel3.setText("My Active Paluwagan");

        viewAllBtn.setBackground(new java.awt.Color(118, 204, 118));
        viewAllBtn.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        viewAllBtn.setText("View All");
        viewAllBtn.setBorder(null);
        viewAllBtn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        viewAllBtn.setFocusPainted(false);
        viewAllBtn.setFocusable(false);
        viewAllBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                viewAllBtnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                viewAllBtnMouseExited(evt);
            }
        });
        viewAllBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                viewAllBtnActionPerformed(evt);
            }
        });

        activePaluwaganScroll.setBorder(null);
        activePaluwaganScroll.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        activePaluwaganScroll.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        activePaluwaganTable.setBackground(new java.awt.Color(244, 244, 244));
        activePaluwaganTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Plan ID", "Plan Name", "Contribution Left"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        activePaluwaganTable.getTableHeader().setResizingAllowed(false);
        activePaluwaganTable.getTableHeader().setReorderingAllowed(false);
        activePaluwaganScroll.setViewportView(activePaluwaganTable);
        if (activePaluwaganTable.getColumnModel().getColumnCount() > 0) {
            activePaluwaganTable.getColumnModel().getColumn(0).setResizable(false);
            activePaluwaganTable.getColumnModel().getColumn(1).setResizable(false);
            activePaluwaganTable.getColumnModel().getColumn(2).setResizable(false);
        }

        contributionHistoryScroll.setBorder(null);
        contributionHistoryScroll.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        contributionHistoryScroll.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        contributionHistoryTable.setBackground(new java.awt.Color(244, 244, 244));
        contributionHistoryTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Plan ID", "Payment ID", "Payment Amount", "Payment Date", "Payment Method"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        contributionHistoryTable.getTableHeader().setResizingAllowed(false);
        contributionHistoryTable.getTableHeader().setReorderingAllowed(false);
        contributionHistoryScroll.setViewportView(contributionHistoryTable);
        if (contributionHistoryTable.getColumnModel().getColumnCount() > 0) {
            contributionHistoryTable.getColumnModel().getColumn(0).setResizable(false);
            contributionHistoryTable.getColumnModel().getColumn(1).setResizable(false);
            contributionHistoryTable.getColumnModel().getColumn(2).setResizable(false);
            contributionHistoryTable.getColumnModel().getColumn(3).setResizable(false);
            contributionHistoryTable.getColumnModel().getColumn(4).setResizable(false);
        }

        jLabel4.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        jLabel4.setText("Payment History");

        payNowBtn.setBackground(new java.awt.Color(102, 102, 255));
        payNowBtn.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        payNowBtn.setText("Pay Now");
        payNowBtn.setBorder(null);
        payNowBtn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        payNowBtn.setFocusPainted(false);
        payNowBtn.setFocusable(false);
        payNowBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                payNowBtnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                payNowBtnMouseExited(evt);
            }
        });
        payNowBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                payNowBtnActionPerformed(evt);
            }
        });

        contributionHistoryScroll1.setBorder(null);
        contributionHistoryScroll1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        contributionHistoryScroll1.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        releasedPayoutTable.setBackground(new java.awt.Color(244, 244, 244));
        releasedPayoutTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Plan ID", "Payout ID", "Payout Amount", "Payout Date"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        releasedPayoutTable.getTableHeader().setResizingAllowed(false);
        releasedPayoutTable.getTableHeader().setReorderingAllowed(false);
        contributionHistoryScroll1.setViewportView(releasedPayoutTable);

        jLabel7.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        jLabel7.setText("Released Payout");

        javax.swing.GroupLayout maiPanelLayout = new javax.swing.GroupLayout(maiPanel);
        maiPanel.setLayout(maiPanelLayout);
        maiPanelLayout.setHorizontalGroup(
            maiPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(maiPanelLayout.createSequentialGroup()
                .addComponent(sidePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(maiPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, maiPanelLayout.createSequentialGroup()
                        .addComponent(welcomeMessageLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(userLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(back, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(minimize, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(close, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(contributionHistoryScroll, javax.swing.GroupLayout.DEFAULT_SIZE, 633, Short.MAX_VALUE)
                    .addComponent(activePaluwaganScroll)
                    .addGroup(maiPanelLayout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(viewAllBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(maiPanelLayout.createSequentialGroup()
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(payNowBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(maiPanelLayout.createSequentialGroup()
                        .addComponent(jLabel7)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(contributionHistoryScroll1))
                .addContainerGap())
        );
        maiPanelLayout.setVerticalGroup(
            maiPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(sidePanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(maiPanelLayout.createSequentialGroup()
                .addGroup(maiPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(maiPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(minimize, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                        .addComponent(close, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(back, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(maiPanelLayout.createSequentialGroup()
                        .addGroup(maiPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(userLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(welcomeMessageLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(maiPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(viewAllBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(activePaluwaganScroll, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(maiPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(payNowBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(contributionHistoryScroll, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel7)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(contributionHistoryScroll1, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(maiPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(maiPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        setSize(new java.awt.Dimension(900, 600));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void myProfileBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_myProfileBtnMouseEntered
        myProfileBtn.setBackground(new Color(72, 72, 225));
    }//GEN-LAST:event_myProfileBtnMouseEntered

    private void myProfileBtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_myProfileBtnMouseExited
        myProfileBtn.setBackground(new Color(102,102,255));
    }//GEN-LAST:event_myProfileBtnMouseExited

    private void myProfileBtnMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_myProfileBtnMousePressed
        myProfileBtn.setBackground(new Color(102,102,255));
    }//GEN-LAST:event_myProfileBtnMousePressed

    private void myProfileBtnMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_myProfileBtnMouseReleased
        myProfileBtn.setBackground(new Color(72, 72, 225));
    }//GEN-LAST:event_myProfileBtnMouseReleased

    private void myProfileBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_myProfileBtnActionPerformed
        C_MyProfile profile = new C_MyProfile(loggedInClientId);
        profile.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_myProfileBtnActionPerformed

    private void browsePaluwaganBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_browsePaluwaganBtnMouseEntered
        browsePaluwaganBtn.setBackground(new Color(102, 102, 102));
    }//GEN-LAST:event_browsePaluwaganBtnMouseEntered

    private void browsePaluwaganBtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_browsePaluwaganBtnMouseExited
        browsePaluwaganBtn.setBackground(new Color(51,51,51));
    }//GEN-LAST:event_browsePaluwaganBtnMouseExited

    private void browsePaluwaganBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_browsePaluwaganBtnActionPerformed
        C_BrowsePaluwagan browseScreen = new C_BrowsePaluwagan(loggedInClientId); 
        browseScreen.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_browsePaluwaganBtnActionPerformed

    private void myPaluwaganBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_myPaluwaganBtnMouseEntered
        myPaluwaganBtn.setBackground(new Color(102, 102, 102));
    }//GEN-LAST:event_myPaluwaganBtnMouseEntered

    private void myPaluwaganBtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_myPaluwaganBtnMouseExited
        myPaluwaganBtn.setBackground(new Color(51,51,51));
    }//GEN-LAST:event_myPaluwaganBtnMouseExited

    private void myPaluwaganBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_myPaluwaganBtnActionPerformed
        C_MyPaluwagan myPaluwagan = new C_MyPaluwagan(loggedInClientId);
        myPaluwagan.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_myPaluwaganBtnActionPerformed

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
                new C_Auth().setVisible(true);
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

    private void homeBtnMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_homeBtnMouseClicked
        new C_Home(loggedInClientId).setVisible(true);
        this.dispose();
    }//GEN-LAST:event_homeBtnMouseClicked

    private void homeBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_homeBtnMouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_homeBtnMouseEntered

    private void homeBtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_homeBtnMouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_homeBtnMouseExited

    private void homeBtnMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_homeBtnMousePressed
        // TODO add your handling code here:
    }//GEN-LAST:event_homeBtnMousePressed

    private void homeBtnMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_homeBtnMouseReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_homeBtnMouseReleased

    private void homeBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_homeBtnActionPerformed
        C_Home home = new C_Home(loggedInClientId);
        home.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_homeBtnActionPerformed

    private void myProfileBtnMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_myProfileBtnMouseClicked
        C_MyProfile profile = new C_MyProfile(loggedInClientId);
        profile.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_myProfileBtnMouseClicked

    private void browsePaluwaganBtnMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_browsePaluwaganBtnMouseClicked
        C_BrowsePaluwagan browseScreen = new C_BrowsePaluwagan(loggedInClientId); 
        browseScreen.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_browsePaluwaganBtnMouseClicked

    private void myPaluwaganBtnMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_myPaluwaganBtnMouseClicked
        C_MyPaluwagan myPaluwagan = new C_MyPaluwagan(loggedInClientId);
        myPaluwagan.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_myPaluwaganBtnMouseClicked

    private void closeMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_closeMouseClicked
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
    }//GEN-LAST:event_closeMouseClicked

    private void minimizeMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_minimizeMouseClicked
        this.setState(JFrame.ICONIFIED);
    }//GEN-LAST:event_minimizeMouseClicked

    private void backMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_backMouseClicked

    }//GEN-LAST:event_backMouseClicked

    private void closeMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_closeMouseEntered
        close.setForeground(new Color(255,102,102));
    }//GEN-LAST:event_closeMouseEntered

    private void closeMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_closeMouseExited
        close.setForeground(new Color(0,0,0));
    }//GEN-LAST:event_closeMouseExited

    private void payNowBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_payNowBtnMouseEntered
        payNowBtn.setBackground(new Color(72, 72, 225));
    }//GEN-LAST:event_payNowBtnMouseEntered

    private void payNowBtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_payNowBtnMouseExited
        payNowBtn.setBackground(new Color(102,102,255));
    }//GEN-LAST:event_payNowBtnMouseExited

    private void viewAllBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_viewAllBtnMouseEntered
        viewAllBtn.setBackground(new Color(88, 174, 88));
    }//GEN-LAST:event_viewAllBtnMouseEntered

    private void viewAllBtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_viewAllBtnMouseExited
       viewAllBtn.setBackground(new Color(118,204,118));
    }//GEN-LAST:event_viewAllBtnMouseExited

    private void viewAllBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_viewAllBtnActionPerformed
        C_MyPaluwagan myPaluwagan = new C_MyPaluwagan(loggedInClientId);
        myPaluwagan.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_viewAllBtnActionPerformed

    private void payNowBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_payNowBtnActionPerformed
        C_MyPaluwagan myPaluwagan = new C_MyPaluwagan(loggedInClientId);
        myPaluwagan.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_payNowBtnActionPerformed

    private void minimizeMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_minimizeMouseEntered
        minimize.setForeground(new Color(200, 200, 200)); 
    }//GEN-LAST:event_minimizeMouseEntered

    private void minimizeMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_minimizeMouseExited
        minimize.setForeground(new Color(0, 0, 0));
    }//GEN-LAST:event_minimizeMouseExited

    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new C_Home().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JScrollPane activePaluwaganScroll;
    private javax.swing.JTable activePaluwaganTable;
    private javax.swing.JLabel back;
    private javax.swing.JButton browsePaluwaganBtn;
    private javax.swing.JLabel close;
    private javax.swing.JScrollPane contributionHistoryScroll;
    private javax.swing.JScrollPane contributionHistoryScroll1;
    private javax.swing.JTable contributionHistoryTable;
    private javax.swing.JButton homeBtn;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel maiPanel;
    private javax.swing.JLabel minimize;
    private javax.swing.JButton myPaluwaganBtn;
    private javax.swing.JButton myProfileBtn;
    private javax.swing.JButton payNowBtn;
    private javax.swing.JTable releasedPayoutTable;
    private javax.swing.JPanel sidePanel;
    private javax.swing.JLabel signOut1;
    private javax.swing.JLabel userLabel;
    private javax.swing.JButton viewAllBtn;
    private javax.swing.JLabel welcomeMessageLabel1;
    // End of variables declaration//GEN-END:variables

}
