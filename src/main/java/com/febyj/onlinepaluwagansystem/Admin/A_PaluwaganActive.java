package com.febyj.onlinepaluwagansystem.Admin;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Random;
import java.util.logging.*;
import javax.swing.*;

public class A_PaluwaganActive extends javax.swing.JFrame {

    private JPanel[] paluwaganDisplayPanels;
    private Connection connection;
    private JLabel[] statusDisplays;
    private JLabel[] contributionLeftDisplays; 

    public A_PaluwaganActive() {
        initComponents();
        Connect();
        initializePaluwaganDisplay();
        displayPaluwaganActive();
        CustomizeFields();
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

    private void customizeComponent(JComponent component) {
        component.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        component.setOpaque(true);
        component.setBackground(new Color(240, 240, 240));
    }

    public void CustomizeFields() {
        // DISPLAY 1
        customizeComponent(paluwaganNameDisplay1);
        customizeComponent(paluwaganIdDisplay1);
        customizeComponent(chosenSlotDisplay1);
        customizeComponent(PayoutDateDisplay1);
        customizeComponent(JoinedDateDisplay1);
        customizeComponent(statusDisplay1);
        customizeComponent(contributionLeftDisplay1);

        // DISPLAY 2
        customizeComponent(paluwaganNameDisplay2);
        customizeComponent(paluwaganIdDisplay2);
        customizeComponent(chosenSlotDisplay2);
        customizeComponent(PayoutDateDisplay2);
        customizeComponent(JoinedDateDisplay2);
        customizeComponent(statusDisplay2);
        customizeComponent(contributionLeftDisplay2);

        // DISPLAY 3
        customizeComponent(paluwaganNameDisplay3);
        customizeComponent(paluwaganIdDisplay3);
        customizeComponent(chosenSlotDisplay3);
        customizeComponent(PayoutDateDisplay3);
        customizeComponent(JoinedDateDisplay3);
        customizeComponent(statusDisplay3);
        customizeComponent(contributionLeftDisplay3);

        // DISPLAY 4
        customizeComponent(paluwaganNameDisplay4);
        customizeComponent(paluwaganIdDisplay4);
        customizeComponent(chosenSlotDisplay4);
        customizeComponent(PayoutDateDisplay4);
        customizeComponent(JoinedDateDisplay4);
        customizeComponent(statusDisplay4);
        customizeComponent(contributionLeftDisplay4);

        // DISPLAY 5
        customizeComponent(paluwaganNameDisplay5);
        customizeComponent(paluwaganIdDisplay5);
        customizeComponent(chosenSlotDisplay5);
        customizeComponent(PayoutDateDisplay5);
        customizeComponent(JoinedDateDisplay5);
        customizeComponent(statusDisplay5);
        customizeComponent(contributionLeftDisplay5);

        // DISPLAY 6
        customizeComponent(paluwaganNameDisplay6);
        customizeComponent(paluwaganIdDisplay6);
        customizeComponent(chosenSlotDisplay6);
        customizeComponent(PayoutDateDisplay6);
        customizeComponent(JoinedDateDisplay6);
        customizeComponent(statusDisplay6);
        customizeComponent(contributionLeftDisplay6);
    }

    private void initializePaluwaganDisplay() {
        paluwaganDisplayPanels = new JPanel[]{
            paluwagan1, paluwagan2, paluwagan3, paluwagan4, paluwagan5, paluwagan6
        };
        statusDisplays = new JLabel[]{
            statusDisplay1, statusDisplay2, statusDisplay3, statusDisplay4, statusDisplay5, statusDisplay6
        };
        contributionLeftDisplays = new JLabel[]{
            contributionLeftDisplay1, contributionLeftDisplay2, contributionLeftDisplay3,
            contributionLeftDisplay4, contributionLeftDisplay5, contributionLeftDisplay6
        };

        // MAKE ALL PANELS VISIBLE
        for (int i = 0; i < paluwaganDisplayPanels.length; i++) {
            setPanelToPlaceholder(i);
            if (paluwaganDisplayPanels[i] != null) {
                paluwaganDisplayPanels[i].setVisible(true);
            }
        }
    }

    private void setPanelToPlaceholder(int index) {
        if (index >= paluwaganDisplayPanels.length || paluwaganDisplayPanels[index] == null) {
            return;
        }

        JLabel[][] allLabels = {
            {clientUsernameDisplay1, clientGCashNumberDisplay1, clientIdDisplay1, paluwaganIdDisplay1, paluwaganNameDisplay1, chosenSlotDisplay1, PayoutDateDisplay1, JoinedDateDisplay1},
            {clientUsernameDisplay2, clientGCashNumberDisplay2, clientIdDisplay2, paluwaganIdDisplay2, paluwaganNameDisplay2, chosenSlotDisplay2, PayoutDateDisplay2, JoinedDateDisplay2},
            {clientUsernameDisplay3, clientGCashNumberDisplay3, clientIdDisplay3, paluwaganIdDisplay3, paluwaganNameDisplay3, chosenSlotDisplay3, PayoutDateDisplay3, JoinedDateDisplay3},
            {clientUsernameDisplay4, clientGCashNumberDisplay4, clientIdDisplay4, paluwaganIdDisplay4, paluwaganNameDisplay4, chosenSlotDisplay4, PayoutDateDisplay4, JoinedDateDisplay4},
            {clientUsernameDisplay5, clientGCashNumberDisplay5, clientIdDisplay5, paluwaganIdDisplay5, paluwaganNameDisplay5, chosenSlotDisplay5, PayoutDateDisplay5, JoinedDateDisplay5},
            {clientUsernameDisplay6, clientGCashNumberDisplay6, clientIdDisplay6, paluwaganIdDisplay6, paluwaganNameDisplay6, chosenSlotDisplay6, PayoutDateDisplay6, JoinedDateDisplay6}
        };

        // SET LABELS TO "N/A"
        JLabel[] labels = allLabels[index];
        for (JLabel label : labels) {
            if (label != null) {
                label.setText("N/A");
            }
        }

        if (index < statusDisplays.length && statusDisplays[index] != null) {
            statusDisplays[index].setText("N/A");
        }
        if (index < contributionLeftDisplays.length && contributionLeftDisplays[index] != null) {
            contributionLeftDisplays[index].setText("N/A");
        }
    }

    // DISPLAY ACTIVE PALUWAGAN RECORDS, THOSE NON-RELEASED PAYOUTS
    private void displayPaluwaganActive() {
        if (connection == null) {
            JOptionPane.showMessageDialog(this, "Database connection is not established.", "Connection Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // FETCH ONLY NON-RELEASED RECORDS
        String selectQuery = "SELECT pa.client_id, pa.client_username, pa.gcash_number, pa.paluwagan_id, pa.paluwagan_name, pa.chosen_slot, pa.payout_date, pa.join_date, pa.status, pa.contributions_left, pp.number_of_slots FROM paluwagan_active pa LEFT JOIN paluwagan_plan pp ON pa.paluwagan_id = pp.plan_id WHERE pa.status != 'released' ORDER BY pa.paluwagan_id, pa.chosen_slot";

        try (PreparedStatement pstmt = connection.prepareStatement(selectQuery);
             ResultSet rs = pstmt.executeQuery()) {

            JLabel[][] allLabels = {
                {clientUsernameDisplay1, clientGCashNumberDisplay1, clientIdDisplay1, paluwaganIdDisplay1, paluwaganNameDisplay1, chosenSlotDisplay1, PayoutDateDisplay1, JoinedDateDisplay1},
                {clientUsernameDisplay2, clientGCashNumberDisplay2, clientIdDisplay2, paluwaganIdDisplay2, paluwaganNameDisplay2, chosenSlotDisplay2, PayoutDateDisplay2, JoinedDateDisplay2},
                {clientUsernameDisplay3, clientGCashNumberDisplay3, clientIdDisplay3, paluwaganIdDisplay3, paluwaganNameDisplay3, chosenSlotDisplay3, PayoutDateDisplay3, JoinedDateDisplay3},
                {clientUsernameDisplay4, clientGCashNumberDisplay4, clientIdDisplay4, paluwaganIdDisplay4, paluwaganNameDisplay4, chosenSlotDisplay4, PayoutDateDisplay4, JoinedDateDisplay4},
                {clientUsernameDisplay5, clientGCashNumberDisplay5, clientIdDisplay5, paluwaganIdDisplay5, paluwaganNameDisplay5, chosenSlotDisplay5, PayoutDateDisplay5, JoinedDateDisplay5},
                {clientUsernameDisplay6, clientGCashNumberDisplay6, clientIdDisplay6, paluwaganIdDisplay6, paluwaganNameDisplay6, chosenSlotDisplay6, PayoutDateDisplay6, JoinedDateDisplay6}
            };

            JButton[] allReleasePayoutButtons = {
                releasePayout1, releasePayout2, releasePayout3, releasePayout4, releasePayout5, releasePayout6
            };

            // SET ALL PANELS TO PLACEHOLDER BEFORE POPULATING
            for (int i = 0; i < paluwaganDisplayPanels.length; i++) {
                setPanelToPlaceholder(i);
                paluwaganDisplayPanels[i].setVisible(true);
                
                if (i < allReleasePayoutButtons.length && allReleasePayoutButtons[i] != null) {
                    for (ActionListener al : allReleasePayoutButtons[i].getActionListeners()) {
                        allReleasePayoutButtons[i].removeActionListener(al);
                    }
                }
            }

            // POPULATE PANELS WITH NON-RELEASED DATA
            int panelIndex = 0;
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
            while (rs.next() && panelIndex < paluwaganDisplayPanels.length) {
                JPanel currentPanel = paluwaganDisplayPanels[panelIndex];
                JLabel[] currentLabels = allLabels[panelIndex];
                JButton currentReleaseButton = allReleasePayoutButtons[panelIndex];
                JLabel currentStatusDisplay = statusDisplays[panelIndex];
                JLabel currentContributionDisplay = contributionLeftDisplays[panelIndex];

                if (currentPanel == null || currentLabels == null || currentReleaseButton == null ||
                    currentStatusDisplay == null || currentContributionDisplay == null) {
                    
                    panelIndex++;
                    continue;
                }

                final int clientId = rs.getInt("client_id");
                final String gcashNumber = rs.getString("gcash_number");
                final int paluwaganId = rs.getInt("paluwagan_id");
                final int currentPanelIndex = panelIndex;

                currentLabels[0].setText(rs.getString("client_username"));
                currentLabels[1].setText("GCash No: " + gcashNumber);
                currentLabels[2].setText("Client ID: " + clientId);
                currentLabels[3].setText(String.valueOf(paluwaganId));
                currentLabels[4].setText(rs.getString("paluwagan_name"));
                currentLabels[5].setText(rs.getString("chosen_slot"));
                Timestamp payoutDate = rs.getTimestamp("payout_date");
                currentLabels[6].setText(payoutDate != null ? dateFormat.format(payoutDate) : "Not Set");
                Timestamp joinDate = rs.getTimestamp("join_date");
                currentLabels[7].setText(joinDate != null ? dateFormat.format(joinDate) : "Not Set");
                currentStatusDisplay.setText(rs.getString("status"));

                // SET CONTRIBUTION LEFT
                int contributionsLeft = rs.getInt("contributions_left");
                currentContributionDisplay.setText(String.valueOf(contributionsLeft));

                currentPanel.setVisible(true);
                currentReleaseButton.setEnabled(true);

                // ACTION LISTENER FOR RELEASE PAYOUT BUTTON
                currentReleaseButton.addActionListener(e -> {
                    A_ReleasePayoutPopup releasePopup = new A_ReleasePayoutPopup(A_PaluwaganActive.this, clientId, paluwaganId, gcashNumber, currentPanelIndex);
                    releasePopup.setVisible(true);
                });

                panelIndex++;
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error retrieving paluwagan plans: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void releasePayout(int clientId, int paluwaganId, int panelIndex, String gcashNumber) {
        if (connection == null) {
            JOptionPane.showMessageDialog(this, "Database connection is not established.", "Connection Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            connection.setAutoCommit(false);

            // CHECK STATUS AND CONTRIBUTIONS
            String checkStatusQuery = "SELECT status, contributions_left FROM paluwagan_active WHERE paluwagan_id = ? AND client_id = ?";
            try (PreparedStatement checkStatusStmt = connection.prepareStatement(checkStatusQuery)) {
                checkStatusStmt.setInt(1, paluwaganId);
                checkStatusStmt.setInt(2, clientId);
                ResultSet rs = checkStatusStmt.executeQuery();
                if (rs.next()) {
                    String status = rs.getString("status");
                    int contributionsLeft = rs.getInt("contributions_left");

                    // CHECK IF PAYOUT ALREADY RELEASED
                    if ("released".equalsIgnoreCase(status)) {
                        String message = 
                            """
                            <html>
                            <div style='font-family: "Segoe UI", sans-serif;'>
                                <h2 style='color: red; margin-top: -50px;'>Error</h2>
                                <p style='font-weight: normal;'>
                                    Payout already released for Plan ID: <b>%s</b>, Client ID: <b>%s</b>.
                                </p>
                            </div>
                            </html>
                            """.formatted(paluwaganId, clientId);

                       

                        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
                        connection.rollback();
                        connection.setAutoCommit(true);
                        return;
                    }

                    // CHECK CONTRIBUTIONS
                    if (contributionsLeft > 0) {
                        String message = 
                            """
                            <html>
                            <div style='font-family: "Segoe UI", sans-serif;'>
                                <h2 style='color: red; margin-top: -50px;'>Error</h2>
                                <p style='font-weight: normal;'>
                                    Cannot release payout: <b>%d</b> contributions still pending.
                                </p>
                            </div>
                            </html>
                            """.formatted(contributionsLeft);

                        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
                        connection.rollback();
                        connection.setAutoCommit(true);
                        return;
                    }
                } else {
                    JOptionPane.showMessageDialog(this, "Client ID: " + clientId + " or Plan ID: " + paluwaganId + " not found.", "Error", JOptionPane.ERROR_MESSAGE);
                    connection.rollback();
                    connection.setAutoCommit(true);
                    return;
                }
            }

            // GET PAYOUT AMOUNT
            String checkPlanQuery = "SELECT payout_amount FROM paluwagan_plan WHERE plan_id = ?";
            double payoutAmount;
            try (PreparedStatement checkPlanStmt = connection.prepareStatement(checkPlanQuery)) {
                checkPlanStmt.setInt(1, paluwaganId);
                ResultSet rs = checkPlanStmt.executeQuery();
                if (rs.next()) {
                    payoutAmount = rs.getDouble("payout_amount");
                } else {
                    JOptionPane.showMessageDialog(this, "Plan ID " + paluwaganId + " not found.", "Error", JOptionPane.ERROR_MESSAGE);
                    connection.rollback();
                    connection.setAutoCommit(true);
                    return;
                }
            }

            // VERIFY PALUWAGAN_PAYOUT TABLE EXISTS
            try (Statement stmt = connection.createStatement()) {
                ResultSet rs = stmt.executeQuery("SHOW TABLES LIKE 'paluwagan_payout'");
                if (!rs.next()) {
                    JOptionPane.showMessageDialog(this, "Payout table does not exist.", "Error", JOptionPane.ERROR_MESSAGE);
                    connection.rollback();
                    connection.setAutoCommit(true);
                    return;
                }
            }

            // GENERATE UNIQUE PAYOUT ID
            int payoutId = 0;
            boolean isUnique = false;
            int maxAttempts = 20;
            Random random = new Random();
            String checkIdQuery = "SELECT COUNT(*) FROM paluwagan_payout WHERE payout_id = ?";
            try (PreparedStatement checkIdStmt = connection.prepareStatement(checkIdQuery)) {
                for (int attempt = 0; attempt < maxAttempts && !isUnique; attempt++) {
                    int tempPayoutId = 10000 + random.nextInt(90000);
                    checkIdStmt.setInt(1, tempPayoutId);
                    ResultSet rs = checkIdStmt.executeQuery();
                    if (rs.next() && rs.getInt(1) == 0) {
                        payoutId = tempPayoutId;
                        isUnique = true;
                    }
                }
            }
            if (!isUnique) {
                JOptionPane.showMessageDialog(this, "Unable to generate unique payout ID.", "Error", JOptionPane.ERROR_MESSAGE);
                connection.rollback();
                connection.setAutoCommit(true);
                return;
            }

            // UPDATE PALUWAGAN_ACTIVE STATUS
            String updateActiveQuery = "UPDATE paluwagan_active SET status = 'released' WHERE client_id = ? AND paluwagan_id = ?";
            try (PreparedStatement updateActiveStmt = connection.prepareStatement(updateActiveQuery)) {
                updateActiveStmt.setInt(1, clientId);
                updateActiveStmt.setInt(2, paluwaganId);
                int rowsUpdated = updateActiveStmt.executeUpdate();
                if (rowsUpdated == 0) {
                    JOptionPane.showMessageDialog(this, "Payout release failed: Client or Plan not found.", "Error", JOptionPane.ERROR_MESSAGE);
                    connection.rollback();
                    connection.setAutoCommit(true);
                    return;
                }
            }

            // INSERT INTO PALUWAGAN_PAYOUT
            String insertPayoutQuery = "INSERT INTO paluwagan_payout (payout_id, paluwagan_id, client_id, payout_amount, payout_date, gcash_number) VALUES (?, ?, ?, ?, ?, ?)";
            try (PreparedStatement insertPayoutStmt = connection.prepareStatement(insertPayoutQuery)) {
                insertPayoutStmt.setInt(1, payoutId);
                insertPayoutStmt.setInt(2, paluwaganId);
                insertPayoutStmt.setInt(3, clientId);
                insertPayoutStmt.setDouble(4, payoutAmount);
                insertPayoutStmt.setTimestamp(5, Timestamp.valueOf(java.time.LocalDateTime.now()));
                insertPayoutStmt.setString(6, gcashNumber);
                insertPayoutStmt.executeUpdate();
            }

            connection.commit();

            String message = 
                """
                <html>
                <div style='font-family: "Segoe UI", sans-serif;'>
                    <h2 style='color: green; margin-top: -50px;'>Success</h2>
                    <p style='font-weight: normal;'>
                        Payout of <b>%s</b> released to GCash: <b>%s</b><br>
                        (Payout ID: <b>%s</b>)
                    </p>
                </div>
                </html>
                """.formatted(payoutAmount, gcashNumber, payoutId);

            JOptionPane.showMessageDialog(this, message, "Success", JOptionPane.INFORMATION_MESSAGE);

            connection.setAutoCommit(true);

            // CLEAR THE PANEL
            if (panelIndex >= 0 && panelIndex < paluwaganDisplayPanels.length) {
                setPanelToPlaceholder(panelIndex);
                paluwaganDisplayPanels[panelIndex].setVisible(true);
            }

            // REFRESH UI TO EXCLUDE RELEASED PAYOUTS
            displayPaluwaganActive();

        } catch (SQLException ex) {
            try {
                connection.rollback();
                connection.setAutoCommit(true);
            } catch (SQLException rollbackEx) {
                Logger.getLogger(A_PaluwaganActive.class.getName()).log(Level.SEVERE, "Rollback failed", rollbackEx);
            }
            JOptionPane.showMessageDialog(this, "Error releasing payout: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainPanel = new javax.swing.JPanel();
        paluwaganScroll = new javax.swing.JScrollPane();
        paluwaganLists1 = new javax.swing.JPanel();
        paluwagan1 = new javax.swing.JPanel();
        clientUsernameDisplay1 = new javax.swing.JLabel();
        releasePayout1 = new javax.swing.JButton();
        clientIdDisplay1 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        paluwaganIdTitle1 = new javax.swing.JLabel();
        paluwaganIdTitle2 = new javax.swing.JLabel();
        paluwaganIdTitle3 = new javax.swing.JLabel();
        paluwaganIdTitle4 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        paluwaganIdTitle5 = new javax.swing.JLabel();
        paluwaganIdTitle6 = new javax.swing.JLabel();
        JoinedDateDisplay1 = new javax.swing.JLabel();
        statusDisplay1 = new javax.swing.JLabel();
        chosenSlotDisplay1 = new javax.swing.JLabel();
        PayoutDateDisplay1 = new javax.swing.JLabel();
        paluwaganIdDisplay1 = new javax.swing.JLabel();
        paluwaganNameDisplay1 = new javax.swing.JLabel();
        clientGCashNumberDisplay1 = new javax.swing.JLabel();
        contributionLeftDisplay1 = new javax.swing.JLabel();
        paluwaganIdTitle37 = new javax.swing.JLabel();
        paluwagan2 = new javax.swing.JPanel();
        clientUsernameDisplay2 = new javax.swing.JLabel();
        releasePayout2 = new javax.swing.JButton();
        clientIdDisplay2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        paluwaganIdTitle7 = new javax.swing.JLabel();
        paluwaganIdTitle8 = new javax.swing.JLabel();
        paluwaganIdTitle9 = new javax.swing.JLabel();
        paluwaganIdTitle10 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        paluwaganIdTitle11 = new javax.swing.JLabel();
        paluwaganIdTitle12 = new javax.swing.JLabel();
        JoinedDateDisplay2 = new javax.swing.JLabel();
        statusDisplay2 = new javax.swing.JLabel();
        chosenSlotDisplay2 = new javax.swing.JLabel();
        PayoutDateDisplay2 = new javax.swing.JLabel();
        paluwaganIdDisplay2 = new javax.swing.JLabel();
        paluwaganNameDisplay2 = new javax.swing.JLabel();
        clientGCashNumberDisplay2 = new javax.swing.JLabel();
        contributionLeftDisplay2 = new javax.swing.JLabel();
        paluwaganIdTitle38 = new javax.swing.JLabel();
        paluwagan3 = new javax.swing.JPanel();
        clientUsernameDisplay3 = new javax.swing.JLabel();
        releasePayout3 = new javax.swing.JButton();
        clientIdDisplay3 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        paluwaganIdTitle13 = new javax.swing.JLabel();
        paluwaganIdTitle14 = new javax.swing.JLabel();
        paluwaganIdTitle15 = new javax.swing.JLabel();
        paluwaganIdTitle16 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jPanel8 = new javax.swing.JPanel();
        paluwaganIdTitle17 = new javax.swing.JLabel();
        paluwaganIdTitle18 = new javax.swing.JLabel();
        JoinedDateDisplay3 = new javax.swing.JLabel();
        statusDisplay3 = new javax.swing.JLabel();
        chosenSlotDisplay3 = new javax.swing.JLabel();
        PayoutDateDisplay3 = new javax.swing.JLabel();
        paluwaganIdDisplay3 = new javax.swing.JLabel();
        paluwaganNameDisplay3 = new javax.swing.JLabel();
        clientGCashNumberDisplay3 = new javax.swing.JLabel();
        contributionLeftDisplay3 = new javax.swing.JLabel();
        paluwaganIdTitle39 = new javax.swing.JLabel();
        paluwagan4 = new javax.swing.JPanel();
        clientUsernameDisplay4 = new javax.swing.JLabel();
        releasePayout4 = new javax.swing.JButton();
        clientIdDisplay4 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        paluwaganIdTitle19 = new javax.swing.JLabel();
        paluwaganIdTitle20 = new javax.swing.JLabel();
        paluwaganIdTitle21 = new javax.swing.JLabel();
        paluwaganIdTitle22 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jPanel9 = new javax.swing.JPanel();
        paluwaganIdTitle23 = new javax.swing.JLabel();
        paluwaganIdTitle24 = new javax.swing.JLabel();
        JoinedDateDisplay4 = new javax.swing.JLabel();
        statusDisplay4 = new javax.swing.JLabel();
        chosenSlotDisplay4 = new javax.swing.JLabel();
        PayoutDateDisplay4 = new javax.swing.JLabel();
        paluwaganIdDisplay4 = new javax.swing.JLabel();
        paluwaganNameDisplay4 = new javax.swing.JLabel();
        clientGCashNumberDisplay4 = new javax.swing.JLabel();
        contributionLeftDisplay4 = new javax.swing.JLabel();
        paluwaganIdTitle40 = new javax.swing.JLabel();
        paluwagan5 = new javax.swing.JPanel();
        clientUsernameDisplay5 = new javax.swing.JLabel();
        releasePayout5 = new javax.swing.JButton();
        clientIdDisplay5 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        paluwaganIdTitle25 = new javax.swing.JLabel();
        paluwaganIdTitle26 = new javax.swing.JLabel();
        paluwaganIdTitle27 = new javax.swing.JLabel();
        paluwaganIdTitle28 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jPanel10 = new javax.swing.JPanel();
        paluwaganIdTitle29 = new javax.swing.JLabel();
        paluwaganIdTitle30 = new javax.swing.JLabel();
        JoinedDateDisplay5 = new javax.swing.JLabel();
        statusDisplay5 = new javax.swing.JLabel();
        chosenSlotDisplay5 = new javax.swing.JLabel();
        PayoutDateDisplay5 = new javax.swing.JLabel();
        paluwaganIdDisplay5 = new javax.swing.JLabel();
        paluwaganNameDisplay5 = new javax.swing.JLabel();
        clientGCashNumberDisplay5 = new javax.swing.JLabel();
        contributionLeftDisplay5 = new javax.swing.JLabel();
        paluwaganIdTitle41 = new javax.swing.JLabel();
        paluwagan6 = new javax.swing.JPanel();
        clientUsernameDisplay6 = new javax.swing.JLabel();
        releasePayout6 = new javax.swing.JButton();
        clientIdDisplay6 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jPanel11 = new javax.swing.JPanel();
        paluwaganIdTitle31 = new javax.swing.JLabel();
        paluwaganIdTitle32 = new javax.swing.JLabel();
        paluwaganIdTitle33 = new javax.swing.JLabel();
        paluwaganIdTitle34 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jPanel12 = new javax.swing.JPanel();
        paluwaganIdTitle35 = new javax.swing.JLabel();
        paluwaganIdTitle36 = new javax.swing.JLabel();
        JoinedDateDisplay6 = new javax.swing.JLabel();
        statusDisplay6 = new javax.swing.JLabel();
        chosenSlotDisplay6 = new javax.swing.JLabel();
        PayoutDateDisplay6 = new javax.swing.JLabel();
        paluwaganIdDisplay6 = new javax.swing.JLabel();
        paluwaganNameDisplay6 = new javax.swing.JLabel();
        clientGCashNumberDisplay6 = new javax.swing.JLabel();
        contributionLeftDisplay6 = new javax.swing.JLabel();
        paluwaganIdTitle42 = new javax.swing.JLabel();
        back1 = new javax.swing.JLabel();
        minimize1 = new javax.swing.JLabel();
        close1 = new javax.swing.JLabel();
        sidePanel1 = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        clientListBtn1 = new javax.swing.JButton();
        paluwaganPlansBtn1 = new javax.swing.JButton();
        releasePayoutBtn1 = new javax.swing.JButton();
        addPlanBtn1 = new javax.swing.JButton();
        signOut1 = new javax.swing.JLabel();
        dashboardBtn = new javax.swing.JButton();
        jLabel58 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(900, 601));
        setUndecorated(true);

        mainPanel.setPreferredSize(new java.awt.Dimension(900, 600));

        paluwaganScroll.setBorder(null);
        paluwaganScroll.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        paluwaganScroll.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);
        paluwaganScroll.setPreferredSize(new java.awt.Dimension(850, 1967));

        paluwagan1.setBackground(new java.awt.Color(255, 255, 255));
        paluwagan1.setMaximumSize(new java.awt.Dimension(711, 415));
        paluwagan1.setMinimumSize(new java.awt.Dimension(711, 415));

        clientUsernameDisplay1.setBackground(new java.awt.Color(204, 204, 204));
        clientUsernameDisplay1.setFont(new java.awt.Font("Segoe UI Black", 1, 24)); // NOI18N
        clientUsernameDisplay1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        clientUsernameDisplay1.setText("null");
        clientUsernameDisplay1.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        releasePayout1.setBackground(new java.awt.Color(102, 102, 255));
        releasePayout1.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        releasePayout1.setText("RELEASE PAYOUT");
        releasePayout1.setBorder(null);
        releasePayout1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        releasePayout1.setFocusPainted(false);
        releasePayout1.setFocusable(false);
        releasePayout1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                releasePayout1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                releasePayout1MouseExited(evt);
            }
        });
        releasePayout1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                releasePayout1ActionPerformed(evt);
            }
        });
        releasePayout1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                releasePayout1KeyPressed(evt);
            }
        });

        clientIdDisplay1.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        clientIdDisplay1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        clientIdDisplay1.setText("null");

        jLabel1.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel1.setText("Paluwagan Details");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 3, Short.MAX_VALUE)
        );

        paluwaganIdTitle1.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle1.setText("Paluwagan ID");

        paluwaganIdTitle2.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle2.setText("Paluwagan Name");

        paluwaganIdTitle3.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle3.setText("Chosen Slot");

        paluwaganIdTitle4.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle4.setText("Payout Date");

        jLabel2.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel2.setText("Slot Details");

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 3, Short.MAX_VALUE)
        );

        paluwaganIdTitle5.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle5.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle5.setText("Joined Date");

        paluwaganIdTitle6.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle6.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle6.setText("Status");

        JoinedDateDisplay1.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        JoinedDateDisplay1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        JoinedDateDisplay1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        statusDisplay1.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        statusDisplay1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        statusDisplay1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        chosenSlotDisplay1.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        chosenSlotDisplay1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chosenSlotDisplay1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        PayoutDateDisplay1.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        PayoutDateDisplay1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        PayoutDateDisplay1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        paluwaganIdDisplay1.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdDisplay1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdDisplay1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        paluwaganNameDisplay1.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganNameDisplay1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganNameDisplay1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        clientGCashNumberDisplay1.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        clientGCashNumberDisplay1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        clientGCashNumberDisplay1.setText("null");

        contributionLeftDisplay1.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        contributionLeftDisplay1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        contributionLeftDisplay1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        paluwaganIdTitle37.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle37.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle37.setText("Contributions Left");

        javax.swing.GroupLayout paluwagan1Layout = new javax.swing.GroupLayout(paluwagan1);
        paluwagan1.setLayout(paluwagan1Layout);
        paluwagan1Layout.setHorizontalGroup(
            paluwagan1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paluwagan1Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(paluwagan1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(paluwagan1Layout.createSequentialGroup()
                        .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(592, 592, 592))
                    .addGroup(paluwagan1Layout.createSequentialGroup()
                        .addGroup(paluwagan1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(clientIdDisplay1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, paluwagan1Layout.createSequentialGroup()
                                .addGroup(paluwagan1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(paluwaganIdTitle1, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(paluwaganIdDisplay1, javax.swing.GroupLayout.PREFERRED_SIZE, 198, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(paluwagan1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(paluwaganIdTitle2, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                                    .addComponent(paluwaganNameDisplay1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                            .addGroup(paluwagan1Layout.createSequentialGroup()
                                .addGroup(paluwagan1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(JoinedDateDisplay1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(paluwaganIdTitle3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(chosenSlotDisplay1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(paluwaganIdTitle5, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(contributionLeftDisplay1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(paluwaganIdTitle37, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 38, Short.MAX_VALUE)
                                .addGroup(paluwagan1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(statusDisplay1, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                                    .addComponent(PayoutDateDisplay1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(paluwaganIdTitle4, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                                    .addComponent(paluwaganIdTitle6, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(releasePayout1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                            .addComponent(clientUsernameDisplay1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(clientGCashNumberDisplay1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        paluwagan1Layout.setVerticalGroup(
            paluwagan1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paluwagan1Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(clientUsernameDisplay1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(clientIdDisplay1, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(clientGCashNumberDisplay1, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(paluwagan1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(paluwaganIdTitle1, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(paluwaganIdTitle2, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(paluwagan1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(paluwaganIdDisplay1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(paluwaganNameDisplay1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(paluwagan1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(paluwaganIdTitle3, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(paluwaganIdTitle4, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(paluwagan1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(PayoutDateDisplay1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(chosenSlotDisplay1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(paluwagan1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(paluwaganIdTitle5, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(paluwaganIdTitle6, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(paluwagan1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(JoinedDateDisplay1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(statusDisplay1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(paluwaganIdTitle37, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(paluwagan1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(contributionLeftDisplay1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(releasePayout1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(35, Short.MAX_VALUE))
        );

        paluwagan2.setBackground(new java.awt.Color(255, 255, 255));
        paluwagan2.setMaximumSize(new java.awt.Dimension(711, 415));
        paluwagan2.setMinimumSize(new java.awt.Dimension(711, 415));

        clientUsernameDisplay2.setBackground(new java.awt.Color(204, 204, 204));
        clientUsernameDisplay2.setFont(new java.awt.Font("Segoe UI Black", 1, 24)); // NOI18N
        clientUsernameDisplay2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        clientUsernameDisplay2.setText("null");
        clientUsernameDisplay2.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        releasePayout2.setBackground(new java.awt.Color(102, 102, 255));
        releasePayout2.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        releasePayout2.setText("RELEASE PAYOUT");
        releasePayout2.setBorder(null);
        releasePayout2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        releasePayout2.setFocusPainted(false);
        releasePayout2.setFocusable(false);
        releasePayout2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                releasePayout2MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                releasePayout2MouseExited(evt);
            }
        });
        releasePayout2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                releasePayout2ActionPerformed(evt);
            }
        });
        releasePayout2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                releasePayout2KeyPressed(evt);
            }
        });

        clientIdDisplay2.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        clientIdDisplay2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        clientIdDisplay2.setText("null");

        jLabel3.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel3.setText("Paluwagan Details");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 3, Short.MAX_VALUE)
        );

        paluwaganIdTitle7.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle7.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle7.setText("Paluwagan ID");

        paluwaganIdTitle8.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle8.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle8.setText("Paluwagan Name");

        paluwaganIdTitle9.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle9.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle9.setText("Chosen Slot");

        paluwaganIdTitle10.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle10.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle10.setText("Payout Date");

        jLabel4.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel4.setText("Slot Details");

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 3, Short.MAX_VALUE)
        );

        paluwaganIdTitle11.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle11.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle11.setText("Joined Date");

        paluwaganIdTitle12.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle12.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle12.setText("Status");

        JoinedDateDisplay2.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        JoinedDateDisplay2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        JoinedDateDisplay2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        statusDisplay2.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        statusDisplay2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        statusDisplay2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        chosenSlotDisplay2.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        chosenSlotDisplay2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chosenSlotDisplay2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        PayoutDateDisplay2.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        PayoutDateDisplay2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        PayoutDateDisplay2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        paluwaganIdDisplay2.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdDisplay2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdDisplay2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        paluwaganNameDisplay2.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganNameDisplay2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganNameDisplay2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        clientGCashNumberDisplay2.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        clientGCashNumberDisplay2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        clientGCashNumberDisplay2.setText("null");

        contributionLeftDisplay2.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        contributionLeftDisplay2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        contributionLeftDisplay2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        paluwaganIdTitle38.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle38.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle38.setText("Contributions Left");

        javax.swing.GroupLayout paluwagan2Layout = new javax.swing.GroupLayout(paluwagan2);
        paluwagan2.setLayout(paluwagan2Layout);
        paluwagan2Layout.setHorizontalGroup(
            paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paluwagan2Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(paluwagan2Layout.createSequentialGroup()
                        .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(592, 592, 592))
                    .addGroup(paluwagan2Layout.createSequentialGroup()
                        .addGroup(paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jPanel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(clientIdDisplay2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, paluwagan2Layout.createSequentialGroup()
                                .addGroup(paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(paluwaganIdTitle7, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(paluwaganIdDisplay2, javax.swing.GroupLayout.PREFERRED_SIZE, 198, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(paluwaganIdTitle8, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                                    .addComponent(paluwaganNameDisplay2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                            .addGroup(paluwagan2Layout.createSequentialGroup()
                                .addGroup(paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(JoinedDateDisplay2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(paluwaganIdTitle9, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(chosenSlotDisplay2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(paluwaganIdTitle11, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(contributionLeftDisplay2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(paluwaganIdTitle38, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 38, Short.MAX_VALUE)
                                .addGroup(paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(statusDisplay2, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                                    .addComponent(PayoutDateDisplay2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(paluwaganIdTitle10, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                                    .addComponent(paluwaganIdTitle12, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(releasePayout2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                            .addComponent(clientUsernameDisplay2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(clientGCashNumberDisplay2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        paluwagan2Layout.setVerticalGroup(
            paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paluwagan2Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(clientUsernameDisplay2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(clientIdDisplay2, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(clientGCashNumberDisplay2, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(paluwaganIdTitle7, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(paluwaganIdTitle8, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(paluwaganIdDisplay2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(paluwaganNameDisplay2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(paluwaganIdTitle9, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(paluwaganIdTitle10, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(PayoutDateDisplay2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(chosenSlotDisplay2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(paluwaganIdTitle11, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(paluwaganIdTitle12, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(JoinedDateDisplay2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(statusDisplay2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(paluwaganIdTitle38, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(contributionLeftDisplay2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(releasePayout2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(35, Short.MAX_VALUE))
        );

        paluwagan3.setBackground(new java.awt.Color(255, 255, 255));
        paluwagan3.setMaximumSize(new java.awt.Dimension(711, 415));
        paluwagan3.setMinimumSize(new java.awt.Dimension(711, 415));

        clientUsernameDisplay3.setBackground(new java.awt.Color(204, 204, 204));
        clientUsernameDisplay3.setFont(new java.awt.Font("Segoe UI Black", 1, 24)); // NOI18N
        clientUsernameDisplay3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        clientUsernameDisplay3.setText("null");
        clientUsernameDisplay3.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        releasePayout3.setBackground(new java.awt.Color(102, 102, 255));
        releasePayout3.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        releasePayout3.setText("RELEASE PAYOUT");
        releasePayout3.setBorder(null);
        releasePayout3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        releasePayout3.setFocusPainted(false);
        releasePayout3.setFocusable(false);
        releasePayout3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                releasePayout3MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                releasePayout3MouseExited(evt);
            }
        });
        releasePayout3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                releasePayout3ActionPerformed(evt);
            }
        });
        releasePayout3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                releasePayout3KeyPressed(evt);
            }
        });

        clientIdDisplay3.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        clientIdDisplay3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        clientIdDisplay3.setText("null");

        jLabel5.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel5.setText("Paluwagan Details");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 3, Short.MAX_VALUE)
        );

        paluwaganIdTitle13.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle13.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle13.setText("Paluwagan ID");

        paluwaganIdTitle14.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle14.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle14.setText("Paluwagan Name");

        paluwaganIdTitle15.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle15.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle15.setText("Chosen Slot");

        paluwaganIdTitle16.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle16.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle16.setText("Payout Date");

        jLabel6.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel6.setText("Slot Details");

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 3, Short.MAX_VALUE)
        );

        paluwaganIdTitle17.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle17.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle17.setText("Joined Date");

        paluwaganIdTitle18.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle18.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle18.setText("Status");

        JoinedDateDisplay3.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        JoinedDateDisplay3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        JoinedDateDisplay3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        statusDisplay3.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        statusDisplay3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        statusDisplay3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        chosenSlotDisplay3.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        chosenSlotDisplay3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chosenSlotDisplay3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        PayoutDateDisplay3.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        PayoutDateDisplay3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        PayoutDateDisplay3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        paluwaganIdDisplay3.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdDisplay3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdDisplay3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        paluwaganNameDisplay3.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganNameDisplay3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganNameDisplay3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        clientGCashNumberDisplay3.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        clientGCashNumberDisplay3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        clientGCashNumberDisplay3.setText("null");

        contributionLeftDisplay3.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        contributionLeftDisplay3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        contributionLeftDisplay3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        paluwaganIdTitle39.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle39.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle39.setText("Contributions Left");

        javax.swing.GroupLayout paluwagan3Layout = new javax.swing.GroupLayout(paluwagan3);
        paluwagan3.setLayout(paluwagan3Layout);
        paluwagan3Layout.setHorizontalGroup(
            paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paluwagan3Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(paluwagan3Layout.createSequentialGroup()
                        .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(592, 592, 592))
                    .addGroup(paluwagan3Layout.createSequentialGroup()
                        .addGroup(paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jPanel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(clientIdDisplay3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, paluwagan3Layout.createSequentialGroup()
                                .addGroup(paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(paluwaganIdTitle13, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(paluwaganIdDisplay3, javax.swing.GroupLayout.PREFERRED_SIZE, 198, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(paluwaganIdTitle14, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                                    .addComponent(paluwaganNameDisplay3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                            .addGroup(paluwagan3Layout.createSequentialGroup()
                                .addGroup(paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(JoinedDateDisplay3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(paluwaganIdTitle15, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(chosenSlotDisplay3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(paluwaganIdTitle17, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(contributionLeftDisplay3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(paluwaganIdTitle39, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 38, Short.MAX_VALUE)
                                .addGroup(paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(statusDisplay3, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                                    .addComponent(PayoutDateDisplay3, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(paluwaganIdTitle16, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                                    .addComponent(paluwaganIdTitle18, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(releasePayout3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                            .addComponent(clientUsernameDisplay3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(clientGCashNumberDisplay3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        paluwagan3Layout.setVerticalGroup(
            paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paluwagan3Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(clientUsernameDisplay3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(clientIdDisplay3, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(clientGCashNumberDisplay3, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(paluwaganIdTitle13, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(paluwaganIdTitle14, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(paluwaganIdDisplay3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(paluwaganNameDisplay3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(paluwaganIdTitle15, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(paluwaganIdTitle16, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(PayoutDateDisplay3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(chosenSlotDisplay3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(paluwaganIdTitle17, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(paluwaganIdTitle18, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(JoinedDateDisplay3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(statusDisplay3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(paluwaganIdTitle39, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(contributionLeftDisplay3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(releasePayout3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(35, Short.MAX_VALUE))
        );

        paluwagan4.setBackground(new java.awt.Color(255, 255, 255));
        paluwagan4.setMaximumSize(new java.awt.Dimension(711, 415));
        paluwagan4.setMinimumSize(new java.awt.Dimension(711, 415));

        clientUsernameDisplay4.setBackground(new java.awt.Color(204, 204, 204));
        clientUsernameDisplay4.setFont(new java.awt.Font("Segoe UI Black", 1, 24)); // NOI18N
        clientUsernameDisplay4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        clientUsernameDisplay4.setText("null");
        clientUsernameDisplay4.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        releasePayout4.setBackground(new java.awt.Color(102, 102, 255));
        releasePayout4.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        releasePayout4.setText("RELEASE PAYOUT");
        releasePayout4.setBorder(null);
        releasePayout4.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        releasePayout4.setFocusPainted(false);
        releasePayout4.setFocusable(false);
        releasePayout4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                releasePayout4MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                releasePayout4MouseExited(evt);
            }
        });
        releasePayout4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                releasePayout4ActionPerformed(evt);
            }
        });
        releasePayout4.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                releasePayout4KeyPressed(evt);
            }
        });

        clientIdDisplay4.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        clientIdDisplay4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        clientIdDisplay4.setText("null");

        jLabel7.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel7.setText("Paluwagan Details");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 3, Short.MAX_VALUE)
        );

        paluwaganIdTitle19.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle19.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle19.setText("Paluwagan ID");

        paluwaganIdTitle20.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle20.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle20.setText("Paluwagan Name");

        paluwaganIdTitle21.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle21.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle21.setText("Chosen Slot");

        paluwaganIdTitle22.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle22.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle22.setText("Payout Date");

        jLabel8.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel8.setText("Slot Details");

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 3, Short.MAX_VALUE)
        );

        paluwaganIdTitle23.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle23.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle23.setText("Joined Date");

        paluwaganIdTitle24.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle24.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle24.setText("Status");

        JoinedDateDisplay4.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        JoinedDateDisplay4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        JoinedDateDisplay4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        statusDisplay4.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        statusDisplay4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        statusDisplay4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        chosenSlotDisplay4.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        chosenSlotDisplay4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chosenSlotDisplay4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        PayoutDateDisplay4.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        PayoutDateDisplay4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        PayoutDateDisplay4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        paluwaganIdDisplay4.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdDisplay4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdDisplay4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        paluwaganNameDisplay4.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganNameDisplay4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganNameDisplay4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        clientGCashNumberDisplay4.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        clientGCashNumberDisplay4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        clientGCashNumberDisplay4.setText("null");

        contributionLeftDisplay4.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        contributionLeftDisplay4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        contributionLeftDisplay4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        paluwaganIdTitle40.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle40.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle40.setText("Contributions Left");

        javax.swing.GroupLayout paluwagan4Layout = new javax.swing.GroupLayout(paluwagan4);
        paluwagan4.setLayout(paluwagan4Layout);
        paluwagan4Layout.setHorizontalGroup(
            paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paluwagan4Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(paluwagan4Layout.createSequentialGroup()
                        .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(592, 592, 592))
                    .addGroup(paluwagan4Layout.createSequentialGroup()
                        .addGroup(paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jPanel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(clientIdDisplay4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, paluwagan4Layout.createSequentialGroup()
                                .addGroup(paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(paluwaganIdTitle19, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(paluwaganIdDisplay4, javax.swing.GroupLayout.PREFERRED_SIZE, 198, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(paluwaganIdTitle20, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                                    .addComponent(paluwaganNameDisplay4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                            .addGroup(paluwagan4Layout.createSequentialGroup()
                                .addGroup(paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(JoinedDateDisplay4, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(paluwaganIdTitle21, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(chosenSlotDisplay4, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(paluwaganIdTitle23, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(contributionLeftDisplay4, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(paluwaganIdTitle40, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 38, Short.MAX_VALUE)
                                .addGroup(paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(statusDisplay4, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                                    .addComponent(PayoutDateDisplay4, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(paluwaganIdTitle22, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                                    .addComponent(paluwaganIdTitle24, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(releasePayout4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                            .addComponent(clientUsernameDisplay4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(clientGCashNumberDisplay4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        paluwagan4Layout.setVerticalGroup(
            paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paluwagan4Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(clientUsernameDisplay4, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(clientIdDisplay4, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(clientGCashNumberDisplay4, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(paluwaganIdTitle19, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(paluwaganIdTitle20, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(paluwaganIdDisplay4, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(paluwaganNameDisplay4, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(paluwaganIdTitle21, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(paluwaganIdTitle22, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(PayoutDateDisplay4, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(chosenSlotDisplay4, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(paluwaganIdTitle23, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(paluwaganIdTitle24, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(JoinedDateDisplay4, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(statusDisplay4, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(paluwaganIdTitle40, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(contributionLeftDisplay4, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(releasePayout4, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(35, Short.MAX_VALUE))
        );

        paluwagan5.setBackground(new java.awt.Color(255, 255, 255));
        paluwagan5.setMaximumSize(new java.awt.Dimension(711, 415));
        paluwagan5.setMinimumSize(new java.awt.Dimension(711, 415));

        clientUsernameDisplay5.setBackground(new java.awt.Color(204, 204, 204));
        clientUsernameDisplay5.setFont(new java.awt.Font("Segoe UI Black", 1, 24)); // NOI18N
        clientUsernameDisplay5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        clientUsernameDisplay5.setText("null");
        clientUsernameDisplay5.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        releasePayout5.setBackground(new java.awt.Color(102, 102, 255));
        releasePayout5.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        releasePayout5.setText("RELEASE PAYOUT");
        releasePayout5.setBorder(null);
        releasePayout5.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        releasePayout5.setFocusPainted(false);
        releasePayout5.setFocusable(false);
        releasePayout5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                releasePayout5MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                releasePayout5MouseExited(evt);
            }
        });
        releasePayout5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                releasePayout5ActionPerformed(evt);
            }
        });
        releasePayout5.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                releasePayout5KeyPressed(evt);
            }
        });

        clientIdDisplay5.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        clientIdDisplay5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        clientIdDisplay5.setText("null");

        jLabel10.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel10.setText("Paluwagan Details");

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 3, Short.MAX_VALUE)
        );

        paluwaganIdTitle25.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle25.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle25.setText("Paluwagan ID");

        paluwaganIdTitle26.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle26.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle26.setText("Paluwagan Name");

        paluwaganIdTitle27.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle27.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle27.setText("Chosen Slot");

        paluwaganIdTitle28.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle28.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle28.setText("Payout Date");

        jLabel11.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel11.setText("Slot Details");

        javax.swing.GroupLayout jPanel10Layout = new javax.swing.GroupLayout(jPanel10);
        jPanel10.setLayout(jPanel10Layout);
        jPanel10Layout.setHorizontalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel10Layout.setVerticalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 3, Short.MAX_VALUE)
        );

        paluwaganIdTitle29.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle29.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle29.setText("Joined Date");

        paluwaganIdTitle30.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle30.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle30.setText("Status");

        JoinedDateDisplay5.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        JoinedDateDisplay5.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        JoinedDateDisplay5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        statusDisplay5.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        statusDisplay5.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        statusDisplay5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        chosenSlotDisplay5.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        chosenSlotDisplay5.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chosenSlotDisplay5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        PayoutDateDisplay5.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        PayoutDateDisplay5.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        PayoutDateDisplay5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        paluwaganIdDisplay5.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdDisplay5.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdDisplay5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        paluwaganNameDisplay5.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganNameDisplay5.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganNameDisplay5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        clientGCashNumberDisplay5.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        clientGCashNumberDisplay5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        clientGCashNumberDisplay5.setText("null");

        contributionLeftDisplay5.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        contributionLeftDisplay5.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        contributionLeftDisplay5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        paluwaganIdTitle41.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle41.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle41.setText("Contributions Left");

        javax.swing.GroupLayout paluwagan5Layout = new javax.swing.GroupLayout(paluwagan5);
        paluwagan5.setLayout(paluwagan5Layout);
        paluwagan5Layout.setHorizontalGroup(
            paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paluwagan5Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(paluwagan5Layout.createSequentialGroup()
                        .addComponent(jLabel11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(592, 592, 592))
                    .addGroup(paluwagan5Layout.createSequentialGroup()
                        .addGroup(paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jPanel10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(clientIdDisplay5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, paluwagan5Layout.createSequentialGroup()
                                .addGroup(paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(paluwaganIdTitle25, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(paluwaganIdDisplay5, javax.swing.GroupLayout.PREFERRED_SIZE, 198, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(paluwaganIdTitle26, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                                    .addComponent(paluwaganNameDisplay5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                            .addGroup(paluwagan5Layout.createSequentialGroup()
                                .addGroup(paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(JoinedDateDisplay5, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(paluwaganIdTitle27, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(chosenSlotDisplay5, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(paluwaganIdTitle29, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(contributionLeftDisplay5, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(paluwaganIdTitle41, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 38, Short.MAX_VALUE)
                                .addGroup(paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(statusDisplay5, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                                    .addComponent(PayoutDateDisplay5, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(paluwaganIdTitle28, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                                    .addComponent(paluwaganIdTitle30, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(releasePayout5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                            .addComponent(clientUsernameDisplay5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(clientGCashNumberDisplay5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        paluwagan5Layout.setVerticalGroup(
            paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paluwagan5Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(clientUsernameDisplay5, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(clientIdDisplay5, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(clientGCashNumberDisplay5, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(paluwaganIdTitle25, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(paluwaganIdTitle26, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(paluwaganIdDisplay5, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(paluwaganNameDisplay5, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jLabel11)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(paluwaganIdTitle27, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(paluwaganIdTitle28, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(PayoutDateDisplay5, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(chosenSlotDisplay5, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(paluwaganIdTitle29, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(paluwaganIdTitle30, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(JoinedDateDisplay5, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(statusDisplay5, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(paluwaganIdTitle41, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(contributionLeftDisplay5, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(releasePayout5, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(35, Short.MAX_VALUE))
        );

        paluwagan6.setBackground(new java.awt.Color(255, 255, 255));
        paluwagan6.setMaximumSize(new java.awt.Dimension(711, 415));
        paluwagan6.setMinimumSize(new java.awt.Dimension(711, 415));

        clientUsernameDisplay6.setBackground(new java.awt.Color(204, 204, 204));
        clientUsernameDisplay6.setFont(new java.awt.Font("Segoe UI Black", 1, 24)); // NOI18N
        clientUsernameDisplay6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        clientUsernameDisplay6.setText("null");
        clientUsernameDisplay6.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        releasePayout6.setBackground(new java.awt.Color(102, 102, 255));
        releasePayout6.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        releasePayout6.setText("RELEASE PAYOUT");
        releasePayout6.setBorder(null);
        releasePayout6.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        releasePayout6.setFocusPainted(false);
        releasePayout6.setFocusable(false);
        releasePayout6.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                releasePayout6MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                releasePayout6MouseExited(evt);
            }
        });
        releasePayout6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                releasePayout6ActionPerformed(evt);
            }
        });
        releasePayout6.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                releasePayout6KeyPressed(evt);
            }
        });

        clientIdDisplay6.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        clientIdDisplay6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        clientIdDisplay6.setText("null");

        jLabel12.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel12.setText("Paluwagan Details");

        javax.swing.GroupLayout jPanel11Layout = new javax.swing.GroupLayout(jPanel11);
        jPanel11.setLayout(jPanel11Layout);
        jPanel11Layout.setHorizontalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel11Layout.setVerticalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 3, Short.MAX_VALUE)
        );

        paluwaganIdTitle31.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle31.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle31.setText("Paluwagan ID");

        paluwaganIdTitle32.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle32.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle32.setText("Paluwagan Name");

        paluwaganIdTitle33.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle33.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle33.setText("Chosen Slot");

        paluwaganIdTitle34.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle34.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle34.setText("Payout Date");

        jLabel13.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel13.setText("Slot Details");

        javax.swing.GroupLayout jPanel12Layout = new javax.swing.GroupLayout(jPanel12);
        jPanel12.setLayout(jPanel12Layout);
        jPanel12Layout.setHorizontalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel12Layout.setVerticalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 3, Short.MAX_VALUE)
        );

        paluwaganIdTitle35.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle35.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle35.setText("Joined Date");

        paluwaganIdTitle36.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle36.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle36.setText("Status");

        JoinedDateDisplay6.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        JoinedDateDisplay6.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        JoinedDateDisplay6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        statusDisplay6.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        statusDisplay6.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        statusDisplay6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        chosenSlotDisplay6.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        chosenSlotDisplay6.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chosenSlotDisplay6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        PayoutDateDisplay6.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        PayoutDateDisplay6.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        PayoutDateDisplay6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        paluwaganIdDisplay6.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdDisplay6.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdDisplay6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        paluwaganNameDisplay6.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganNameDisplay6.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganNameDisplay6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        clientGCashNumberDisplay6.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        clientGCashNumberDisplay6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        clientGCashNumberDisplay6.setText("null");

        contributionLeftDisplay6.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        contributionLeftDisplay6.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        contributionLeftDisplay6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        paluwaganIdTitle42.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle42.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle42.setText("Contributions Left");

        javax.swing.GroupLayout paluwagan6Layout = new javax.swing.GroupLayout(paluwagan6);
        paluwagan6.setLayout(paluwagan6Layout);
        paluwagan6Layout.setHorizontalGroup(
            paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paluwagan6Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(paluwagan6Layout.createSequentialGroup()
                        .addComponent(jLabel13, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(592, 592, 592))
                    .addGroup(paluwagan6Layout.createSequentialGroup()
                        .addGroup(paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jPanel12, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jPanel11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(clientIdDisplay6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, paluwagan6Layout.createSequentialGroup()
                                .addGroup(paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(paluwaganIdTitle31, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(paluwaganIdDisplay6, javax.swing.GroupLayout.PREFERRED_SIZE, 198, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(paluwaganIdTitle32, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                                    .addComponent(paluwaganNameDisplay6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                            .addGroup(paluwagan6Layout.createSequentialGroup()
                                .addGroup(paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(JoinedDateDisplay6, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(paluwaganIdTitle33, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(chosenSlotDisplay6, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(paluwaganIdTitle35, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(contributionLeftDisplay6, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(paluwaganIdTitle42, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 38, Short.MAX_VALUE)
                                .addGroup(paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(statusDisplay6, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                                    .addComponent(PayoutDateDisplay6, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(paluwaganIdTitle34, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                                    .addComponent(paluwaganIdTitle36, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(releasePayout6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                            .addComponent(clientUsernameDisplay6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel12, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(clientGCashNumberDisplay6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        paluwagan6Layout.setVerticalGroup(
            paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paluwagan6Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(clientUsernameDisplay6, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(clientIdDisplay6, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(clientGCashNumberDisplay6, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(paluwaganIdTitle31, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(paluwaganIdTitle32, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(paluwaganIdDisplay6, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(paluwaganNameDisplay6, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jLabel13)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel12, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(paluwaganIdTitle33, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(paluwaganIdTitle34, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(PayoutDateDisplay6, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(chosenSlotDisplay6, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(paluwaganIdTitle35, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(paluwaganIdTitle36, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(JoinedDateDisplay6, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(statusDisplay6, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(paluwaganIdTitle42, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(contributionLeftDisplay6, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(releasePayout6, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(35, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout paluwaganLists1Layout = new javax.swing.GroupLayout(paluwaganLists1);
        paluwaganLists1.setLayout(paluwaganLists1Layout);
        paluwaganLists1Layout.setHorizontalGroup(
            paluwaganLists1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paluwaganLists1Layout.createSequentialGroup()
                .addGap(65, 65, 65)
                .addGroup(paluwaganLists1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(paluwagan1, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(paluwagan2, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(paluwagan3, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(paluwagan4, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(paluwagan5, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(paluwagan6, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(454, Short.MAX_VALUE))
        );
        paluwaganLists1Layout.setVerticalGroup(
            paluwaganLists1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paluwaganLists1Layout.createSequentialGroup()
                .addComponent(paluwagan1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(paluwagan2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(paluwagan3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(paluwagan4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(paluwagan5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(paluwagan6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 20222, Short.MAX_VALUE))
        );

        paluwaganScroll.setViewportView(paluwaganLists1);

        back1.setBackground(new java.awt.Color(0, 0, 0));
        back1.setFont(new java.awt.Font("Sans Serif Collection", 1, 24)); // NOI18N
        back1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        back1.setText("<");
        back1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        back1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                back1MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                back1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                back1MouseExited(evt);
            }
        });

        minimize1.setFont(new java.awt.Font("Sans Serif Collection", 1, 36)); // NOI18N
        minimize1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        minimize1.setText("-");
        minimize1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        minimize1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                minimize1MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                minimize1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                minimize1MouseExited(evt);
            }
        });

        close1.setFont(new java.awt.Font("Sans Serif Collection", 1, 18)); // NOI18N
        close1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        close1.setText("X");
        close1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        close1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                close1MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                close1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                close1MouseExited(evt);
            }
        });

        sidePanel1.setBackground(new java.awt.Color(51, 51, 51));
        sidePanel1.setMaximumSize(new java.awt.Dimension(250, 601));
        sidePanel1.setMinimumSize(new java.awt.Dimension(250, 601));

        jLabel9.setFont(new java.awt.Font("Segoe UI Black", 0, 36)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel9.setText("ADMIN");

        jLabel15.setFont(new java.awt.Font("Segoe UI Black", 0, 36)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(255, 255, 255));
        jLabel15.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel15.setText("Panel");

        clientListBtn1.setBackground(new java.awt.Color(102, 102, 255));
        clientListBtn1.setFont(new java.awt.Font("Segoe UI Light", 1, 14)); // NOI18N
        clientListBtn1.setForeground(new java.awt.Color(255, 255, 255));
        clientListBtn1.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\clientListIcon.png")); // NOI18N
        clientListBtn1.setText("Client Lists");
        clientListBtn1.setBorder(null);
        clientListBtn1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        clientListBtn1.setFocusPainted(false);
        clientListBtn1.setFocusable(false);
        clientListBtn1.setIconTextGap(10);
        clientListBtn1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                clientListBtn1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                clientListBtn1MouseExited(evt);
            }
        });
        clientListBtn1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clientListBtn1ActionPerformed(evt);
            }
        });

        paluwaganPlansBtn1.setBackground(new java.awt.Color(51, 51, 51));
        paluwaganPlansBtn1.setFont(new java.awt.Font("Segoe UI Light", 1, 14)); // NOI18N
        paluwaganPlansBtn1.setForeground(new java.awt.Color(255, 255, 255));
        paluwaganPlansBtn1.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\paluwaganPlanIcon.png")); // NOI18N
        paluwaganPlansBtn1.setText("Paluwagan Plans");
        paluwaganPlansBtn1.setBorder(null);
        paluwaganPlansBtn1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        paluwaganPlansBtn1.setFocusPainted(false);
        paluwaganPlansBtn1.setFocusable(false);
        paluwaganPlansBtn1.setIconTextGap(10);
        paluwaganPlansBtn1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                paluwaganPlansBtn1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                paluwaganPlansBtn1MouseExited(evt);
            }
        });
        paluwaganPlansBtn1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                paluwaganPlansBtn1ActionPerformed(evt);
            }
        });

        releasePayoutBtn1.setBackground(new java.awt.Color(51, 51, 51));
        releasePayoutBtn1.setFont(new java.awt.Font("Segoe UI Light", 1, 14)); // NOI18N
        releasePayoutBtn1.setForeground(new java.awt.Color(255, 255, 255));
        releasePayoutBtn1.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\releasePayoutIcon.png")); // NOI18N
        releasePayoutBtn1.setText("Release Payout");
        releasePayoutBtn1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(118, 204, 118), 3));
        releasePayoutBtn1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        releasePayoutBtn1.setFocusPainted(false);
        releasePayoutBtn1.setFocusable(false);
        releasePayoutBtn1.setIconTextGap(10);
        releasePayoutBtn1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                releasePayoutBtn1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                releasePayoutBtn1MouseExited(evt);
            }
        });
        releasePayoutBtn1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                releasePayoutBtn1ActionPerformed(evt);
            }
        });

        addPlanBtn1.setBackground(new java.awt.Color(118, 204, 118));
        addPlanBtn1.setFont(new java.awt.Font("Segoe UI Light", 1, 14)); // NOI18N
        addPlanBtn1.setForeground(new java.awt.Color(255, 255, 255));
        addPlanBtn1.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\addPlanIcon.png")); // NOI18N
        addPlanBtn1.setText("Add Plan");
        addPlanBtn1.setBorder(null);
        addPlanBtn1.setBorderPainted(false);
        addPlanBtn1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        addPlanBtn1.setFocusPainted(false);
        addPlanBtn1.setFocusable(false);
        addPlanBtn1.setIconTextGap(10);
        addPlanBtn1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                addPlanBtn1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                addPlanBtn1MouseExited(evt);
            }
        });
        addPlanBtn1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addPlanBtn1ActionPerformed(evt);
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

        javax.swing.GroupLayout sidePanel1Layout = new javax.swing.GroupLayout(sidePanel1);
        sidePanel1.setLayout(sidePanel1Layout);
        sidePanel1Layout.setHorizontalGroup(
            sidePanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(sidePanel1Layout.createSequentialGroup()
                .addGroup(sidePanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(sidePanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(sidePanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel15, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(sidePanel1Layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addGroup(sidePanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(clientListBtn1, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(paluwaganPlansBtn1, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(releasePayoutBtn1, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(addPlanBtn1, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(signOut1, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(dashboardBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 20, Short.MAX_VALUE)))
                .addContainerGap())
        );
        sidePanel1Layout.setVerticalGroup(
            sidePanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(sidePanel1Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(jLabel15, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(dashboardBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(clientListBtn1, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(paluwaganPlansBtn1, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(releasePayoutBtn1, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 207, Short.MAX_VALUE)
                .addComponent(addPlanBtn1, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(signOut1, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(9, 9, 9))
        );

        jLabel58.setFont(new java.awt.Font("Segoe UI Black", 0, 36)); // NOI18N
        jLabel58.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel58.setText("Release Payout");

        javax.swing.GroupLayout mainPanelLayout = new javax.swing.GroupLayout(mainPanel);
        mainPanel.setLayout(mainPanelLayout);
        mainPanelLayout.setHorizontalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addComponent(sidePanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addComponent(jLabel58)
                        .addGap(285, 285, 285)
                        .addComponent(back1, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(minimize1, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(close1, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(paluwaganScroll, javax.swing.GroupLayout.PREFERRED_SIZE, 629, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(15, Short.MAX_VALUE))
        );
        mainPanelLayout.setVerticalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(sidePanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(close1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(minimize1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                                .addComponent(back1, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel58, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addComponent(paluwaganScroll, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(mainPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(mainPanel, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 607, Short.MAX_VALUE)
        );

        setSize(new java.awt.Dimension(900, 601));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void back1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_back1MouseClicked
        new A_Dashboard().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_back1MouseClicked

    private void close1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_close1MouseClicked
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
    }//GEN-LAST:event_close1MouseClicked

    private void minimize1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_minimize1MouseClicked
        this.setState(JFrame.ICONIFIED);
    }//GEN-LAST:event_minimize1MouseClicked

    private void releasePayout1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_releasePayout1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_releasePayout1ActionPerformed

    private void releasePayout1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_releasePayout1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_releasePayout1KeyPressed

    private void clientListBtn1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_clientListBtn1MouseEntered
        clientListBtn1.setBackground(new Color(72, 72, 225));
    }//GEN-LAST:event_clientListBtn1MouseEntered

    private void clientListBtn1MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_clientListBtn1MouseExited
        clientListBtn1.setBackground(new Color(102,102,255));
    }//GEN-LAST:event_clientListBtn1MouseExited

    private void clientListBtn1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clientListBtn1ActionPerformed
        new A_ClientLists().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_clientListBtn1ActionPerformed

    private void paluwaganPlansBtn1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_paluwaganPlansBtn1MouseEntered
        paluwaganPlansBtn1.setBackground(new Color(102, 102, 102));
    }//GEN-LAST:event_paluwaganPlansBtn1MouseEntered

    private void paluwaganPlansBtn1MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_paluwaganPlansBtn1MouseExited
        paluwaganPlansBtn1.setBackground(new Color(51,51,51));
    }//GEN-LAST:event_paluwaganPlansBtn1MouseExited

    private void paluwaganPlansBtn1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_paluwaganPlansBtn1ActionPerformed
        new A_PaluwaganPlans().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_paluwaganPlansBtn1ActionPerformed

    private void releasePayoutBtn1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_releasePayoutBtn1MouseEntered
        releasePayoutBtn1.setBackground(new Color(102, 102, 102));
    }//GEN-LAST:event_releasePayoutBtn1MouseEntered

    private void releasePayoutBtn1MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_releasePayoutBtn1MouseExited
        releasePayoutBtn1.setBackground(new Color(51,51,51));
    }//GEN-LAST:event_releasePayoutBtn1MouseExited

    private void releasePayoutBtn1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_releasePayoutBtn1ActionPerformed
        new A_PaluwaganActive().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_releasePayoutBtn1ActionPerformed

    private void addPlanBtn1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_addPlanBtn1MouseEntered
        addPlanBtn1.setBackground(new Color(88, 174, 88));
    }//GEN-LAST:event_addPlanBtn1MouseEntered

    private void addPlanBtn1MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_addPlanBtn1MouseExited
        addPlanBtn1.setBackground(new Color(118,204,118));
    }//GEN-LAST:event_addPlanBtn1MouseExited

    private void addPlanBtn1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addPlanBtn1ActionPerformed
        A_Dashboard backAdminLanding = new A_Dashboard();
        backAdminLanding.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_addPlanBtn1ActionPerformed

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

    private void releasePayout1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_releasePayout1MouseEntered
       releasePayout1.setBackground(new Color(72, 72, 225));
    }//GEN-LAST:event_releasePayout1MouseEntered

    private void releasePayout1MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_releasePayout1MouseExited
       releasePayout1.setBackground(new Color(102,102,255));
    }//GEN-LAST:event_releasePayout1MouseExited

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

    private void releasePayout2MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_releasePayout2MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_releasePayout2MouseEntered

    private void releasePayout2MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_releasePayout2MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_releasePayout2MouseExited

    private void releasePayout2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_releasePayout2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_releasePayout2ActionPerformed

    private void releasePayout2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_releasePayout2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_releasePayout2KeyPressed

    private void releasePayout3MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_releasePayout3MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_releasePayout3MouseEntered

    private void releasePayout3MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_releasePayout3MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_releasePayout3MouseExited

    private void releasePayout3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_releasePayout3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_releasePayout3ActionPerformed

    private void releasePayout3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_releasePayout3KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_releasePayout3KeyPressed

    private void releasePayout4MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_releasePayout4MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_releasePayout4MouseEntered

    private void releasePayout4MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_releasePayout4MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_releasePayout4MouseExited

    private void releasePayout4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_releasePayout4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_releasePayout4ActionPerformed

    private void releasePayout4KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_releasePayout4KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_releasePayout4KeyPressed

    private void releasePayout5MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_releasePayout5MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_releasePayout5MouseEntered

    private void releasePayout5MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_releasePayout5MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_releasePayout5MouseExited

    private void releasePayout5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_releasePayout5ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_releasePayout5ActionPerformed

    private void releasePayout5KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_releasePayout5KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_releasePayout5KeyPressed

    private void releasePayout6MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_releasePayout6MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_releasePayout6MouseEntered

    private void releasePayout6MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_releasePayout6MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_releasePayout6MouseExited

    private void releasePayout6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_releasePayout6ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_releasePayout6ActionPerformed

    private void releasePayout6KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_releasePayout6KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_releasePayout6KeyPressed

    private void close1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_close1MouseEntered
        close1.setForeground(new Color(255,102,102));
    }//GEN-LAST:event_close1MouseEntered

    private void close1MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_close1MouseExited
        close1.setForeground(new Color(0,0,0));
    }//GEN-LAST:event_close1MouseExited

    private void minimize1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_minimize1MouseEntered
        minimize1.setForeground(new Color(200, 200, 200));
    }//GEN-LAST:event_minimize1MouseEntered

    private void minimize1MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_minimize1MouseExited
        minimize1.setForeground(new Color(0, 0, 0));
    }//GEN-LAST:event_minimize1MouseExited

    private void back1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_back1MouseEntered
        back1.setForeground(new Color(200, 200, 200));
    }//GEN-LAST:event_back1MouseEntered

    private void back1MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_back1MouseExited
        back1.setForeground(new Color(0, 0, 0));
    }//GEN-LAST:event_back1MouseExited

    /**
     * @param args the command line arguments
     */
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
            java.util.logging.Logger.getLogger(A_PaluwaganActive.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(A_PaluwaganActive.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(A_PaluwaganActive.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(A_PaluwaganActive.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new A_PaluwaganActive().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel JoinedDateDisplay1;
    private javax.swing.JLabel JoinedDateDisplay2;
    private javax.swing.JLabel JoinedDateDisplay3;
    private javax.swing.JLabel JoinedDateDisplay4;
    private javax.swing.JLabel JoinedDateDisplay5;
    private javax.swing.JLabel JoinedDateDisplay6;
    private javax.swing.JLabel PayoutDateDisplay1;
    private javax.swing.JLabel PayoutDateDisplay2;
    private javax.swing.JLabel PayoutDateDisplay3;
    private javax.swing.JLabel PayoutDateDisplay4;
    private javax.swing.JLabel PayoutDateDisplay5;
    private javax.swing.JLabel PayoutDateDisplay6;
    private javax.swing.JButton addPlanBtn1;
    private javax.swing.JLabel back1;
    private javax.swing.JLabel chosenSlotDisplay1;
    private javax.swing.JLabel chosenSlotDisplay2;
    private javax.swing.JLabel chosenSlotDisplay3;
    private javax.swing.JLabel chosenSlotDisplay4;
    private javax.swing.JLabel chosenSlotDisplay5;
    private javax.swing.JLabel chosenSlotDisplay6;
    private javax.swing.JLabel clientGCashNumberDisplay1;
    private javax.swing.JLabel clientGCashNumberDisplay2;
    private javax.swing.JLabel clientGCashNumberDisplay3;
    private javax.swing.JLabel clientGCashNumberDisplay4;
    private javax.swing.JLabel clientGCashNumberDisplay5;
    private javax.swing.JLabel clientGCashNumberDisplay6;
    private javax.swing.JLabel clientIdDisplay1;
    private javax.swing.JLabel clientIdDisplay2;
    private javax.swing.JLabel clientIdDisplay3;
    private javax.swing.JLabel clientIdDisplay4;
    private javax.swing.JLabel clientIdDisplay5;
    private javax.swing.JLabel clientIdDisplay6;
    private javax.swing.JButton clientListBtn1;
    private javax.swing.JLabel clientUsernameDisplay1;
    private javax.swing.JLabel clientUsernameDisplay2;
    private javax.swing.JLabel clientUsernameDisplay3;
    private javax.swing.JLabel clientUsernameDisplay4;
    private javax.swing.JLabel clientUsernameDisplay5;
    private javax.swing.JLabel clientUsernameDisplay6;
    private javax.swing.JLabel close1;
    private javax.swing.JLabel contributionLeftDisplay1;
    private javax.swing.JLabel contributionLeftDisplay2;
    private javax.swing.JLabel contributionLeftDisplay3;
    private javax.swing.JLabel contributionLeftDisplay4;
    private javax.swing.JLabel contributionLeftDisplay5;
    private javax.swing.JLabel contributionLeftDisplay6;
    private javax.swing.JButton dashboardBtn;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel58;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JLabel minimize1;
    private javax.swing.JPanel paluwagan1;
    private javax.swing.JPanel paluwagan2;
    private javax.swing.JPanel paluwagan3;
    private javax.swing.JPanel paluwagan4;
    private javax.swing.JPanel paluwagan5;
    private javax.swing.JPanel paluwagan6;
    private javax.swing.JLabel paluwaganIdDisplay1;
    private javax.swing.JLabel paluwaganIdDisplay2;
    private javax.swing.JLabel paluwaganIdDisplay3;
    private javax.swing.JLabel paluwaganIdDisplay4;
    private javax.swing.JLabel paluwaganIdDisplay5;
    private javax.swing.JLabel paluwaganIdDisplay6;
    private javax.swing.JLabel paluwaganIdTitle1;
    private javax.swing.JLabel paluwaganIdTitle10;
    private javax.swing.JLabel paluwaganIdTitle11;
    private javax.swing.JLabel paluwaganIdTitle12;
    private javax.swing.JLabel paluwaganIdTitle13;
    private javax.swing.JLabel paluwaganIdTitle14;
    private javax.swing.JLabel paluwaganIdTitle15;
    private javax.swing.JLabel paluwaganIdTitle16;
    private javax.swing.JLabel paluwaganIdTitle17;
    private javax.swing.JLabel paluwaganIdTitle18;
    private javax.swing.JLabel paluwaganIdTitle19;
    private javax.swing.JLabel paluwaganIdTitle2;
    private javax.swing.JLabel paluwaganIdTitle20;
    private javax.swing.JLabel paluwaganIdTitle21;
    private javax.swing.JLabel paluwaganIdTitle22;
    private javax.swing.JLabel paluwaganIdTitle23;
    private javax.swing.JLabel paluwaganIdTitle24;
    private javax.swing.JLabel paluwaganIdTitle25;
    private javax.swing.JLabel paluwaganIdTitle26;
    private javax.swing.JLabel paluwaganIdTitle27;
    private javax.swing.JLabel paluwaganIdTitle28;
    private javax.swing.JLabel paluwaganIdTitle29;
    private javax.swing.JLabel paluwaganIdTitle3;
    private javax.swing.JLabel paluwaganIdTitle30;
    private javax.swing.JLabel paluwaganIdTitle31;
    private javax.swing.JLabel paluwaganIdTitle32;
    private javax.swing.JLabel paluwaganIdTitle33;
    private javax.swing.JLabel paluwaganIdTitle34;
    private javax.swing.JLabel paluwaganIdTitle35;
    private javax.swing.JLabel paluwaganIdTitle36;
    private javax.swing.JLabel paluwaganIdTitle37;
    private javax.swing.JLabel paluwaganIdTitle38;
    private javax.swing.JLabel paluwaganIdTitle39;
    private javax.swing.JLabel paluwaganIdTitle4;
    private javax.swing.JLabel paluwaganIdTitle40;
    private javax.swing.JLabel paluwaganIdTitle41;
    private javax.swing.JLabel paluwaganIdTitle42;
    private javax.swing.JLabel paluwaganIdTitle5;
    private javax.swing.JLabel paluwaganIdTitle6;
    private javax.swing.JLabel paluwaganIdTitle7;
    private javax.swing.JLabel paluwaganIdTitle8;
    private javax.swing.JLabel paluwaganIdTitle9;
    private javax.swing.JPanel paluwaganLists1;
    private javax.swing.JLabel paluwaganNameDisplay1;
    private javax.swing.JLabel paluwaganNameDisplay2;
    private javax.swing.JLabel paluwaganNameDisplay3;
    private javax.swing.JLabel paluwaganNameDisplay4;
    private javax.swing.JLabel paluwaganNameDisplay5;
    private javax.swing.JLabel paluwaganNameDisplay6;
    private javax.swing.JButton paluwaganPlansBtn1;
    private javax.swing.JScrollPane paluwaganScroll;
    private javax.swing.JButton releasePayout1;
    private javax.swing.JButton releasePayout2;
    private javax.swing.JButton releasePayout3;
    private javax.swing.JButton releasePayout4;
    private javax.swing.JButton releasePayout5;
    private javax.swing.JButton releasePayout6;
    private javax.swing.JButton releasePayoutBtn1;
    private javax.swing.JPanel sidePanel1;
    private javax.swing.JLabel signOut1;
    private javax.swing.JLabel statusDisplay1;
    private javax.swing.JLabel statusDisplay2;
    private javax.swing.JLabel statusDisplay3;
    private javax.swing.JLabel statusDisplay4;
    private javax.swing.JLabel statusDisplay5;
    private javax.swing.JLabel statusDisplay6;
    // End of variables declaration//GEN-END:variables
}
