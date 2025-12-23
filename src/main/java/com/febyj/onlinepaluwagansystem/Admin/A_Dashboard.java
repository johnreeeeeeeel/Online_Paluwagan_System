package com.febyj.onlinepaluwagansystem.Admin;

import java.awt.*;
import java.sql.*;
import java.text.*;
import java.util.logging.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;

public final class A_Dashboard extends javax.swing.JFrame {
    private Connection connection;
    private DefaultTableModel contributionTableModel;
    private DefaultTableModel releasedPayoutTableModel;

    public A_Dashboard() {
        initComponents();
        Connect();
        fetchClientCounts();
        initializeContributionHistoryTable();
        populateContributionHistoryTable();
        initializeReleasedPayoutTable();
        populateReleasedPayoutTable();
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

    private void fetchClientCounts() {
        fetchApprovedClientsCount();
        fetchPendingClientsCount();
        fetchDisapprovedClientsCount();
        fetchPaluwaganPlansCount();
        fetchActiveClientsCount();
    }

    private void fetchApprovedClientsCount() {
        String query = "SELECT COUNT(*) FROM clients WHERE status = 'approved'";
        try (PreparedStatement pstmt = connection.prepareStatement(query);
             ResultSet rs = pstmt.executeQuery()) {
            if (rs.next()) {
                int count = rs.getInt(1);
                SwingUtilities.invokeLater(() -> approvedClientsDisplay.setText(String.valueOf(count)));
            }
        } catch (SQLException ex) {
            Logger.getLogger(A_Dashboard.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(this, "Error fetching approved clients count.", "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void fetchPendingClientsCount() {
        String query = "SELECT COUNT(*) FROM clients WHERE status = 'pending'";
        try (PreparedStatement pstmt = connection.prepareStatement(query);
             ResultSet rs = pstmt.executeQuery()) {
            if (rs.next()) {
                int count = rs.getInt(1);
                SwingUtilities.invokeLater(() -> pendingClientsDisplay.setText(String.valueOf(count)));
            }
        } catch (SQLException ex) {
            Logger.getLogger(A_Dashboard.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(this, "Error fetching pending clients count.", "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void fetchDisapprovedClientsCount() {
        String query = "SELECT COUNT(*) FROM clients WHERE status = 'disapproved'";
        try (PreparedStatement pstmt = connection.prepareStatement(query);
             ResultSet rs = pstmt.executeQuery()) {
            if (rs.next()) {
                int count = rs.getInt(1);
                SwingUtilities.invokeLater(() -> dissaprovedClientsDisplay.setText(String.valueOf(count)));
            }
        } catch (SQLException ex) {
            Logger.getLogger(A_Dashboard.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(this, "Error fetching disapproved clients count.", "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void fetchPaluwaganPlansCount() {
        String query = "SELECT COUNT(*) FROM paluwagan_plan";
        try (PreparedStatement pstmt = connection.prepareStatement(query);
             ResultSet rs = pstmt.executeQuery()) {
            if (rs.next()) {
                int count = rs.getInt(1);
                SwingUtilities.invokeLater(() -> paluwaganPlansDisplay.setText(String.valueOf(count)));
            }
        } catch (SQLException ex) {
            Logger.getLogger(A_Dashboard.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(this, "Error fetching paluwagan plans count.", "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void fetchActiveClientsCount() {
        String query = "SELECT COUNT(DISTINCT client_id) FROM paluwagan_active";
        try (PreparedStatement pstmt = connection.prepareStatement(query);
             ResultSet rs = pstmt.executeQuery()) {
            if (rs.next()) {
                int count = rs.getInt(1);
                SwingUtilities.invokeLater(() -> clientActiveDisplay.setText(String.valueOf(count)));
            }
        } catch (SQLException ex) {
            Logger.getLogger(A_Dashboard.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(this, "Error fetching active clients count.", "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void initializeContributionHistoryTable() {
        String[] columns = {"Client ID", "Plan ID", "Payment ID", "Payment Amount", "Payment Date", "Payment Method"};
        contributionTableModel = new DefaultTableModel(columns, 0);
        contributionHistoryTable.setModel(contributionTableModel);
        contributionHistoryTable.setFillsViewportHeight(true);
        contributionHistoryTable.setRowHeight(28);
        contributionHistoryTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        contributionHistoryTable.setShowGrid(false);
        contributionHistoryTable.setBackground(Color.WHITE);

        // COLUMN SIZES
        TableColumnModel columnModel = contributionHistoryTable.getColumnModel();
        columnModel.getColumn(0).setPreferredWidth(80); // Client ID
        columnModel.getColumn(1).setPreferredWidth(80); // Plan ID
        columnModel.getColumn(2).setPreferredWidth(80); // Payment ID
        columnModel.getColumn(3).setPreferredWidth(100); // Payment Amount
        columnModel.getColumn(4).setPreferredWidth(100); // Payment Date
        columnModel.getColumn(5).setPreferredWidth(100); // Payment Method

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

    private void populateContributionHistoryTable() {
        contributionTableModel.setRowCount(0);
        System.out.println("Fetching all recent payments for admin dashboard");

        if (connection == null) {
            JOptionPane.showMessageDialog(this, "Database not connected.", "Error", JOptionPane.ERROR_MESSAGE);
            contributionTableModel.addRow(new Object[]{"", "", "", "Error loading payments", "", ""});
            return;
        }

        String query = "SELECT p.client_id, p.paluwagan_id, p.payment_id, p.contributions_amount, p.payment_date, p.payment_method FROM paluwagan_payments p ORDER BY p.payment_date";

        try (PreparedStatement pstmt = connection.prepareStatement(query)) {
            ResultSet rs = pstmt.executeQuery();
            int rowCount = 0;
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

            while (rs.next()) {
                rowCount++;
                int clientId = rs.getInt("client_id");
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

                contributionTableModel.addRow(new Object[]{
                    clientId,
                    planId,
                    paymentId,
                    String.format("%.2f", amount),
                    paymentDate != null ? dateFormat.format(paymentDate) : "N/A",
                    paymentMethod
                });
            }

            System.out.println("Contribution history rows found: " + rowCount);
            if (rowCount == 0) {
                contributionTableModel.addRow(new Object[]{"", "", "", "No Payments Yet", "", ""});
            }

            contributionTableModel.fireTableDataChanged();
        } catch (SQLException ex) {
            Logger.getLogger(A_Dashboard.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(this, "Error fetching contribution history: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            contributionTableModel.addRow(new Object[]{"", "", "", "Error loading payments", "", ""});
        }
    }
    
    private void initializeReleasedPayoutTable() {
        String[] columns = {"Client ID", "Plan ID", "Payout ID", "Payout Amount", "Payout Date"};
        releasedPayoutTableModel = new DefaultTableModel(columns, 0);
        releasedPayoutTable.setModel(releasedPayoutTableModel);
        releasedPayoutTable.setFillsViewportHeight(true);
        releasedPayoutTable.setRowHeight(28);
        releasedPayoutTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        releasedPayoutTable.setShowGrid(false);
        releasedPayoutTable.setBackground(Color.WHITE);

        // COLUMN SIZES
        TableColumnModel columnModel = releasedPayoutTable.getColumnModel();
        columnModel.getColumn(0).setPreferredWidth(80); // Client ID
        columnModel.getColumn(1).setPreferredWidth(80); // Plan ID
        columnModel.getColumn(2).setPreferredWidth(80); // Payout ID
        columnModel.getColumn(3).setPreferredWidth(100); // Payout Amount
        columnModel.getColumn(4).setPreferredWidth(100); // Payout Date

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

        // APPLY CUSTOM RENDERER TO ALL COLUMNS
        for (int i = 0; i < columnModel.getColumnCount(); i++) {
            columnModel.getColumn(i).setCellRenderer(customRenderer);
        }

        // CUSTOM HEADER
        JTableHeader header = releasedPayoutTable.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 14));
        header.setBackground(new Color(102, 102, 255));
        header.setForeground(Color.WHITE);

        releasedPayoutTable.repaint();
    }

    private void populateReleasedPayoutTable() {
        releasedPayoutTableModel.setRowCount(0);
        System.out.println("Fetching released payouts for admin dashboard");

        if (connection == null) {
            JOptionPane.showMessageDialog(this, "Database not connected.", "Error", JOptionPane.ERROR_MESSAGE);
            releasedPayoutTableModel.addRow(new Object[]{"", "", "", "Error loading payouts", ""});
            return;
        }

        String query = "SELECT pp.client_id, pp.paluwagan_id, pp.payout_id, pp.payout_amount, pp.payout_date " +
                       "FROM paluwagan_payout pp " +
                       "INNER JOIN paluwagan_active pa ON pp.client_id = pa.client_id AND pp.paluwagan_id = pa.paluwagan_id " +
                       "WHERE pa.status = 'released' " +
                       "ORDER BY pp.payout_date";

        try (PreparedStatement pstmt = connection.prepareStatement(query)) {
            ResultSet rs = pstmt.executeQuery();
            int rowCount = 0;
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

            while (rs.next()) {
                rowCount++;
                int clientId = rs.getInt("client_id");
                int planId = rs.getInt("paluwagan_id");
                int payoutId = rs.getInt("payout_id");
                double amount = rs.getDouble("payout_amount");
                Date payoutDate = rs.getDate("payout_date");

                releasedPayoutTableModel.addRow(new Object[]{
                    clientId,
                    planId,
                    payoutId,
                    String.format("%.2f", amount),
                    payoutDate != null ? dateFormat.format(payoutDate) : "N/A"
                });
            }

            System.out.println("Released payout rows found: " + rowCount);
            if (rowCount == 0) {
                releasedPayoutTableModel.addRow(new Object[]{"", "", "", "No Released Yet", ""});
            }

            releasedPayoutTableModel.fireTableDataChanged();
        } catch (SQLException ex) {
            Logger.getLogger(A_Dashboard.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(this, "Error fetching released payouts: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            releasedPayoutTableModel.addRow(new Object[]{"", "", "", "Error loading payouts", ""});
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        maiPanel = new javax.swing.JPanel();
        sidePanel = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        clientListBtn = new javax.swing.JButton();
        paluwaganPlansBtn = new javax.swing.JButton();
        releasePayoutBtn = new javax.swing.JButton();
        addPlanBtn = new javax.swing.JButton();
        signOut1 = new javax.swing.JLabel();
        dashboardBtn = new javax.swing.JButton();
        back = new javax.swing.JLabel();
        minimize = new javax.swing.JLabel();
        close = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        needApprovalClientsPanel = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        approvedClientsDisplay = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        clientActiveDisplay = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        paluwaganPlansDisplay = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        dissaprovedClientsDisplay = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        pendingClientsDisplay = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        contributionHistoryScroll = new javax.swing.JScrollPane();
        contributionHistoryTable = new javax.swing.JTable();
        jLabel5 = new javax.swing.JLabel();
        contributionHistoryScroll1 = new javax.swing.JScrollPane();
        releasedPayoutTable = new javax.swing.JTable();
        jLabel7 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(900, 601));
        setUndecorated(true);
        setResizable(false);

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
        clientListBtn.setBorder(null);
        clientListBtn.setBorderPainted(false);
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
            public void mousePressed(java.awt.event.MouseEvent evt) {
                clientListBtnMousePressed(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                clientListBtnMouseReleased(evt);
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
        dashboardBtn.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(118, 204, 118), 3));
        dashboardBtn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        dashboardBtn.setFocusPainted(false);
        dashboardBtn.setFocusable(false);
        dashboardBtn.setIconTextGap(10);
        dashboardBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                dashboardBtnMouseClicked(evt);
            }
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
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 207, Short.MAX_VALUE)
                .addComponent(addPlanBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(signOut1, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(9, 9, 9))
        );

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

        jLabel3.setFont(new java.awt.Font("Segoe UI Black", 0, 36)); // NOI18N
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel3.setText("Admin Dashboard");

        needApprovalClientsPanel.setBackground(new java.awt.Color(255, 255, 255));

        jLabel4.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setText("Approved Clients");

        approvedClientsDisplay.setFont(new java.awt.Font("Segoe UI Black", 0, 48)); // NOI18N
        approvedClientsDisplay.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        approvedClientsDisplay.setText("01");
        approvedClientsDisplay.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        approvedClientsDisplay.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                approvedClientsDisplayMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                approvedClientsDisplayMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                approvedClientsDisplayMouseExited(evt);
            }
        });

        javax.swing.GroupLayout needApprovalClientsPanelLayout = new javax.swing.GroupLayout(needApprovalClientsPanel);
        needApprovalClientsPanel.setLayout(needApprovalClientsPanelLayout);
        needApprovalClientsPanelLayout.setHorizontalGroup(
            needApprovalClientsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(needApprovalClientsPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(approvedClientsDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, needApprovalClientsPanelLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        needApprovalClientsPanelLayout.setVerticalGroup(
            needApprovalClientsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, needApprovalClientsPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(approvedClientsDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel4)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));

        jLabel6.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setText("Active Plans");

        clientActiveDisplay.setFont(new java.awt.Font("Segoe UI Black", 0, 48)); // NOI18N
        clientActiveDisplay.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        clientActiveDisplay.setText("01");
        clientActiveDisplay.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        clientActiveDisplay.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                clientActiveDisplayMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                clientActiveDisplayMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                clientActiveDisplayMouseExited(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(clientActiveDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(clientActiveDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel6)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));

        jLabel8.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel8.setText("Paluwagan Plans");

        paluwaganPlansDisplay.setFont(new java.awt.Font("Segoe UI Black", 0, 48)); // NOI18N
        paluwaganPlansDisplay.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        paluwaganPlansDisplay.setText("01");
        paluwaganPlansDisplay.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        paluwaganPlansDisplay.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                paluwaganPlansDisplayMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                paluwaganPlansDisplayMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                paluwaganPlansDisplayMouseExited(evt);
            }
        });

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(paluwaganPlansDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(paluwaganPlansDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel8)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));
        jPanel7.setMaximumSize(new java.awt.Dimension(80, 80));
        jPanel7.setMinimumSize(new java.awt.Dimension(80, 80));
        jPanel7.setPreferredSize(new java.awt.Dimension(80, 80));

        dissaprovedClientsDisplay.setFont(new java.awt.Font("Segoe UI Black", 0, 24)); // NOI18N
        dissaprovedClientsDisplay.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        dissaprovedClientsDisplay.setText("01");
        dissaprovedClientsDisplay.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        dissaprovedClientsDisplay.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                dissaprovedClientsDisplayMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                dissaprovedClientsDisplayMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                dissaprovedClientsDisplayMouseExited(evt);
            }
        });

        jLabel13.setFont(new java.awt.Font("Segoe UI Historic", 0, 10)); // NOI18N
        jLabel13.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel13.setText("Disapproved");

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));
        jPanel6.setMaximumSize(new java.awt.Dimension(80, 80));
        jPanel6.setMinimumSize(new java.awt.Dimension(80, 80));
        jPanel6.setPreferredSize(new java.awt.Dimension(80, 80));

        pendingClientsDisplay.setFont(new java.awt.Font("Segoe UI Black", 0, 24)); // NOI18N
        pendingClientsDisplay.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        pendingClientsDisplay.setText("01");
        pendingClientsDisplay.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        pendingClientsDisplay.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                pendingClientsDisplayMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                pendingClientsDisplayMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                pendingClientsDisplayMouseExited(evt);
            }
        });

        jLabel10.setFont(new java.awt.Font("Segoe UI Historic", 0, 10)); // NOI18N
        jLabel10.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel10.setText("Pending");

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pendingClientsDisplay, javax.swing.GroupLayout.DEFAULT_SIZE, 68, Short.MAX_VALUE)
                    .addComponent(jLabel10, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 68, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pendingClientsDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel10)
                .addContainerGap(16, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(dissaprovedClientsDisplay, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel13, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel7Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(dissaprovedClientsDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel13)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        contributionHistoryScroll.setBorder(null);
        contributionHistoryScroll.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        contributionHistoryScroll.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        contributionHistoryTable.setBackground(new java.awt.Color(244, 244, 244));
        contributionHistoryTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Client ID", "Plan ID", "Payment ID", "Payment Amount", "Payment Date", "Payment Method"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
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
            contributionHistoryTable.getColumnModel().getColumn(4).setHeaderValue("Payment Date");
            contributionHistoryTable.getColumnModel().getColumn(5).setResizable(false);
            contributionHistoryTable.getColumnModel().getColumn(5).setHeaderValue("Payment Method");
        }

        jLabel5.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        jLabel5.setText("Payment History");

        contributionHistoryScroll1.setBorder(null);
        contributionHistoryScroll1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        contributionHistoryScroll1.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        releasedPayoutTable.setBackground(new java.awt.Color(244, 244, 244));
        releasedPayoutTable.setModel(new javax.swing.table.DefaultTableModel(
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
                "Client ID", "Plan ID", "Payout ID", "Payout Amount", "Payout Date"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        releasedPayoutTable.getTableHeader().setResizingAllowed(false);
        releasedPayoutTable.getTableHeader().setReorderingAllowed(false);
        contributionHistoryScroll1.setViewportView(releasedPayoutTable);
        if (releasedPayoutTable.getColumnModel().getColumnCount() > 0) {
            releasedPayoutTable.getColumnModel().getColumn(0).setResizable(false);
            releasedPayoutTable.getColumnModel().getColumn(1).setResizable(false);
            releasedPayoutTable.getColumnModel().getColumn(2).setResizable(false);
            releasedPayoutTable.getColumnModel().getColumn(3).setResizable(false);
            releasedPayoutTable.getColumnModel().getColumn(4).setResizable(false);
        }

        jLabel7.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        jLabel7.setText("Released Payout");

        javax.swing.GroupLayout maiPanelLayout = new javax.swing.GroupLayout(maiPanel);
        maiPanel.setLayout(maiPanelLayout);
        maiPanelLayout.setHorizontalGroup(
            maiPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(maiPanelLayout.createSequentialGroup()
                .addComponent(sidePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(maiPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(maiPanelLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(maiPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(maiPanelLayout.createSequentialGroup()
                                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 410, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(back, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(minimize, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(close, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(maiPanelLayout.createSequentialGroup()
                                .addGroup(maiPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(maiPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addGroup(maiPanelLayout.createSequentialGroup()
                                            .addComponent(jLabel5)
                                            .addGap(467, 467, 467))
                                        .addComponent(contributionHistoryScroll, javax.swing.GroupLayout.PREFERRED_SIZE, 620, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(contributionHistoryScroll1, javax.swing.GroupLayout.PREFERRED_SIZE, 620, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel7))
                                .addGap(0, 13, Short.MAX_VALUE)))
                        .addContainerGap())
                    .addGroup(maiPanelLayout.createSequentialGroup()
                        .addGap(56, 56, 56)
                        .addComponent(needApprovalClientsPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
        maiPanelLayout.setVerticalGroup(
            maiPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(sidePanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(maiPanelLayout.createSequentialGroup()
                .addGap(1, 1, 1)
                .addGroup(maiPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(maiPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(minimize, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                        .addComponent(close, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(back, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addGroup(maiPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(needApprovalClientsPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel7, javax.swing.GroupLayout.DEFAULT_SIZE, 144, Short.MAX_VALUE))
                .addGap(29, 29, 29)
                .addComponent(jLabel5)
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

        setSize(new java.awt.Dimension(900, 601));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void clientListBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clientListBtnActionPerformed
        new A_ClientLists().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_clientListBtnActionPerformed

    private void paluwaganPlansBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_paluwaganPlansBtnActionPerformed
        new A_PaluwaganPlans().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_paluwaganPlansBtnActionPerformed

    private void releasePayoutBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_releasePayoutBtnActionPerformed
        new A_PaluwaganActive().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_releasePayoutBtnActionPerformed

    private void addPlanBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addPlanBtnActionPerformed
        new A_AddPlanPopup(this, connection);
    }//GEN-LAST:event_addPlanBtnActionPerformed

    private void backMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_backMouseClicked

    }//GEN-LAST:event_backMouseClicked

    private void minimizeMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_minimizeMouseClicked
        this.setState(JFrame.ICONIFIED);
    }//GEN-LAST:event_minimizeMouseClicked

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

    private void clientListBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_clientListBtnMouseEntered
        clientListBtn.setBackground(new Color(72, 72, 225));
    }//GEN-LAST:event_clientListBtnMouseEntered

    private void clientListBtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_clientListBtnMouseExited
        clientListBtn.setBackground(new Color(102,102,255));
    }//GEN-LAST:event_clientListBtnMouseExited

    private void paluwaganPlansBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_paluwaganPlansBtnMouseEntered
        paluwaganPlansBtn.setBackground(new Color(102, 102, 102));
    }//GEN-LAST:event_paluwaganPlansBtnMouseEntered

    private void paluwaganPlansBtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_paluwaganPlansBtnMouseExited
        paluwaganPlansBtn.setBackground(new Color(51,51,51));
    }//GEN-LAST:event_paluwaganPlansBtnMouseExited

    private void releasePayoutBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_releasePayoutBtnMouseEntered
        releasePayoutBtn.setBackground(new Color(102, 102, 102)); 
    }//GEN-LAST:event_releasePayoutBtnMouseEntered

    private void releasePayoutBtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_releasePayoutBtnMouseExited
        releasePayoutBtn.setBackground(new Color(51,51,51));
    }//GEN-LAST:event_releasePayoutBtnMouseExited

    private void addPlanBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_addPlanBtnMouseEntered
        addPlanBtn.setBackground(new Color(88, 174, 88));
    }//GEN-LAST:event_addPlanBtnMouseEntered

    private void addPlanBtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_addPlanBtnMouseExited
        addPlanBtn.setBackground(new Color(118,204,118));
    }//GEN-LAST:event_addPlanBtnMouseExited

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

    private void clientListBtnMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_clientListBtnMousePressed
        clientListBtn.setBackground(new Color(102,102,255));
    }//GEN-LAST:event_clientListBtnMousePressed

    private void clientListBtnMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_clientListBtnMouseReleased
        clientListBtn.setBackground(new Color(72, 72, 225));
    }//GEN-LAST:event_clientListBtnMouseReleased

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

    private void dashboardBtnMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_dashboardBtnMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_dashboardBtnMouseClicked

    private void approvedClientsDisplayMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_approvedClientsDisplayMouseEntered
        approvedClientsDisplay.setBorder(new LineBorder(Color.BLACK, 1));
    }//GEN-LAST:event_approvedClientsDisplayMouseEntered

    private void approvedClientsDisplayMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_approvedClientsDisplayMouseExited
       approvedClientsDisplay.setBorder(null);
    }//GEN-LAST:event_approvedClientsDisplayMouseExited

    private void clientActiveDisplayMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_clientActiveDisplayMouseEntered
        clientActiveDisplay.setBorder(new LineBorder(Color.BLACK, 1));
    }//GEN-LAST:event_clientActiveDisplayMouseEntered

    private void clientActiveDisplayMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_clientActiveDisplayMouseExited
        clientActiveDisplay.setBorder(null);
    }//GEN-LAST:event_clientActiveDisplayMouseExited

    private void paluwaganPlansDisplayMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_paluwaganPlansDisplayMouseEntered
         paluwaganPlansDisplay.setBorder(new LineBorder(Color.BLACK, 1));
    }//GEN-LAST:event_paluwaganPlansDisplayMouseEntered

    private void paluwaganPlansDisplayMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_paluwaganPlansDisplayMouseExited
         paluwaganPlansDisplay.setBorder(null);
    }//GEN-LAST:event_paluwaganPlansDisplayMouseExited

    private void pendingClientsDisplayMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pendingClientsDisplayMouseEntered
        pendingClientsDisplay.setBorder(new LineBorder(Color.BLACK, 1));
    }//GEN-LAST:event_pendingClientsDisplayMouseEntered

    private void pendingClientsDisplayMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pendingClientsDisplayMouseExited
        pendingClientsDisplay.setBorder(null);
    }//GEN-LAST:event_pendingClientsDisplayMouseExited

    private void dissaprovedClientsDisplayMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_dissaprovedClientsDisplayMouseEntered
        dissaprovedClientsDisplay.setBorder(new LineBorder(Color.BLACK, 1));
    }//GEN-LAST:event_dissaprovedClientsDisplayMouseEntered

    private void dissaprovedClientsDisplayMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_dissaprovedClientsDisplayMouseExited
        dissaprovedClientsDisplay.setBorder(null);
    }//GEN-LAST:event_dissaprovedClientsDisplayMouseExited

    private void approvedClientsDisplayMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_approvedClientsDisplayMouseClicked
        new A_ClientLists().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_approvedClientsDisplayMouseClicked

    private void pendingClientsDisplayMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pendingClientsDisplayMouseClicked
        new A_ClientLists().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_pendingClientsDisplayMouseClicked

    private void dissaprovedClientsDisplayMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_dissaprovedClientsDisplayMouseClicked
        new A_ClientLists().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_dissaprovedClientsDisplayMouseClicked

    private void clientActiveDisplayMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_clientActiveDisplayMouseClicked
        new A_PaluwaganActive().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_clientActiveDisplayMouseClicked

    private void paluwaganPlansDisplayMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_paluwaganPlansDisplayMouseClicked
        new A_PaluwaganPlans().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_paluwaganPlansDisplayMouseClicked

    private void closeMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_closeMouseEntered
        close.setForeground(new Color(255,102,102));
    }//GEN-LAST:event_closeMouseEntered

    private void closeMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_closeMouseExited
        close.setForeground(new Color(0,0,0));
    }//GEN-LAST:event_closeMouseExited

    private void minimizeMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_minimizeMouseEntered
        minimize.setForeground(new Color(200, 200, 200));
    }//GEN-LAST:event_minimizeMouseEntered

    private void minimizeMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_minimizeMouseExited
        minimize.setForeground(new Color(0, 0, 0));
    }//GEN-LAST:event_minimizeMouseExited

    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new A_Dashboard().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addPlanBtn;
    private javax.swing.JLabel approvedClientsDisplay;
    private javax.swing.JLabel back;
    private javax.swing.JLabel clientActiveDisplay;
    private javax.swing.JButton clientListBtn;
    private javax.swing.JLabel close;
    private javax.swing.JScrollPane contributionHistoryScroll;
    private javax.swing.JScrollPane contributionHistoryScroll1;
    private javax.swing.JTable contributionHistoryTable;
    private javax.swing.JButton dashboardBtn;
    private javax.swing.JLabel dissaprovedClientsDisplay;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel maiPanel;
    private javax.swing.JLabel minimize;
    private javax.swing.JPanel needApprovalClientsPanel;
    private javax.swing.JButton paluwaganPlansBtn;
    private javax.swing.JLabel paluwaganPlansDisplay;
    private javax.swing.JLabel pendingClientsDisplay;
    private javax.swing.JButton releasePayoutBtn;
    private javax.swing.JTable releasedPayoutTable;
    private javax.swing.JPanel sidePanel;
    private javax.swing.JLabel signOut1;
    // End of variables declaration//GEN-END:variables

    public static class pendingClientsPanel {

        public pendingClientsPanel() {
        }
    }
}
