package com.febyj.onlinepaluwagansystem.Client;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.Random;
import javax.swing.*;

public class C_MyPaluwagan extends javax.swing.JFrame {

    private JPanel[] paluwaganDisplayPanels;
    private Connection connection;
    private int loggedInClientId;

    private JButton[] allPayNowBtn;
    private JButton[] allContributionLeftBtn;

    public C_MyPaluwagan(int clientId) {
        this.loggedInClientId = clientId;
        initComponents();
        initializeButtonArrays();
        Connect();
        initializePaluwaganDisplay();
        initializeAllPayments(clientId);
        displayPaluwaganActive();
        CustomizeFields();
        allBtnHoverEffect();
    }

    public C_MyPaluwagan() {
        initComponents();
        initializeButtonArrays();
        Connect();
        initializePaluwaganDisplay();
        displayPaluwaganActive();
        CustomizeFields();
        allBtnHoverEffect();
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
        customizeComponent(chosenSlotDisplay1);
        customizeComponent(PayoutDateDisplay1);
        customizeComponent(JoinedDateDisplay1);
        customizeComponent(chosenSlotDisplay2);
        customizeComponent(PayoutDateDisplay2);
        customizeComponent(JoinedDateDisplay2);
        customizeComponent(chosenSlotDisplay3);
        customizeComponent(PayoutDateDisplay3);
        customizeComponent(JoinedDateDisplay3);
        customizeComponent(chosenSlotDisplay4);
        customizeComponent(PayoutDateDisplay4);
        customizeComponent(JoinedDateDisplay4);
        customizeComponent(chosenSlotDisplay5);
        customizeComponent(PayoutDateDisplay5);
        customizeComponent(JoinedDateDisplay5);
        customizeComponent(chosenSlotDisplay6);
        customizeComponent(PayoutDateDisplay6);
        customizeComponent(JoinedDateDisplay6);
    }

    private void initializeButtonArrays() {
        allPayNowBtn = new JButton[]{
                payNowBtn1, payNowBtn2, payNowBtn3, payNowBtn4, payNowBtn5, payNowBtn6
        };
        allContributionLeftBtn = new JButton[]{
                contributionLeftBtn1, contributionLeftBtn2, contributionLeftBtn3, contributionLeftBtn4, contributionLeftBtn5, contributionLeftBtn6
        };
    }

    private void allBtnHoverEffect() {
        allPayNowBtnHoverEffect();
        contributionLeftBtnHoverEffect();
    }

    private void allPayNowBtnHoverEffect() {
        allPayNowBtnListener(allPayNowBtn);
    }

    private void contributionLeftBtnHoverEffect() {
        contributionLeftBtnListener(allContributionLeftBtn);
    }

    private void allPayNowBtnListener(JButton[] buttons) {
        if (buttons != null) {
            for (JButton button : buttons) {
                if (button != null) {
                    button.addMouseListener(new MouseAdapter() {
                        @Override
                        public void mouseEntered(MouseEvent e) {
                            if (button.isEnabled()) {
                                button.setBackground(new Color(88, 174, 88));
                            }
                        }

                        @Override
                        public void mouseExited(MouseEvent e) {
                            if (button.isEnabled()) {
                                button.setBackground(new Color(118, 204, 118));
                            }
                        }
                    });

                    // 1-SECOND COOLDOWN FOR BUTTON
                    button.addActionListener(e -> {
                        button.setEnabled(false);
                        Timer timer = new Timer(1000, evt -> button.setEnabled(true));
                        timer.setRepeats(false);
                        timer.start();
                    });
                }
            }
        }
    }

    private void contributionLeftBtnListener(JButton[] buttons) {
        if (buttons != null) {
            for (JButton button : buttons) {
                if (button != null) {
                    button.addMouseListener(new MouseAdapter() {
                        @Override
                        public void mouseEntered(MouseEvent e) {
                            if (button.isEnabled()) {
                                button.setBackground(new Color(72, 72, 225));
                            }
                        }

                        @Override
                        public void mouseExited(MouseEvent e) {
                            if (button.isEnabled()) {
                                button.setBackground(new Color(102, 102, 255));
                            }
                        }
                    });

                    // 1-SECOND COOLDOWN FOR BUTTON
                    button.addActionListener(e -> {
                        button.setEnabled(false);
                        Timer timer = new Timer(1000, evt -> button.setEnabled(true));
                        timer.setRepeats(false);
                        timer.start();
                    });
                }
            }
        }
    }

    private void initializePaluwaganDisplay() {
        paluwaganDisplayPanels = new JPanel[]{
            paluwagan1, paluwagan2, paluwagan3, paluwagan4, paluwagan5, paluwagan6
        };
        JLabel[][] allLabels = {
            {paluwaganIdDisplay1, paluwaganNameDisplay1, chosenSlotDisplay1, PayoutDateDisplay1, JoinedDateDisplay1},
            {paluwaganIdDisplay2, paluwaganNameDisplay2, chosenSlotDisplay2, PayoutDateDisplay2, JoinedDateDisplay2},
            {paluwaganIdDisplay3, paluwaganNameDisplay3, chosenSlotDisplay3, PayoutDateDisplay3, JoinedDateDisplay3},
            {paluwaganIdDisplay4, paluwaganNameDisplay4, chosenSlotDisplay4, PayoutDateDisplay4, JoinedDateDisplay4},
            {paluwaganIdDisplay5, paluwaganNameDisplay5, chosenSlotDisplay5, PayoutDateDisplay5, JoinedDateDisplay5},
            {paluwaganIdDisplay6, paluwaganNameDisplay6, chosenSlotDisplay6, PayoutDateDisplay6, JoinedDateDisplay6}
        };

        // MAKE ALL PANELS VISIBLE
        for (int i = 0; i < paluwaganDisplayPanels.length; i++) {
            setPanelToPlaceholder(i, allLabels[i]);
            if (paluwaganDisplayPanels[i] != null) {
                paluwaganDisplayPanels[i].setVisible(true);
            }
        }
    }

    // SET PANEL LABELS TO PLACEHOLDER VALUES
    private void setPanelToPlaceholder(int index, JLabel[] labels) {
        if (index >= paluwaganDisplayPanels.length || paluwaganDisplayPanels[index] == null) {
            return;
        }

        // SET LABELS TO "N/A"
        for (JLabel label : labels) {
            if (label != null) {
                label.setText("N/A");
            }
        }
    }

    private void initializeAllPayments(int clientId) {
        try (PreparedStatement pstmt = connection.prepareStatement(
                "SELECT pa.paluwagan_id, pa.contributions_left, pp.number_of_slots " +
                "FROM paluwagan_active pa " +
                "JOIN paluwagan_plan pp ON pa.paluwagan_id = pp.plan_id " +
                "WHERE pa.client_id = ?")) {

            pstmt.setInt(1, clientId);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                int paluwaganId = rs.getInt("paluwagan_id");
                int contributionsLeft = rs.getInt("contributions_left");
                int numberOfSlots = rs.getInt("number_of_slots");

                // CHECK IF ANY PAYMENTS EXIST FOR THIS PALUWAGAN AND CLIENT
                String checkPaymentsQuery = "SELECT COUNT(*) FROM paluwagan_payments WHERE paluwagan_id = ? AND client_id = ?";
                try (PreparedStatement checkStmt = connection.prepareStatement(checkPaymentsQuery)) {
                    checkStmt.setInt(1, paluwaganId);
                    checkStmt.setInt(2, clientId);
                    ResultSet checkRs = checkStmt.executeQuery();
                    boolean hasPayments = checkRs.next() && checkRs.getInt(1) > 0;

                    // ONLY RESET CONTRIBUTIONS_LEFT IF NO PAYMENTS HAVE BEEN MADE
                    if (contributionsLeft == 0 && numberOfSlots > 0 && !hasPayments) {
                        String updateQuery = "UPDATE paluwagan_active SET contributions_left = ? " +
                                "WHERE paluwagan_id = ? AND client_id = ?";
                        try (PreparedStatement updateStmt = connection.prepareStatement(updateQuery)) {
                            updateStmt.setInt(1, numberOfSlots);
                            updateStmt.setInt(2, paluwaganId);
                            updateStmt.setInt(3, clientId);
                            updateStmt.executeUpdate();
                        }
                    }
                }
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error initializing payments: " + ex.getMessage(),
                    "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // DISPLAY ACTIVE PALUWAGAN RECORDS FOR CLIENT, THOSE NON-RELEASED PAYOUTS
    private void displayPaluwaganActive() {
        if (connection == null) {
            JOptionPane.showMessageDialog(this, "No database connection.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // FETCH ONLY NON-RELEASED RECORDS FOR LOGGED-IN CLIENT
        String selectQuery = "SELECT paluwagan_id, paluwagan_name, chosen_slot, payout_date, join_date, status, contributions_left FROM paluwagan_active WHERE client_id = ? AND status != 'released'";

        try (PreparedStatement pstmt = connection.prepareStatement(selectQuery)) {
            pstmt.setInt(1, loggedInClientId);
            ResultSet rs = pstmt.executeQuery();

            JLabel[][] allLabels = {
                    {paluwaganIdDisplay1, paluwaganNameDisplay1, chosenSlotDisplay1, PayoutDateDisplay1, JoinedDateDisplay1},
                    {paluwaganIdDisplay2, paluwaganNameDisplay2, chosenSlotDisplay2, PayoutDateDisplay2, JoinedDateDisplay2},
                    {paluwaganIdDisplay3, paluwaganNameDisplay3, chosenSlotDisplay3, PayoutDateDisplay3, JoinedDateDisplay3},
                    {paluwaganIdDisplay4, paluwaganNameDisplay4, chosenSlotDisplay4, PayoutDateDisplay4, JoinedDateDisplay4},
                    {paluwaganIdDisplay5, paluwaganNameDisplay5, chosenSlotDisplay5, PayoutDateDisplay5, JoinedDateDisplay5},
                    {paluwaganIdDisplay6, paluwaganNameDisplay6, chosenSlotDisplay6, PayoutDateDisplay6, JoinedDateDisplay6}
            };

            // SET ALL PANELS TO PLACEHOLDER BEFORE POPULATING
            for (int i = 0; i < paluwaganDisplayPanels.length; i++) {
                setPanelToPlaceholder(i, allLabels[i]);
                paluwaganDisplayPanels[i].setVisible(true);
            }

            // POPULATE PANELS WITH NON-RELEASED DATA
            int panelIndex = 0;
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            while (rs.next() && panelIndex < paluwaganDisplayPanels.length) {
                JPanel currentPanel = paluwaganDisplayPanels[panelIndex];
                JLabel[] currentLabels = allLabels[panelIndex];
                JButton currentPayNowButton = allPayNowBtn[panelIndex];
                JButton currentContributionLeftButton = allContributionLeftBtn[panelIndex];

                if (currentPanel == null || currentLabels == null ||
                        currentPayNowButton == null || currentContributionLeftButton == null) {
                    panelIndex++;
                    continue;
                }

                final int paluwaganId = rs.getInt("paluwagan_id");
                final int contributionsLeft = rs.getInt("contributions_left");
                final int currentPanelIndex = panelIndex;

                currentLabels[0].setText(String.valueOf(paluwaganId));
                currentLabels[1].setText(rs.getString("paluwagan_name"));
                currentLabels[2].setText(rs.getString("chosen_slot"));
                Timestamp payoutDate = rs.getTimestamp("payout_date");
                currentLabels[3].setText(payoutDate != null ? dateFormat.format(payoutDate) : "N/A");
                Timestamp joinDate = rs.getTimestamp("join_date");
                currentLabels[4].setText(joinDate != null ? dateFormat.format(joinDate) : "N/A");

                currentPanel.setVisible(true);

                // ENABLE BUTTONS AND ADD LISTENERS
                currentPayNowButton.setEnabled(true);
                currentPayNowButton.addActionListener(e -> handlePayNow(paluwaganId, currentPanelIndex, null));
                currentContributionLeftButton.setEnabled(true);
                currentContributionLeftButton.setText("View");
                currentContributionLeftButton.addActionListener(e -> handleContributionLeft(currentPanelIndex));

                panelIndex++;
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error fetching plans: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleContributionLeft(int panelIndex) {
        JLabel paluwaganIdLabel;
        switch (panelIndex) {
            case 0: paluwaganIdLabel = paluwaganIdDisplay1; break;
            case 1: paluwaganIdLabel = paluwaganIdDisplay2; break;
            case 2: paluwaganIdLabel = paluwaganIdDisplay3; break;
            case 3: paluwaganIdLabel = paluwaganIdDisplay4; break;
            case 4: paluwaganIdLabel = paluwaganIdDisplay5; break;
            case 5: paluwaganIdLabel = paluwaganIdDisplay6; break;
            default: return;
        }

        if (paluwaganIdLabel == null || paluwaganIdLabel.getText().isEmpty() || paluwaganIdLabel.getText().equals("N/A")) {
            JOptionPane.showMessageDialog(this, "No plan selected.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int paluwaganId;
        try {
            paluwaganId = Integer.parseInt(paluwaganIdLabel.getText());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid plan ID.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String query = "SELECT pa.chosen_slot, pa.contributions_left, pp.number_of_slots, pp.contribution_amount, pp.1st_contribution, pp.2nd_contribution, pp.3rd_contribution, pp.4th_contribution, pp.5th_contribution, pp.6th_contribution, pp.7th_contribution, pp.8th_contribution, pp.9th_contribution, pp.10th_contribution, pp.11th_contribution, pp.12th_contribution FROM paluwagan_active pa JOIN paluwagan_plan pp ON pa.paluwagan_id = pp.plan_id WHERE pa.paluwagan_id = ? AND pa.client_id = ?";

        try (PreparedStatement pstmt = connection.prepareStatement(query)) {
            pstmt.setInt(1, paluwaganId);
            pstmt.setInt(2, loggedInClientId);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                String chosenSlot = rs.getString("chosen_slot");
                int numberOfSlots = rs.getInt("number_of_slots");
                double contributionAmount = rs.getDouble("contribution_amount");
                int contributionsLeft = rs.getInt("contributions_left");

                String[] contributionDates = new String[12];
                contributionDates[0] = rs.getString("1st_contribution");
                contributionDates[1] = rs.getString("2nd_contribution");
                contributionDates[2] = rs.getString("3rd_contribution");
                contributionDates[3] = rs.getString("4th_contribution");
                contributionDates[4] = rs.getString("5th_contribution");
                contributionDates[5] = rs.getString("6th_contribution");
                contributionDates[6] = rs.getString("7th_contribution");
                contributionDates[7] = rs.getString("8th_contribution");
                contributionDates[8] = rs.getString("9th_contribution");
                contributionDates[9] = rs.getString("10th_contribution");
                contributionDates[10] = rs.getString("11th_contribution");
                contributionDates[11] = rs.getString("12th_contribution");

                new C_ContributionLeftPopup(this, connection, paluwaganId, contributionsLeft,
                        contributionAmount, contributionDates, numberOfSlots);
            } else {
                JOptionPane.showMessageDialog(this, "Plan ID " + paluwaganId + " not found.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(),
                    "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void handlePayNow(int paluwaganId, int panelIndex, String paymentMethod) {
        String query = "SELECT pa.contributions_left, pp.number_of_slots, pp.contribution_amount FROM paluwagan_active pa JOIN paluwagan_plan pp ON pa.paluwagan_id = pp.plan_id WHERE pa.paluwagan_id = ? AND pa.client_id = ?";

        try (PreparedStatement pstmt = connection.prepareStatement(query)) {
            pstmt.setInt(1, paluwaganId);
            pstmt.setInt(2, loggedInClientId);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                int contributionsLeftInActiveBeforePayment = rs.getInt("contributions_left");
                double contributionAmount = rs.getDouble("contribution_amount");

                if (contributionsLeftInActiveBeforePayment <= 0) {
                    String message = """
                        <html>
                            <div style='font-family: "Segoe UI", sans-serif;'>
                                <h2 style='color: green; margin-top: -50px;'>Payment Complete</h2>
                                <p style='font-weight: normal;'>All contributions paid for Plan ID: %d</p>
                            </div>
                        </html>
                        """.formatted(paluwaganId);
                    JOptionPane.showMessageDialog(this, message, "Payment Complete", JOptionPane.INFORMATION_MESSAGE);
                    return;
                }

                if (paymentMethod == null) {
                    new C_PayNowPopup(this, loggedInClientId, paluwaganId, contributionAmount, panelIndex, connection);
                    return;
                }

                connection.setAutoCommit(false);
                try {
                    Random random = new Random();
                    int paymentId = 10000 + random.nextInt(90000);

                    String checkIdQuery = "SELECT COUNT(*) FROM paluwagan_payments WHERE payment_id = ?";
                    try (PreparedStatement checkIdStmt = connection.prepareStatement(checkIdQuery)) {
                        checkIdStmt.setInt(1, paymentId);
                        ResultSet idRs = checkIdStmt.executeQuery();
                        if (idRs.next() && idRs.getInt(1) > 0) {
                            String conflictMessage = """
                                <html>
                                    <div style='font-family: "Segoe UI", sans-serif;'>
                                        <h2 style='color: red; margin: 0;'>Payment Error</h2>
                                        <p style='margin-top: 8px;'>A conflict occurred while generating a Payment ID.</p>
                                        <p>Please try again to proceed with the payment.</p>
                                    </div>
                                </html>
                                """;
                            JOptionPane.showMessageDialog(this, conflictMessage, "Error", JOptionPane.ERROR_MESSAGE);
                            connection.rollback();
                            connection.setAutoCommit(true);
                            return;
                        }
                    }

                    // CALCULATE CONTRIBUTIONS LEFT AFTER PAYMENT
                    int contributionsLeftAfterPayment = contributionsLeftInActiveBeforePayment - 1;

                    String insertQuery = "INSERT INTO paluwagan_payments (payment_id, paluwagan_id, client_id, contributions_amount, contributions_left, payment_date, payment_method) " +
                                        "VALUES (?, ?, ?, ?, ?, ?, ?)";
                    try (PreparedStatement insertPstmt = connection.prepareStatement(insertQuery)) {
                        insertPstmt.setInt(1, paymentId);
                        insertPstmt.setInt(2, paluwaganId);
                        insertPstmt.setInt(3, loggedInClientId);
                        insertPstmt.setDouble(4, contributionAmount);
                        insertPstmt.setInt(5, contributionsLeftAfterPayment);
                        insertPstmt.setTimestamp(6, Timestamp.valueOf(LocalDateTime.now()));
                        insertPstmt.setString(7, paymentMethod);
                        insertPstmt.executeUpdate();
                    }

                    String updateQuery = "UPDATE paluwagan_active SET contributions_left = ? WHERE paluwagan_id = ? AND client_id = ?";
                    try (PreparedStatement updatePstmt = connection.prepareStatement(updateQuery)) {
                        updatePstmt.setInt(1, contributionsLeftAfterPayment);
                        updatePstmt.setInt(2, paluwaganId);
                        updatePstmt.setInt(3, loggedInClientId);
                        int rowsUpdated = updatePstmt.executeUpdate();
                        if (rowsUpdated == 0) {
                            throw new SQLException("Failed to update contributions_left in paluwagan_active");
                        }
                    }

                    connection.commit();

                    String message = """
                        <html>
                            <div style='font-family: "Segoe UI", sans-serif;'>
                                <h2 style='color: green; margin-top: -50px;'>Payment Success</h2>
                                <p style='font-weight: normal;'>
                                    Payment of <b>%.2f</b> recorded for Plan ID: <b>%d</b> via <b>%s</b>.<br>
                                    <br>Payment Recorded! Contributions Left: <b>%d</b>
                                </p>
                            </div>
                        </html>
                        """.formatted(contributionAmount, paluwaganId, paymentMethod, contributionsLeftAfterPayment);
                    JOptionPane.showMessageDialog(this, message, "Payment Success", JOptionPane.INFORMATION_MESSAGE);

                    displayPaluwaganActive();
                } catch (SQLException ex) {
                    connection.rollback();
                    throw ex;
                } finally {
                    connection.setAutoCommit(true);
                }
            } else {
                String message = """
                    <html>
                        <div style='font-family: "Segoe UI", sans-serif;'>
                            <h2 style='color: red; margin-top: -50px;'>Error</h2>
                            <p style='font-weight: normal;'>Plan ID %d not found.</p>
                        </div>
                    </html>
                    """.formatted(paluwaganId);
                JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (SQLException ex) {
            String message = """
                <html>
                    <div style='font-family: "Segoe UI", sans-serif;'>
                        <h2 style='color: red; margin-top: -50px;'>Database Error</h2>
                        <p style='font-weight: normal;'>Error: <span style='color: #555;'>%s</span></p>
                </div>
            </html>
            """.formatted(ex.getMessage());
            JOptionPane.showMessageDialog(this, message, "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainPanel = new javax.swing.JPanel();
        paluwaganScroll = new javax.swing.JScrollPane();
        paluwaganLists1 = new javax.swing.JPanel();
        paluwagan1 = new javax.swing.JPanel();
        payNowBtn1 = new javax.swing.JButton();
        paluwaganNameDisplay1 = new javax.swing.JLabel();
        paluwaganIdDisplay1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        paluwaganIdTitle3 = new javax.swing.JLabel();
        chosenSlotDisplay1 = new javax.swing.JLabel();
        paluwaganIdTitle4 = new javax.swing.JLabel();
        PayoutDateDisplay1 = new javax.swing.JLabel();
        JoinedDateDisplay1 = new javax.swing.JLabel();
        paluwaganIdTitle5 = new javax.swing.JLabel();
        contributionLeftBtn1 = new javax.swing.JButton();
        paluwagan2 = new javax.swing.JPanel();
        payNowBtn2 = new javax.swing.JButton();
        paluwaganNameDisplay2 = new javax.swing.JLabel();
        paluwaganIdDisplay2 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        paluwaganIdTitle6 = new javax.swing.JLabel();
        chosenSlotDisplay2 = new javax.swing.JLabel();
        paluwaganIdTitle7 = new javax.swing.JLabel();
        PayoutDateDisplay2 = new javax.swing.JLabel();
        JoinedDateDisplay2 = new javax.swing.JLabel();
        paluwaganIdTitle8 = new javax.swing.JLabel();
        contributionLeftBtn2 = new javax.swing.JButton();
        paluwagan3 = new javax.swing.JPanel();
        payNowBtn3 = new javax.swing.JButton();
        paluwaganNameDisplay3 = new javax.swing.JLabel();
        paluwaganIdDisplay3 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jPanel8 = new javax.swing.JPanel();
        paluwaganIdTitle9 = new javax.swing.JLabel();
        chosenSlotDisplay3 = new javax.swing.JLabel();
        paluwaganIdTitle10 = new javax.swing.JLabel();
        PayoutDateDisplay3 = new javax.swing.JLabel();
        JoinedDateDisplay3 = new javax.swing.JLabel();
        paluwaganIdTitle11 = new javax.swing.JLabel();
        contributionLeftBtn3 = new javax.swing.JButton();
        paluwagan4 = new javax.swing.JPanel();
        payNowBtn4 = new javax.swing.JButton();
        paluwaganNameDisplay4 = new javax.swing.JLabel();
        paluwaganIdDisplay4 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jPanel9 = new javax.swing.JPanel();
        paluwaganIdTitle12 = new javax.swing.JLabel();
        chosenSlotDisplay4 = new javax.swing.JLabel();
        paluwaganIdTitle13 = new javax.swing.JLabel();
        PayoutDateDisplay4 = new javax.swing.JLabel();
        JoinedDateDisplay4 = new javax.swing.JLabel();
        paluwaganIdTitle14 = new javax.swing.JLabel();
        contributionLeftBtn4 = new javax.swing.JButton();
        paluwagan5 = new javax.swing.JPanel();
        payNowBtn5 = new javax.swing.JButton();
        paluwaganNameDisplay5 = new javax.swing.JLabel();
        paluwaganIdDisplay5 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jPanel10 = new javax.swing.JPanel();
        paluwaganIdTitle15 = new javax.swing.JLabel();
        chosenSlotDisplay5 = new javax.swing.JLabel();
        paluwaganIdTitle16 = new javax.swing.JLabel();
        PayoutDateDisplay5 = new javax.swing.JLabel();
        JoinedDateDisplay5 = new javax.swing.JLabel();
        paluwaganIdTitle17 = new javax.swing.JLabel();
        contributionLeftBtn5 = new javax.swing.JButton();
        paluwagan6 = new javax.swing.JPanel();
        payNowBtn6 = new javax.swing.JButton();
        paluwaganNameDisplay6 = new javax.swing.JLabel();
        paluwaganIdDisplay6 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jPanel11 = new javax.swing.JPanel();
        paluwaganIdTitle18 = new javax.swing.JLabel();
        chosenSlotDisplay6 = new javax.swing.JLabel();
        paluwaganIdTitle19 = new javax.swing.JLabel();
        PayoutDateDisplay6 = new javax.swing.JLabel();
        JoinedDateDisplay6 = new javax.swing.JLabel();
        paluwaganIdTitle20 = new javax.swing.JLabel();
        contributionLeftBtn6 = new javax.swing.JButton();
        sidePanel = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        myProfileBtn = new javax.swing.JButton();
        browsePaluwaganBtn = new javax.swing.JButton();
        myPaluwaganBtn = new javax.swing.JButton();
        signOut1 = new javax.swing.JLabel();
        homeBtn = new javax.swing.JButton();
        paluwaganIdTitle2 = new javax.swing.JLabel();
        jLabel58 = new javax.swing.JLabel();
        close = new javax.swing.JLabel();
        minimize = new javax.swing.JLabel();
        back = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(900, 601));
        setUndecorated(true);

        paluwaganScroll.setBorder(null);
        paluwaganScroll.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        paluwaganScroll.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);
        paluwaganScroll.setPreferredSize(new java.awt.Dimension(850, 1967));

        paluwagan1.setBackground(new java.awt.Color(255, 255, 255));
        paluwagan1.setMaximumSize(new java.awt.Dimension(711, 415));
        paluwagan1.setMinimumSize(new java.awt.Dimension(711, 415));

        payNowBtn1.setBackground(new java.awt.Color(118, 204, 118));
        payNowBtn1.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        payNowBtn1.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\paymentIcon.png")); // NOI18N
        payNowBtn1.setText("Pay Now");
        payNowBtn1.setBorder(null);
        payNowBtn1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        payNowBtn1.setFocusable(false);
        payNowBtn1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                payNowBtn1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                payNowBtn1MouseExited(evt);
            }
        });
        payNowBtn1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                payNowBtn1ActionPerformed(evt);
            }
        });
        payNowBtn1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                payNowBtn1KeyPressed(evt);
            }
        });

        paluwaganNameDisplay1.setBackground(new java.awt.Color(204, 204, 204));
        paluwaganNameDisplay1.setFont(new java.awt.Font("Segoe UI Black", 1, 24)); // NOI18N
        paluwaganNameDisplay1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        paluwaganNameDisplay1.setText("null");
        paluwaganNameDisplay1.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        paluwaganIdDisplay1.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdDisplay1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        paluwaganIdDisplay1.setText("null");

        jLabel3.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel3.setText("Slot Details");

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 450, Short.MAX_VALUE)
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 3, Short.MAX_VALUE)
        );

        paluwaganIdTitle3.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle3.setText("Chosen Slot");

        chosenSlotDisplay1.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        chosenSlotDisplay1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chosenSlotDisplay1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        paluwaganIdTitle4.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle4.setText("Payout Date");

        PayoutDateDisplay1.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        PayoutDateDisplay1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        PayoutDateDisplay1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        JoinedDateDisplay1.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        JoinedDateDisplay1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        JoinedDateDisplay1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        paluwaganIdTitle5.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle5.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle5.setText("Joined Date");

        contributionLeftBtn1.setBackground(new java.awt.Color(102, 102, 255));
        contributionLeftBtn1.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        contributionLeftBtn1.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\checklistIcon.png")); // NOI18N
        contributionLeftBtn1.setText("Contribution Left");
        contributionLeftBtn1.setBorder(null);
        contributionLeftBtn1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        contributionLeftBtn1.setFocusable(false);
        contributionLeftBtn1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                contributionLeftBtn1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                contributionLeftBtn1MouseExited(evt);
            }
        });
        contributionLeftBtn1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                contributionLeftBtn1ActionPerformed(evt);
            }
        });
        contributionLeftBtn1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                contributionLeftBtn1KeyPressed(evt);
            }
        });

        javax.swing.GroupLayout paluwagan1Layout = new javax.swing.GroupLayout(paluwagan1);
        paluwagan1.setLayout(paluwagan1Layout);
        paluwagan1Layout.setHorizontalGroup(
            paluwagan1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paluwagan1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(paluwagan1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(paluwaganNameDisplay1, javax.swing.GroupLayout.PREFERRED_SIZE, 488, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(paluwaganIdDisplay1, javax.swing.GroupLayout.PREFERRED_SIZE, 488, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(paluwagan1Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(paluwagan1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(paluwagan1Layout.createSequentialGroup()
                        .addGroup(paluwagan1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(paluwaganIdTitle3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(chosenSlotDisplay1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(35, 35, 35)
                        .addGroup(paluwagan1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(paluwaganIdTitle4, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(PayoutDateDisplay1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(paluwagan1Layout.createSequentialGroup()
                        .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(440, 440, 440))
                    .addGroup(paluwagan1Layout.createSequentialGroup()
                        .addGroup(paluwagan1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(paluwagan1Layout.createSequentialGroup()
                                .addGroup(paluwagan1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(JoinedDateDisplay1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(paluwaganIdTitle5, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(payNowBtn1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGap(35, 35, 35)
                                .addComponent(contributionLeftBtn1, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        paluwagan1Layout.setVerticalGroup(
            paluwagan1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paluwagan1Layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(paluwaganNameDisplay1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(paluwaganIdDisplay1, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(paluwagan1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(paluwagan1Layout.createSequentialGroup()
                        .addComponent(paluwaganIdTitle3, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(chosenSlotDisplay1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(paluwagan1Layout.createSequentialGroup()
                        .addComponent(paluwaganIdTitle4, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(PayoutDateDisplay1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(paluwaganIdTitle5, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(paluwagan1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(JoinedDateDisplay1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(contributionLeftBtn1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(payNowBtn1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        paluwagan2.setBackground(new java.awt.Color(255, 255, 255));
        paluwagan2.setMaximumSize(new java.awt.Dimension(711, 415));
        paluwagan2.setMinimumSize(new java.awt.Dimension(711, 415));

        payNowBtn2.setBackground(new java.awt.Color(118, 204, 118));
        payNowBtn2.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        payNowBtn2.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\paymentIcon.png")); // NOI18N
        payNowBtn2.setText("Pay Now");
        payNowBtn2.setBorder(null);
        payNowBtn2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        payNowBtn2.setFocusable(false);
        payNowBtn2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                payNowBtn2MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                payNowBtn2MouseExited(evt);
            }
        });
        payNowBtn2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                payNowBtn2ActionPerformed(evt);
            }
        });
        payNowBtn2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                payNowBtn2KeyPressed(evt);
            }
        });

        paluwaganNameDisplay2.setBackground(new java.awt.Color(204, 204, 204));
        paluwaganNameDisplay2.setFont(new java.awt.Font("Segoe UI Black", 1, 24)); // NOI18N
        paluwaganNameDisplay2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        paluwaganNameDisplay2.setText("null");
        paluwaganNameDisplay2.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        paluwaganIdDisplay2.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdDisplay2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        paluwaganIdDisplay2.setText("null");

        jLabel4.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel4.setText("Slot Details");

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 450, Short.MAX_VALUE)
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 3, Short.MAX_VALUE)
        );

        paluwaganIdTitle6.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle6.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle6.setText("Chosen Slot");

        chosenSlotDisplay2.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        chosenSlotDisplay2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chosenSlotDisplay2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        paluwaganIdTitle7.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle7.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle7.setText("Payout Date");

        PayoutDateDisplay2.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        PayoutDateDisplay2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        PayoutDateDisplay2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        JoinedDateDisplay2.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        JoinedDateDisplay2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        JoinedDateDisplay2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        paluwaganIdTitle8.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle8.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle8.setText("Joined Date");

        contributionLeftBtn2.setBackground(new java.awt.Color(102, 102, 255));
        contributionLeftBtn2.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        contributionLeftBtn2.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\checklistIcon.png")); // NOI18N
        contributionLeftBtn2.setText("Contribution Left");
        contributionLeftBtn2.setBorder(null);
        contributionLeftBtn2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        contributionLeftBtn2.setFocusable(false);
        contributionLeftBtn2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                contributionLeftBtn2MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                contributionLeftBtn2MouseExited(evt);
            }
        });
        contributionLeftBtn2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                contributionLeftBtn2ActionPerformed(evt);
            }
        });
        contributionLeftBtn2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                contributionLeftBtn2KeyPressed(evt);
            }
        });

        javax.swing.GroupLayout paluwagan2Layout = new javax.swing.GroupLayout(paluwagan2);
        paluwagan2.setLayout(paluwagan2Layout);
        paluwagan2Layout.setHorizontalGroup(
            paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paluwagan2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(paluwaganNameDisplay2, javax.swing.GroupLayout.PREFERRED_SIZE, 488, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(paluwaganIdDisplay2, javax.swing.GroupLayout.PREFERRED_SIZE, 488, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(paluwagan2Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(paluwagan2Layout.createSequentialGroup()
                        .addGroup(paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(paluwaganIdTitle6, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(chosenSlotDisplay2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(35, 35, 35)
                        .addGroup(paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(paluwaganIdTitle7, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(PayoutDateDisplay2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(paluwagan2Layout.createSequentialGroup()
                        .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(440, 440, 440))
                    .addGroup(paluwagan2Layout.createSequentialGroup()
                        .addGroup(paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(paluwagan2Layout.createSequentialGroup()
                                .addGroup(paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(JoinedDateDisplay2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(paluwaganIdTitle8, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(payNowBtn2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGap(35, 35, 35)
                                .addComponent(contributionLeftBtn2, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        paluwagan2Layout.setVerticalGroup(
            paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paluwagan2Layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(paluwaganNameDisplay2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(paluwaganIdDisplay2, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(paluwagan2Layout.createSequentialGroup()
                        .addComponent(paluwaganIdTitle6, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(chosenSlotDisplay2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(paluwagan2Layout.createSequentialGroup()
                        .addComponent(paluwaganIdTitle7, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(PayoutDateDisplay2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(paluwaganIdTitle8, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(JoinedDateDisplay2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(contributionLeftBtn2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(payNowBtn2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        paluwagan3.setBackground(new java.awt.Color(255, 255, 255));
        paluwagan3.setMaximumSize(new java.awt.Dimension(711, 415));
        paluwagan3.setMinimumSize(new java.awt.Dimension(711, 415));

        payNowBtn3.setBackground(new java.awt.Color(118, 204, 118));
        payNowBtn3.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        payNowBtn3.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\paymentIcon.png")); // NOI18N
        payNowBtn3.setText("Pay Now");
        payNowBtn3.setBorder(null);
        payNowBtn3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        payNowBtn3.setFocusable(false);
        payNowBtn3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                payNowBtn3MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                payNowBtn3MouseExited(evt);
            }
        });
        payNowBtn3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                payNowBtn3ActionPerformed(evt);
            }
        });
        payNowBtn3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                payNowBtn3KeyPressed(evt);
            }
        });

        paluwaganNameDisplay3.setBackground(new java.awt.Color(204, 204, 204));
        paluwaganNameDisplay3.setFont(new java.awt.Font("Segoe UI Black", 1, 24)); // NOI18N
        paluwaganNameDisplay3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        paluwaganNameDisplay3.setText("null");
        paluwaganNameDisplay3.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        paluwaganIdDisplay3.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdDisplay3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        paluwaganIdDisplay3.setText("null");

        jLabel5.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel5.setText("Slot Details");

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 450, Short.MAX_VALUE)
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 3, Short.MAX_VALUE)
        );

        paluwaganIdTitle9.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle9.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle9.setText("Chosen Slot");

        chosenSlotDisplay3.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        chosenSlotDisplay3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chosenSlotDisplay3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        paluwaganIdTitle10.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle10.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle10.setText("Payout Date");

        PayoutDateDisplay3.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        PayoutDateDisplay3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        PayoutDateDisplay3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        JoinedDateDisplay3.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        JoinedDateDisplay3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        JoinedDateDisplay3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        paluwaganIdTitle11.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle11.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle11.setText("Joined Date");

        contributionLeftBtn3.setBackground(new java.awt.Color(102, 102, 255));
        contributionLeftBtn3.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        contributionLeftBtn3.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\checklistIcon.png")); // NOI18N
        contributionLeftBtn3.setText("Contribution Left");
        contributionLeftBtn3.setBorder(null);
        contributionLeftBtn3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        contributionLeftBtn3.setFocusable(false);
        contributionLeftBtn3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                contributionLeftBtn3MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                contributionLeftBtn3MouseExited(evt);
            }
        });
        contributionLeftBtn3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                contributionLeftBtn3ActionPerformed(evt);
            }
        });
        contributionLeftBtn3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                contributionLeftBtn3KeyPressed(evt);
            }
        });

        javax.swing.GroupLayout paluwagan3Layout = new javax.swing.GroupLayout(paluwagan3);
        paluwagan3.setLayout(paluwagan3Layout);
        paluwagan3Layout.setHorizontalGroup(
            paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paluwagan3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(paluwaganNameDisplay3, javax.swing.GroupLayout.PREFERRED_SIZE, 488, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(paluwaganIdDisplay3, javax.swing.GroupLayout.PREFERRED_SIZE, 488, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(paluwagan3Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(paluwagan3Layout.createSequentialGroup()
                        .addGroup(paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(paluwaganIdTitle9, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(chosenSlotDisplay3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(35, 35, 35)
                        .addGroup(paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(paluwaganIdTitle10, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(PayoutDateDisplay3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(paluwagan3Layout.createSequentialGroup()
                        .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(440, 440, 440))
                    .addGroup(paluwagan3Layout.createSequentialGroup()
                        .addGroup(paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(paluwagan3Layout.createSequentialGroup()
                                .addGroup(paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(JoinedDateDisplay3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(paluwaganIdTitle11, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(payNowBtn3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGap(35, 35, 35)
                                .addComponent(contributionLeftBtn3, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        paluwagan3Layout.setVerticalGroup(
            paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paluwagan3Layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(paluwaganNameDisplay3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(paluwaganIdDisplay3, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(paluwagan3Layout.createSequentialGroup()
                        .addComponent(paluwaganIdTitle9, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(chosenSlotDisplay3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(paluwagan3Layout.createSequentialGroup()
                        .addComponent(paluwaganIdTitle10, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(PayoutDateDisplay3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(paluwaganIdTitle11, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(JoinedDateDisplay3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(contributionLeftBtn3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(payNowBtn3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        paluwagan4.setBackground(new java.awt.Color(255, 255, 255));
        paluwagan4.setMaximumSize(new java.awt.Dimension(711, 415));
        paluwagan4.setMinimumSize(new java.awt.Dimension(711, 415));

        payNowBtn4.setBackground(new java.awt.Color(118, 204, 118));
        payNowBtn4.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        payNowBtn4.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\paymentIcon.png")); // NOI18N
        payNowBtn4.setText("Pay Now");
        payNowBtn4.setBorder(null);
        payNowBtn4.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        payNowBtn4.setFocusable(false);
        payNowBtn4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                payNowBtn4MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                payNowBtn4MouseExited(evt);
            }
        });
        payNowBtn4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                payNowBtn4ActionPerformed(evt);
            }
        });
        payNowBtn4.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                payNowBtn4KeyPressed(evt);
            }
        });

        paluwaganNameDisplay4.setBackground(new java.awt.Color(204, 204, 204));
        paluwaganNameDisplay4.setFont(new java.awt.Font("Segoe UI Black", 1, 24)); // NOI18N
        paluwaganNameDisplay4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        paluwaganNameDisplay4.setText("null");
        paluwaganNameDisplay4.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        paluwaganIdDisplay4.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdDisplay4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        paluwaganIdDisplay4.setText("null");

        jLabel6.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel6.setText("Slot Details");

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 450, Short.MAX_VALUE)
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 3, Short.MAX_VALUE)
        );

        paluwaganIdTitle12.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle12.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle12.setText("Chosen Slot");

        chosenSlotDisplay4.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        chosenSlotDisplay4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chosenSlotDisplay4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        paluwaganIdTitle13.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle13.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle13.setText("Payout Date");

        PayoutDateDisplay4.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        PayoutDateDisplay4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        PayoutDateDisplay4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        JoinedDateDisplay4.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        JoinedDateDisplay4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        JoinedDateDisplay4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        paluwaganIdTitle14.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle14.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle14.setText("Joined Date");

        contributionLeftBtn4.setBackground(new java.awt.Color(102, 102, 255));
        contributionLeftBtn4.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        contributionLeftBtn4.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\checklistIcon.png")); // NOI18N
        contributionLeftBtn4.setText("Contribution Left");
        contributionLeftBtn4.setBorder(null);
        contributionLeftBtn4.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        contributionLeftBtn4.setFocusable(false);
        contributionLeftBtn4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                contributionLeftBtn4MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                contributionLeftBtn4MouseExited(evt);
            }
        });
        contributionLeftBtn4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                contributionLeftBtn4ActionPerformed(evt);
            }
        });
        contributionLeftBtn4.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                contributionLeftBtn4KeyPressed(evt);
            }
        });

        javax.swing.GroupLayout paluwagan4Layout = new javax.swing.GroupLayout(paluwagan4);
        paluwagan4.setLayout(paluwagan4Layout);
        paluwagan4Layout.setHorizontalGroup(
            paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paluwagan4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(paluwaganNameDisplay4, javax.swing.GroupLayout.PREFERRED_SIZE, 488, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(paluwaganIdDisplay4, javax.swing.GroupLayout.PREFERRED_SIZE, 488, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(paluwagan4Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(paluwagan4Layout.createSequentialGroup()
                        .addGroup(paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(paluwaganIdTitle12, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(chosenSlotDisplay4, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(35, 35, 35)
                        .addGroup(paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(paluwaganIdTitle13, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(PayoutDateDisplay4, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(paluwagan4Layout.createSequentialGroup()
                        .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(440, 440, 440))
                    .addGroup(paluwagan4Layout.createSequentialGroup()
                        .addGroup(paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(paluwagan4Layout.createSequentialGroup()
                                .addGroup(paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(JoinedDateDisplay4, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(paluwaganIdTitle14, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(payNowBtn4, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGap(35, 35, 35)
                                .addComponent(contributionLeftBtn4, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        paluwagan4Layout.setVerticalGroup(
            paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paluwagan4Layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(paluwaganNameDisplay4, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(paluwaganIdDisplay4, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(paluwagan4Layout.createSequentialGroup()
                        .addComponent(paluwaganIdTitle12, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(chosenSlotDisplay4, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(paluwagan4Layout.createSequentialGroup()
                        .addComponent(paluwaganIdTitle13, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(PayoutDateDisplay4, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(paluwaganIdTitle14, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(JoinedDateDisplay4, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(contributionLeftBtn4, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(payNowBtn4, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        paluwagan5.setBackground(new java.awt.Color(255, 255, 255));
        paluwagan5.setMaximumSize(new java.awt.Dimension(711, 415));
        paluwagan5.setMinimumSize(new java.awt.Dimension(711, 415));

        payNowBtn5.setBackground(new java.awt.Color(118, 204, 118));
        payNowBtn5.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        payNowBtn5.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\paymentIcon.png")); // NOI18N
        payNowBtn5.setText("Pay Now");
        payNowBtn5.setBorder(null);
        payNowBtn5.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        payNowBtn5.setFocusable(false);
        payNowBtn5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                payNowBtn5MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                payNowBtn5MouseExited(evt);
            }
        });
        payNowBtn5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                payNowBtn5ActionPerformed(evt);
            }
        });
        payNowBtn5.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                payNowBtn5KeyPressed(evt);
            }
        });

        paluwaganNameDisplay5.setBackground(new java.awt.Color(204, 204, 204));
        paluwaganNameDisplay5.setFont(new java.awt.Font("Segoe UI Black", 1, 24)); // NOI18N
        paluwaganNameDisplay5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        paluwaganNameDisplay5.setText("null");
        paluwaganNameDisplay5.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        paluwaganIdDisplay5.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdDisplay5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        paluwaganIdDisplay5.setText("null");

        jLabel7.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel7.setText("Slot Details");

        javax.swing.GroupLayout jPanel10Layout = new javax.swing.GroupLayout(jPanel10);
        jPanel10.setLayout(jPanel10Layout);
        jPanel10Layout.setHorizontalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 450, Short.MAX_VALUE)
        );
        jPanel10Layout.setVerticalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 3, Short.MAX_VALUE)
        );

        paluwaganIdTitle15.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle15.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle15.setText("Chosen Slot");

        chosenSlotDisplay5.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        chosenSlotDisplay5.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chosenSlotDisplay5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        paluwaganIdTitle16.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle16.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle16.setText("Payout Date");

        PayoutDateDisplay5.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        PayoutDateDisplay5.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        PayoutDateDisplay5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        JoinedDateDisplay5.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        JoinedDateDisplay5.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        JoinedDateDisplay5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        paluwaganIdTitle17.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle17.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle17.setText("Joined Date");

        contributionLeftBtn5.setBackground(new java.awt.Color(102, 102, 255));
        contributionLeftBtn5.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        contributionLeftBtn5.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\checklistIcon.png")); // NOI18N
        contributionLeftBtn5.setText("Contribution Left");
        contributionLeftBtn5.setBorder(null);
        contributionLeftBtn5.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        contributionLeftBtn5.setFocusable(false);
        contributionLeftBtn5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                contributionLeftBtn5MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                contributionLeftBtn5MouseExited(evt);
            }
        });
        contributionLeftBtn5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                contributionLeftBtn5ActionPerformed(evt);
            }
        });
        contributionLeftBtn5.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                contributionLeftBtn5KeyPressed(evt);
            }
        });

        javax.swing.GroupLayout paluwagan5Layout = new javax.swing.GroupLayout(paluwagan5);
        paluwagan5.setLayout(paluwagan5Layout);
        paluwagan5Layout.setHorizontalGroup(
            paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paluwagan5Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(paluwaganNameDisplay5, javax.swing.GroupLayout.PREFERRED_SIZE, 488, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(paluwaganIdDisplay5, javax.swing.GroupLayout.PREFERRED_SIZE, 488, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(paluwagan5Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(paluwagan5Layout.createSequentialGroup()
                        .addGroup(paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(paluwaganIdTitle15, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(chosenSlotDisplay5, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(35, 35, 35)
                        .addGroup(paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(paluwaganIdTitle16, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(PayoutDateDisplay5, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(paluwagan5Layout.createSequentialGroup()
                        .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(440, 440, 440))
                    .addGroup(paluwagan5Layout.createSequentialGroup()
                        .addGroup(paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(paluwagan5Layout.createSequentialGroup()
                                .addGroup(paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(JoinedDateDisplay5, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(paluwaganIdTitle17, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(payNowBtn5, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGap(35, 35, 35)
                                .addComponent(contributionLeftBtn5, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jPanel10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        paluwagan5Layout.setVerticalGroup(
            paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paluwagan5Layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(paluwaganNameDisplay5, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(paluwaganIdDisplay5, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel7)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(paluwagan5Layout.createSequentialGroup()
                        .addComponent(paluwaganIdTitle15, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(chosenSlotDisplay5, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(paluwagan5Layout.createSequentialGroup()
                        .addComponent(paluwaganIdTitle16, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(PayoutDateDisplay5, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(paluwaganIdTitle17, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(JoinedDateDisplay5, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(contributionLeftBtn5, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(payNowBtn5, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        paluwagan6.setBackground(new java.awt.Color(255, 255, 255));
        paluwagan6.setMaximumSize(new java.awt.Dimension(711, 415));
        paluwagan6.setMinimumSize(new java.awt.Dimension(711, 415));

        payNowBtn6.setBackground(new java.awt.Color(118, 204, 118));
        payNowBtn6.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        payNowBtn6.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\paymentIcon.png")); // NOI18N
        payNowBtn6.setText("Pay Now");
        payNowBtn6.setBorder(null);
        payNowBtn6.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        payNowBtn6.setFocusable(false);
        payNowBtn6.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                payNowBtn6MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                payNowBtn6MouseExited(evt);
            }
        });
        payNowBtn6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                payNowBtn6ActionPerformed(evt);
            }
        });
        payNowBtn6.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                payNowBtn6KeyPressed(evt);
            }
        });

        paluwaganNameDisplay6.setBackground(new java.awt.Color(204, 204, 204));
        paluwaganNameDisplay6.setFont(new java.awt.Font("Segoe UI Black", 1, 24)); // NOI18N
        paluwaganNameDisplay6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        paluwaganNameDisplay6.setText("null");
        paluwaganNameDisplay6.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        paluwaganIdDisplay6.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdDisplay6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        paluwaganIdDisplay6.setText("null");

        jLabel8.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel8.setText("Slot Details");

        javax.swing.GroupLayout jPanel11Layout = new javax.swing.GroupLayout(jPanel11);
        jPanel11.setLayout(jPanel11Layout);
        jPanel11Layout.setHorizontalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 450, Short.MAX_VALUE)
        );
        jPanel11Layout.setVerticalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 3, Short.MAX_VALUE)
        );

        paluwaganIdTitle18.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle18.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle18.setText("Chosen Slot");

        chosenSlotDisplay6.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        chosenSlotDisplay6.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        chosenSlotDisplay6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        paluwaganIdTitle19.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle19.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle19.setText("Payout Date");

        PayoutDateDisplay6.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        PayoutDateDisplay6.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        PayoutDateDisplay6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        JoinedDateDisplay6.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        JoinedDateDisplay6.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        JoinedDateDisplay6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        paluwaganIdTitle20.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdTitle20.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        paluwaganIdTitle20.setText("Joined Date");

        contributionLeftBtn6.setBackground(new java.awt.Color(102, 102, 255));
        contributionLeftBtn6.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        contributionLeftBtn6.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\checklistIcon.png")); // NOI18N
        contributionLeftBtn6.setText("Contribution Left");
        contributionLeftBtn6.setBorder(null);
        contributionLeftBtn6.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        contributionLeftBtn6.setFocusable(false);
        contributionLeftBtn6.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                contributionLeftBtn6MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                contributionLeftBtn6MouseExited(evt);
            }
        });
        contributionLeftBtn6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                contributionLeftBtn6ActionPerformed(evt);
            }
        });
        contributionLeftBtn6.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                contributionLeftBtn6KeyPressed(evt);
            }
        });

        javax.swing.GroupLayout paluwagan6Layout = new javax.swing.GroupLayout(paluwagan6);
        paluwagan6.setLayout(paluwagan6Layout);
        paluwagan6Layout.setHorizontalGroup(
            paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paluwagan6Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(paluwaganNameDisplay6, javax.swing.GroupLayout.PREFERRED_SIZE, 488, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(paluwaganIdDisplay6, javax.swing.GroupLayout.PREFERRED_SIZE, 488, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(paluwagan6Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(paluwagan6Layout.createSequentialGroup()
                        .addGroup(paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(paluwaganIdTitle18, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(chosenSlotDisplay6, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(35, 35, 35)
                        .addGroup(paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(paluwaganIdTitle19, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(PayoutDateDisplay6, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(paluwagan6Layout.createSequentialGroup()
                        .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(440, 440, 440))
                    .addGroup(paluwagan6Layout.createSequentialGroup()
                        .addGroup(paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(paluwagan6Layout.createSequentialGroup()
                                .addGroup(paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(JoinedDateDisplay6, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(paluwaganIdTitle20, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(payNowBtn6, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGap(35, 35, 35)
                                .addComponent(contributionLeftBtn6, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jPanel11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        paluwagan6Layout.setVerticalGroup(
            paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paluwagan6Layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(paluwaganNameDisplay6, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(paluwaganIdDisplay6, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(paluwagan6Layout.createSequentialGroup()
                        .addComponent(paluwaganIdTitle18, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(chosenSlotDisplay6, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(paluwagan6Layout.createSequentialGroup()
                        .addComponent(paluwaganIdTitle19, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(PayoutDateDisplay6, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(paluwaganIdTitle20, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(JoinedDateDisplay6, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(contributionLeftBtn6, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(payNowBtn6, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout paluwaganLists1Layout = new javax.swing.GroupLayout(paluwaganLists1);
        paluwaganLists1.setLayout(paluwaganLists1Layout);
        paluwaganLists1Layout.setHorizontalGroup(
            paluwaganLists1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paluwaganLists1Layout.createSequentialGroup()
                .addGap(62, 62, 62)
                .addGroup(paluwaganLists1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(paluwagan1, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(paluwagan2, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(paluwagan3, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(paluwagan4, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(paluwagan5, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(paluwagan6, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(338, Short.MAX_VALUE))
        );
        paluwaganLists1Layout.setVerticalGroup(
            paluwaganLists1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paluwaganLists1Layout.createSequentialGroup()
                .addComponent(paluwagan1, javax.swing.GroupLayout.PREFERRED_SIZE, 330, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(paluwagan2, javax.swing.GroupLayout.PREFERRED_SIZE, 330, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(paluwagan3, javax.swing.GroupLayout.PREFERRED_SIZE, 330, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(paluwagan4, javax.swing.GroupLayout.PREFERRED_SIZE, 330, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(paluwagan5, javax.swing.GroupLayout.PREFERRED_SIZE, 330, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(paluwagan6, javax.swing.GroupLayout.PREFERRED_SIZE, 330, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 50, Short.MAX_VALUE))
        );

        paluwaganScroll.setViewportView(paluwaganLists1);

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
        myPaluwaganBtn.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(118, 204, 118), 3));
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
        homeBtn.setBorder(null);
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
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(myProfileBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(signOut1, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(9, 9, 9))
        );

        paluwaganIdTitle2.setFont(new java.awt.Font("Sans Serif Collection", 0, 12)); // NOI18N
        paluwaganIdTitle2.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        paluwaganIdTitle2.setText("ID");

        jLabel58.setFont(new java.awt.Font("Segoe UI Black", 0, 36)); // NOI18N
        jLabel58.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel58.setText("My Paluwagan");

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
        back.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        back.setText("<");
        back.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        back.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                backMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                backMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                backMouseExited(evt);
            }
        });

        javax.swing.GroupLayout mainPanelLayout = new javax.swing.GroupLayout(mainPanel);
        mainPanel.setLayout(mainPanelLayout);
        mainPanelLayout.setHorizontalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, mainPanelLayout.createSequentialGroup()
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addGap(214, 214, 214)
                        .addComponent(paluwaganIdTitle2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(sidePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addComponent(jLabel58)
                        .addGap(113, 113, 113)
                        .addComponent(back, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(minimize, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(close, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12))
                    .addComponent(paluwaganScroll, javax.swing.GroupLayout.PREFERRED_SIZE, 633, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );
        mainPanelLayout.setVerticalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, mainPanelLayout.createSequentialGroup()
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel58, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(minimize, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                                .addComponent(close, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(back, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(18, 18, 18)
                        .addComponent(paluwaganScroll, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                    .addComponent(sidePanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(paluwaganIdTitle2, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(mainPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(mainPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 601, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        setSize(new java.awt.Dimension(900, 601));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void payNowBtn1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_payNowBtn1ActionPerformed
        
    }//GEN-LAST:event_payNowBtn1ActionPerformed

    private void payNowBtn1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_payNowBtn1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_payNowBtn1KeyPressed

    private void myProfileBtnMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_myProfileBtnMouseClicked
        C_MyProfile profile = new C_MyProfile(loggedInClientId);
        profile.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_myProfileBtnMouseClicked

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

    private void browsePaluwaganBtnMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_browsePaluwaganBtnMouseClicked
        C_BrowsePaluwagan browseScreen = new C_BrowsePaluwagan(loggedInClientId);
        browseScreen.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_browsePaluwaganBtnMouseClicked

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

    private void myPaluwaganBtnMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_myPaluwaganBtnMouseClicked
        try {
            C_MyPaluwagan myPaluwagan = new C_MyPaluwagan(loggedInClientId);
            myPaluwagan.setVisible(true);
            this.dispose();
        } catch (Exception e) {
            e.printStackTrace(); // Log the error
            JOptionPane.showMessageDialog(this, "Error opening My Paluwagan: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_myPaluwaganBtnMouseClicked

    private void myPaluwaganBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_myPaluwaganBtnMouseEntered
        myPaluwaganBtn.setBackground(new Color(102, 102, 102));
    }//GEN-LAST:event_myPaluwaganBtnMouseEntered

    private void myPaluwaganBtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_myPaluwaganBtnMouseExited
        myPaluwaganBtn.setBackground(new Color(51,51,51));
    }//GEN-LAST:event_myPaluwaganBtnMouseExited

    private void myPaluwaganBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_myPaluwaganBtnActionPerformed
        C_MyPaluwagan myPaluwagan = new C_MyPaluwagan(loggedInClientId);
        myPaluwagan.setVisible(true);
        this.setVisible(false);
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
        // TODO add your handling code here:
    }//GEN-LAST:event_homeBtnMouseClicked

    private void homeBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_homeBtnMouseEntered
        homeBtn.setBackground(new Color(72, 72, 225));
    }//GEN-LAST:event_homeBtnMouseEntered

    private void homeBtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_homeBtnMouseExited
        homeBtn.setBackground(new Color(102,102,255));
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

    private void contributionLeftBtn1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_contributionLeftBtn1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_contributionLeftBtn1ActionPerformed

    private void contributionLeftBtn1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_contributionLeftBtn1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_contributionLeftBtn1KeyPressed

    private void contributionLeftBtn1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_contributionLeftBtn1MouseEntered
        
    }//GEN-LAST:event_contributionLeftBtn1MouseEntered

    private void contributionLeftBtn1MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_contributionLeftBtn1MouseExited
        
    }//GEN-LAST:event_contributionLeftBtn1MouseExited

    private void payNowBtn1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_payNowBtn1MouseEntered
        
    }//GEN-LAST:event_payNowBtn1MouseEntered

    private void payNowBtn1MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_payNowBtn1MouseExited
        
    }//GEN-LAST:event_payNowBtn1MouseExited

    private void contributionLeftBtn6KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_contributionLeftBtn6KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_contributionLeftBtn6KeyPressed

    private void contributionLeftBtn6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_contributionLeftBtn6ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_contributionLeftBtn6ActionPerformed

    private void contributionLeftBtn6MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_contributionLeftBtn6MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_contributionLeftBtn6MouseExited

    private void contributionLeftBtn6MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_contributionLeftBtn6MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_contributionLeftBtn6MouseEntered

    private void payNowBtn6KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_payNowBtn6KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_payNowBtn6KeyPressed

    private void payNowBtn6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_payNowBtn6ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_payNowBtn6ActionPerformed

    private void payNowBtn6MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_payNowBtn6MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_payNowBtn6MouseExited

    private void payNowBtn6MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_payNowBtn6MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_payNowBtn6MouseEntered

    private void contributionLeftBtn5KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_contributionLeftBtn5KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_contributionLeftBtn5KeyPressed

    private void contributionLeftBtn5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_contributionLeftBtn5ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_contributionLeftBtn5ActionPerformed

    private void contributionLeftBtn5MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_contributionLeftBtn5MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_contributionLeftBtn5MouseExited

    private void contributionLeftBtn5MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_contributionLeftBtn5MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_contributionLeftBtn5MouseEntered

    private void payNowBtn5KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_payNowBtn5KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_payNowBtn5KeyPressed

    private void payNowBtn5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_payNowBtn5ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_payNowBtn5ActionPerformed

    private void payNowBtn5MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_payNowBtn5MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_payNowBtn5MouseExited

    private void payNowBtn5MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_payNowBtn5MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_payNowBtn5MouseEntered

    private void contributionLeftBtn4KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_contributionLeftBtn4KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_contributionLeftBtn4KeyPressed

    private void contributionLeftBtn4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_contributionLeftBtn4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_contributionLeftBtn4ActionPerformed

    private void contributionLeftBtn4MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_contributionLeftBtn4MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_contributionLeftBtn4MouseExited

    private void contributionLeftBtn4MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_contributionLeftBtn4MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_contributionLeftBtn4MouseEntered

    private void payNowBtn4KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_payNowBtn4KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_payNowBtn4KeyPressed

    private void payNowBtn4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_payNowBtn4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_payNowBtn4ActionPerformed

    private void payNowBtn4MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_payNowBtn4MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_payNowBtn4MouseExited

    private void payNowBtn4MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_payNowBtn4MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_payNowBtn4MouseEntered

    private void contributionLeftBtn3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_contributionLeftBtn3KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_contributionLeftBtn3KeyPressed

    private void contributionLeftBtn3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_contributionLeftBtn3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_contributionLeftBtn3ActionPerformed

    private void contributionLeftBtn3MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_contributionLeftBtn3MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_contributionLeftBtn3MouseExited

    private void contributionLeftBtn3MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_contributionLeftBtn3MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_contributionLeftBtn3MouseEntered

    private void payNowBtn3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_payNowBtn3KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_payNowBtn3KeyPressed

    private void payNowBtn3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_payNowBtn3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_payNowBtn3ActionPerformed

    private void payNowBtn3MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_payNowBtn3MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_payNowBtn3MouseExited

    private void payNowBtn3MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_payNowBtn3MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_payNowBtn3MouseEntered

    private void contributionLeftBtn2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_contributionLeftBtn2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_contributionLeftBtn2KeyPressed

    private void contributionLeftBtn2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_contributionLeftBtn2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_contributionLeftBtn2ActionPerformed

    private void contributionLeftBtn2MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_contributionLeftBtn2MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_contributionLeftBtn2MouseExited

    private void contributionLeftBtn2MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_contributionLeftBtn2MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_contributionLeftBtn2MouseEntered

    private void payNowBtn2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_payNowBtn2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_payNowBtn2KeyPressed

    private void payNowBtn2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_payNowBtn2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_payNowBtn2ActionPerformed

    private void payNowBtn2MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_payNowBtn2MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_payNowBtn2MouseExited

    private void payNowBtn2MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_payNowBtn2MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_payNowBtn2MouseEntered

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

    private void closeMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_closeMouseEntered
        close.setForeground(new Color(255,102,102));
    }//GEN-LAST:event_closeMouseEntered

    private void closeMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_closeMouseExited
        close.setForeground(new Color(0,0,0));
    }//GEN-LAST:event_closeMouseExited

    private void minimizeMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_minimizeMouseClicked
        this.setState(JFrame.ICONIFIED);
    }//GEN-LAST:event_minimizeMouseClicked

    private void minimizeMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_minimizeMouseEntered
        minimize.setForeground(new Color(200, 200, 200));
    }//GEN-LAST:event_minimizeMouseEntered

    private void minimizeMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_minimizeMouseExited
        minimize.setForeground(new Color(0, 0, 0));
    }//GEN-LAST:event_minimizeMouseExited

    private void backMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_backMouseClicked
        C_Home home = new C_Home(loggedInClientId);
        home.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_backMouseClicked

    private void backMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_backMouseEntered
        back.setForeground(new Color(200, 200, 200));
    }//GEN-LAST:event_backMouseEntered

    private void backMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_backMouseExited
        back.setForeground(new Color(0, 0, 0));
    }//GEN-LAST:event_backMouseExited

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
            java.util.logging.Logger.getLogger(C_MyPaluwagan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(C_MyPaluwagan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(C_MyPaluwagan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(C_MyPaluwagan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new C_MyPaluwagan().setVisible(true);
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
    private javax.swing.JLabel back;
    private javax.swing.JButton browsePaluwaganBtn;
    private javax.swing.JLabel chosenSlotDisplay1;
    private javax.swing.JLabel chosenSlotDisplay2;
    private javax.swing.JLabel chosenSlotDisplay3;
    private javax.swing.JLabel chosenSlotDisplay4;
    private javax.swing.JLabel chosenSlotDisplay5;
    private javax.swing.JLabel chosenSlotDisplay6;
    private javax.swing.JLabel close;
    private javax.swing.JButton contributionLeftBtn1;
    private javax.swing.JButton contributionLeftBtn2;
    private javax.swing.JButton contributionLeftBtn3;
    private javax.swing.JButton contributionLeftBtn4;
    private javax.swing.JButton contributionLeftBtn5;
    private javax.swing.JButton contributionLeftBtn6;
    private javax.swing.JButton homeBtn;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel58;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JLabel minimize;
    private javax.swing.JButton myPaluwaganBtn;
    private javax.swing.JButton myProfileBtn;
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
    private javax.swing.JLabel paluwaganIdTitle3;
    private javax.swing.JLabel paluwaganIdTitle4;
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
    private javax.swing.JScrollPane paluwaganScroll;
    private javax.swing.JButton payNowBtn1;
    private javax.swing.JButton payNowBtn2;
    private javax.swing.JButton payNowBtn3;
    private javax.swing.JButton payNowBtn4;
    private javax.swing.JButton payNowBtn5;
    private javax.swing.JButton payNowBtn6;
    private javax.swing.JPanel sidePanel;
    private javax.swing.JLabel signOut1;
    // End of variables declaration//GEN-END:variables
}
