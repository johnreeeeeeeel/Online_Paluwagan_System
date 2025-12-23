package com.febyj.onlinepaluwagansystem.Client;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.logging.*;
import javax.swing.*;

public final class C_BrowsePaluwagan extends javax.swing.JFrame {

    private JPanel[] paluwaganDisplayPanels;
    private Connection connection;
    private int loggedInClientId;
    
    private JButton[] allChooseSlotButtons;
    private JButton[] allViewSlotsButtons;
    private JButton[] allContributionScheduleButtons;
    private JButton[] allPayoutScheduleButtons;
    
    private JLabel[] allNameLabels;
    private JLabel[] allIdLabels;
    private JLabel[] allContributionAmountLabels;
    private JLabel[] allContributionFrequencyLabels;
    private JLabel[] allNumberOfSlotsLabels;
    private JLabel[] allPayoutAmountLabels;
    private JTextArea[] allMessageAreas;
    private JTextArea[] allRulesAndRegulationAreas;

    public C_BrowsePaluwagan(int clientId) {
        this.loggedInClientId = clientId;
        initComponents();
        Connect();
        initializePaluwaganDisplay();
        CustomizeFields();
        displayPaluwaganPlans();
        allBtnHoverEffect();
    }
    
    public C_BrowsePaluwagan() {
        initComponents();
        Connect();
        initializePaluwaganDisplay();
        CustomizeFields();
        displayPaluwaganPlans();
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
        for (int i = 1; i <= 6; i++) {
            customizeComponent(allContributionAmountLabels[i-1]);
            customizeComponent(allContributionFrequencyLabels[i-1]);
            customizeComponent(allNumberOfSlotsLabels[i-1]);
            customizeComponent(allPayoutAmountLabels[i-1]);
            customizeComponent(allMessageAreas[i-1]);
            customizeComponent(allRulesAndRegulationAreas[i-1]);
        }
    }
    
    private void allBtnHoverEffect() {
        contributionScheduleBtnHoverEffect();
        viewSlotsBtnHoverEffect();
        payoutScheduleBtnHoverEffect();
        clooseSlotBtnHoverEffect();
    }

    private void contributionScheduleBtnHoverEffect() {
        contributionScheduleBtnListener(allContributionScheduleButtons);
    }

    private void contributionScheduleBtnListener(JButton[] buttons) {
        for (JButton contributionScheduleBtn : buttons) {
            contributionScheduleBtn.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    contributionScheduleBtn.setBackground(new Color(88, 174, 88));
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    contributionScheduleBtn.setBackground(new Color(118,204,118));
                }
            });
        }
    }

    private void viewSlotsBtnHoverEffect() {
        viewSlotsBtnListener(allViewSlotsButtons);
    }
    
    private void viewSlotsBtnListener(JButton[] buttons) {
        for (JButton viewSlotsBtn : buttons) {
            viewSlotsBtn.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    viewSlotsBtn.setBackground(new Color(88, 174, 88));
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    viewSlotsBtn.setBackground(new Color(118,204,118));
                }
            });
        }
    }

    private void payoutScheduleBtnHoverEffect() {
        payoutScheduleBtnListener(allPayoutScheduleButtons);
    }

    private void payoutScheduleBtnListener(JButton[] buttons) {
        for (JButton payoutScheduleBtn : buttons) {
            payoutScheduleBtn.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    payoutScheduleBtn.setBackground(new Color(72, 72, 225));
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    payoutScheduleBtn.setBackground(new Color(102,102,255));
                }
            });
        }
    }

    private void clooseSlotBtnHoverEffect() {
        clooseSlotBtnListener(allChooseSlotButtons); 
    }

    private void clooseSlotBtnListener(JButton[] buttons) {
        for (JButton clooseSlotBtn : buttons) {
            clooseSlotBtn.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    clooseSlotBtn.setBackground(new Color(72, 72, 225));
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    clooseSlotBtn.setBackground(new Color(102,102,255));
                }
            });
        }
    }

    private void initializePaluwaganDisplay() {
        paluwaganDisplayPanels = new JPanel[]{
            paluwagan1, paluwagan2, paluwagan3, paluwagan4, paluwagan5, paluwagan6
        };

        allNameLabels = new JLabel[]{
            paluwaganNameDisplay1, paluwaganNameDisplay2, paluwaganNameDisplay3, paluwaganNameDisplay4, paluwaganNameDisplay5, paluwaganNameDisplay6
        };

        allIdLabels = new JLabel[]{
            paluwaganIdDisplay1, paluwaganIdDisplay2, paluwaganIdDisplay3, paluwaganIdDisplay4, paluwaganIdDisplay5, paluwaganIdDisplay6
        };

        allContributionAmountLabels = new JLabel[]{
            contributionAmountDisplay1, contributionAmountDisplay2, contributionAmountDisplay3, contributionAmountDisplay4, contributionAmountDisplay5, contributionAmountDisplay6
        };

        allContributionFrequencyLabels = new JLabel[]{
            contributionFrequencyDisplay1, contributionFrequencyDisplay2, contributionFrequencyDisplay3, contributionFrequencyDisplay4, contributionFrequencyDisplay5, contributionFrequencyDisplay6
        };

        allNumberOfSlotsLabels = new JLabel[]{
            numberOfSlotsDisplay1, numberOfSlotsDisplay2, numberOfSlotsDisplay3, numberOfSlotsDisplay4, numberOfSlotsDisplay5, numberOfSlotsDisplay6
        };

        allPayoutAmountLabels = new JLabel[]{
            payoutAmountDisplay1, payoutAmountDisplay2, payoutAmountDisplay3, payoutAmountDisplay4, payoutAmountDisplay5, payoutAmountDisplay6
        };

        allMessageAreas = new JTextArea[]{
            messageDisplay1, messageDisplay2, messageDisplay3, messageDisplay4, messageDisplay5, messageDisplay6
        };

        allRulesAndRegulationAreas = new JTextArea[]{
            rulesAndRegulationDisplay1, rulesAndRegulationDisplay2, rulesAndRegulationDisplay3, rulesAndRegulationDisplay4, rulesAndRegulationDisplay5, rulesAndRegulationDisplay6
        };

        allViewSlotsButtons = new JButton[]{
            viewSlots1, viewSlots2, viewSlots3, viewSlots4, viewSlots5, viewSlots6
        };

        allChooseSlotButtons = new JButton[]{
            clooseSlot1, clooseSlot2, clooseSlot3, clooseSlot4, clooseSlot5, clooseSlot6
        };

        allContributionScheduleButtons = new JButton[]{
            contributionScheduleBtn1, contributionScheduleBtn2, contributionScheduleBtn3, contributionScheduleBtn4, contributionScheduleBtn5, contributionScheduleBtn6
        };

        allPayoutScheduleButtons = new JButton[]{
            payoutScheduleBtn1, payoutScheduleBtn2, payoutScheduleBtn3, payoutScheduleBtn4, payoutScheduleBtn5, payoutScheduleBtn6
        };

        // Initialize all panels as visible with placeholders
        for (int i = 0; i < paluwaganDisplayPanels.length; i++) {
            setPanelToPlaceholder(i);
            if (paluwaganDisplayPanels[i] != null) {
                paluwaganDisplayPanels[i].setVisible(true);
            }
        }

        for (JTextArea messageArea : allMessageAreas) {
            if (messageArea != null) {
                messageArea.setEditable(false);
                messageArea.setLineWrap(true);
                messageArea.setWrapStyleWord(true);
            }
        }
        for (JTextArea rulesArea : allRulesAndRegulationAreas) {
            if (rulesArea != null) {
                rulesArea.setEditable(false);
                rulesArea.setLineWrap(true);
                rulesArea.setWrapStyleWord(true);
            }
        }
    }

    private void setPanelToPlaceholder(int index) {
        if (index >= paluwaganDisplayPanels.length || paluwaganDisplayPanels[index] == null) {
            return;
        }

        // SET LABELS TO "N/A"
        allNameLabels[index].setText("N/A");
        allIdLabels[index].setText("N/A");
        allContributionAmountLabels[index].setText("N/A");
        allContributionFrequencyLabels[index].setText("N/A");
        allNumberOfSlotsLabels[index].setText("N/A");
        allPayoutAmountLabels[index].setText("N/A");

        allMessageAreas[index].setText("N/A");
        allRulesAndRegulationAreas[index].setText("N/A");

        // REMOVE ACTION LISTENERS 
        removeAllActionListeners(allChooseSlotButtons, index);
        removeAllActionListeners(allViewSlotsButtons, index);
        removeAllActionListeners(allContributionScheduleButtons, index);
        removeAllActionListeners(allPayoutScheduleButtons, index);
    }

    private void removeAllActionListeners(JButton[] buttons, int index) {
        if (index >= 0 && index < buttons.length && buttons[index] != null) {
            ActionListener[] listeners = buttons[index].getActionListeners();
            for (ActionListener al : listeners) {
                buttons[index].removeActionListener(al);
            }
        }
    }

    private void displayPaluwaganPlans() {
        if (connection == null) {
            JOptionPane.showMessageDialog(this, "Database connection is not established.", "Connection Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String selectQuery = "SELECT plan_id, plan_name, contribution_amount, contribution_frequency, number_of_slots, `1st_contribution`, `2nd_contribution`, `3rd_contribution`, `4th_contribution`, `5th_contribution`, `6th_contribution`, `7th_contribution`, `8th_contribution`, `9th_contribution`, `10th_contribution`, `11th_contribution`, `12th_contribution`, payout_amount, payout_slot_1, payout_slot_2, payout_slot_3, payout_slot_4, payout_slot_5, payout_slot_6, payout_slot_7, payout_slot_8, payout_slot_9, payout_slot_10, payout_slot_11, payout_slot_12, bdo_account_name, bdo_account_number, bpi_account_name, bpi_account_number, landbank_account_name, landbank_account_number, gcash_account_name, gcash_account_number, maya_account_name, maya_account_number, message, rules_and_regulation FROM paluwagan_plan";

        try (PreparedStatement pstmt = connection.prepareStatement(selectQuery);
             ResultSet rs = pstmt.executeQuery()) {

            // MAKE PANELS AS PLACEHOLDER FOR PLANS
            for (int i = 0; i < paluwaganDisplayPanels.length; i++) {
                setPanelToPlaceholder(i);
                paluwaganDisplayPanels[i].setVisible(true);
            }

            // POPULATE PANELS WITH PLAN DATA
            int panelIndex = 0;
            while (rs.next() && panelIndex < paluwaganDisplayPanels.length) {
                int planId = rs.getInt("plan_id");
                int numberOfSlots = rs.getInt("number_of_slots");
                JPanel currentPanel = paluwaganDisplayPanels[panelIndex];
                JLabel currentNameLabel = allNameLabels[panelIndex];
                JLabel currentIdLabel = allIdLabels[panelIndex];
                JLabel currentContributionAmountLabel = allContributionAmountLabels[panelIndex];
                JLabel currentContributionFrequencyLabel = allContributionFrequencyLabels[panelIndex];
                JLabel currentNumberOfSlotsLabel = allNumberOfSlotsLabels[panelIndex];
                JLabel currentPayoutAmountLabel = allPayoutAmountLabels[panelIndex];
                JTextArea currentMessageArea = allMessageAreas[panelIndex];
                JTextArea currentRulesAndRegulationArea = allRulesAndRegulationAreas[panelIndex];
                JButton chooseButton = allChooseSlotButtons[panelIndex];
                JButton viewSlotsButton = allViewSlotsButtons[panelIndex];
                JButton contributionScheduleButton = allContributionScheduleButtons[panelIndex];
                JButton payoutScheduleButton = allPayoutScheduleButtons[panelIndex];

                if (currentPanel == null) {
                    System.out.println("Warning: Panel at index " + panelIndex + " is null");
                    panelIndex++;
                    continue;
                }

                // POPULATE FIELDS
                currentNameLabel.setText(rs.getString("plan_name"));
                currentIdLabel.setText(String.valueOf(planId));
                currentContributionAmountLabel.setText(rs.getString("contribution_amount"));
                currentContributionFrequencyLabel.setText(rs.getString("contribution_frequency"));
                currentNumberOfSlotsLabel.setText(String.valueOf(numberOfSlots));
                currentPayoutAmountLabel.setText(rs.getString("payout_amount"));
                currentMessageArea.setText(rs.getString("message"));
                currentRulesAndRegulationArea.setText(rs.getString("rules_and_regulation"));

                currentPanel.setVisible(true);

                // ENABLE ALL BUTTONS
                if (chooseButton != null) {
                    final int currentPlanId = planId;
                    final int currentNumberOfSlots = numberOfSlots;
                    chooseButton.setEnabled(true);
                    chooseButton.addActionListener(e -> showChooseSlotDialog(currentPlanId, currentNumberOfSlots));
                } else {
                    System.out.println("Warning: Choose Slot button at index " + panelIndex + " is null");
                }

                if (viewSlotsButton != null) {
                    final int currentPlanIdForView = planId;
                    final int totalSlotsForView = numberOfSlots;
                    viewSlotsButton.setEnabled(true);
                    viewSlotsButton.addActionListener(e -> {
                        String[] slotStatus = getSlotStatus(currentPlanIdForView, totalSlotsForView);
                        if (!slotStatus[0].startsWith("Error")) {
                            showSlotStatus(currentPlanIdForView, slotStatus, totalSlotsForView);
                        }
                    });
                } else {
                    System.out.println("Warning: View Slots button at index " + panelIndex + " is null");
                }

                if (contributionScheduleButton != null) {
                    final int currentPlanId = planId;
                    contributionScheduleButton.setEnabled(true);
                    contributionScheduleButton.addActionListener(e -> displayContributionSchedule(currentPlanId));
                } else {
                    System.out.println("Warning: Contribution Schedule Button at index " + panelIndex + " is null");
                }

                if (payoutScheduleButton != null) {
                    final int currentPlanId = planId;
                    payoutScheduleButton.setEnabled(true);
                    payoutScheduleButton.addActionListener(e -> displayPayoutSchedule(currentPlanId));
                } else {
                    System.out.println("Warning: Payout Schedule Button at index " + panelIndex + " is null");
                }

                panelIndex++;
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error retrieving paluwagan plans: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearPaluwaganPanel(int panelIndex) {
        if (panelIndex >= 0 && panelIndex < allNameLabels.length) {
            allNameLabels[panelIndex].setText("");
            allIdLabels[panelIndex].setText("");
            allContributionAmountLabels[panelIndex].setText("");
            allContributionFrequencyLabels[panelIndex].setText("");
            allNumberOfSlotsLabels[panelIndex].setText("");
            allPayoutAmountLabels[panelIndex].setText("");
            allMessageAreas[panelIndex].setText("");
            allRulesAndRegulationAreas[panelIndex].setText("");
        }
    }

    private String[] getSlotStatus(int planId, int numberOfSlots) {
        String[] slotInfo = new String[numberOfSlots];
        for (int i = 0; i < numberOfSlots; i++) {
            slotInfo[i] = "Available";
        }

        String activeQuery = "SELECT chosen_slot, client_username FROM paluwagan_active WHERE paluwagan_id = ? ORDER BY chosen_slot";
        try (PreparedStatement activeStmt = connection.prepareStatement(activeQuery)) {
            activeStmt.setInt(1, planId);
            ResultSet activeRs = activeStmt.executeQuery();
            while (activeRs.next()) {
                int slot = activeRs.getInt("chosen_slot");
                String username = activeRs.getString("client_username");
                if (slot >= 1 && slot <= numberOfSlots) {
                    slotInfo[slot - 1] = String.format("Occupied By %s", username);
                }
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error retrieving slot occupancy: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            return new String[]{"Error: Unable to retrieve slot status."};
        }

        return slotInfo;
    }

    private void showSlotStatus(int planId, String[] slotStatus, int numberOfSlots) {
        new C_SlotStatusPopup(this, slotStatus, planId, numberOfSlots);
    }

    private void showChooseSlotDialog(int planId, int numberOfSlots) {
        if (connection == null) {
            JOptionPane.showMessageDialog(this, "Database connection is not established.", "Connection Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        java.util.List<Integer> occupiedSlotsList = new java.util.ArrayList<>();
        String occupiedQuery = "SELECT chosen_slot FROM paluwagan_active WHERE paluwagan_id = ?";
        try (PreparedStatement occupiedStmt = connection.prepareStatement(occupiedQuery)) {
            occupiedStmt.setInt(1, planId);
            ResultSet occupiedRs = occupiedStmt.executeQuery();
            while (occupiedRs.next()) {
                occupiedSlotsList.add(occupiedRs.getInt("chosen_slot"));
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error retrieving occupied slots: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        java.util.List<String> slotDisplayList = new java.util.ArrayList<>();
        for (int i = 1; i <= numberOfSlots; i++) {
            String slotDisplay;
            if (occupiedSlotsList.contains(i)) {
                slotDisplay = i + " [Occupied]";
            } else {
                slotDisplay = String.valueOf(i);
            }
            slotDisplayList.add(slotDisplay);
        }

        String[] allSlotsDisplay = slotDisplayList.toArray(new String[0]);
        new C_ChooseSlotPopup(this, allSlotsDisplay, planId, numberOfSlots);
    } 

    public void joinPaluwagan(int planId, int chosenSlot) {
        if (connection == null) {
            JOptionPane.showMessageDialog(this, "Database connection is not established.", "Connection Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            connection.setAutoCommit(false);

            // IF CLIENT ALREADY JOINED
            String checkExistingQuery = "SELECT 1 FROM paluwagan_active WHERE client_id = ? AND paluwagan_id = ?";
            try (PreparedStatement checkStmt = connection.prepareStatement(checkExistingQuery)) {
                checkStmt.setInt(1, loggedInClientId);
                checkStmt.setInt(2, planId);
                ResultSet existingRs = checkStmt.executeQuery();
                if (existingRs.next()) {
                    String message =
                        """
                        <html>
                            <div style='font-family: "Segoe UI", sans-serif;'>
                                <h2 style='color: orange; margin-top: -50px;'>Already Joined</h2>
                                <p style='font-weight: normal;'>
                                    You have already joined this Paluwagan.
                                </p>
                            </div>
                        </html>
                        """;

                    JOptionPane.showMessageDialog(
                        this,
                        message,
                        "Already Joined",
                        JOptionPane.WARNING_MESSAGE
                    );

                    connection.rollback();
                    connection.setAutoCommit(true);
                    return;
                }
            }

            // IF SLOT IS TAKEN
            String checkSlotTakenQuery = "SELECT 1 FROM paluwagan_active WHERE paluwagan_id = ? AND chosen_slot = ?";
            try (PreparedStatement slotTakenStmt = connection.prepareStatement(checkSlotTakenQuery)) {
                slotTakenStmt.setInt(1, planId);
                slotTakenStmt.setInt(2, chosenSlot);
                ResultSet slotTakenRs = slotTakenStmt.executeQuery();
                if (slotTakenRs.next()) {
                    String message =
                        """
                        <html>
                            <div style='font-family: "Segoe UI", sans-serif;'>
                                <h2 style='color: orange; margin-top: -50px;'>Slot Taken</h2>
                                <p style='font-weight: normal;'>
                                    The chosen slot is already taken. Please choose another slot.
                                </p>
                            </div>
                        </html>
                        """;

                    JOptionPane.showMessageDialog(
                        this,
                        message,
                        "Slot Taken",
                        JOptionPane.WARNING_MESSAGE
                    );

                    connection.rollback();
                    connection.setAutoCommit(true);
                    showChooseSlotDialog(planId, getNumberOfSlots(planId));
                    return;
                }
            }

            String getPaluwaganInfoQuery = "SELECT plan_name, payout_slot_" + chosenSlot + ", number_of_slots " +
                                          "FROM paluwagan_plan WHERE plan_id = ?";
            String paluwaganName = "";
            Date payoutDate = null;
            int numberOfSlots = 0;
            try (PreparedStatement infoStmt = connection.prepareStatement(getPaluwaganInfoQuery)) {
                infoStmt.setInt(1, planId);
                ResultSet infoRs = infoStmt.executeQuery();
                if (infoRs.next()) {
                    paluwaganName = infoRs.getString("plan_name");
                    Timestamp payoutTimestamp = infoRs.getTimestamp("payout_slot_" + chosenSlot);
                    if (payoutTimestamp != null) {
                        payoutDate = new Date(payoutTimestamp.getTime());
                    }
                    numberOfSlots = infoRs.getInt("number_of_slots");
                    Logger.getLogger(C_BrowsePaluwagan.class.getName()).log(Level.INFO, 
                        "Fetched numberOfSlots={0} for planId={1}", new Object[]{numberOfSlots, planId});
                } else {
                    JOptionPane.showMessageDialog(this, "Plan ID " + planId + " not found.", "Error", JOptionPane.ERROR_MESSAGE);
                    connection.rollback();
                    connection.setAutoCommit(true);
                    return;
                }
            }

            if (numberOfSlots <= 0) {
                JOptionPane.showMessageDialog(this, "Invalid number of slots for Plan ID " + planId + ".",  "Error", JOptionPane.ERROR_MESSAGE);
                connection.rollback();
                connection.setAutoCommit(true);
                return;
            }

            String getClientInfoQuery = "SELECT username, gcash_number FROM clients WHERE id = ?";
            String clientUsername = null;
            String clientGcashNumber = null;
            try (PreparedStatement clientStmt = connection.prepareStatement(getClientInfoQuery)) {
                clientStmt.setInt(1, loggedInClientId);
                ResultSet clientRs = clientStmt.executeQuery();
                if (clientRs.next()) {
                    clientUsername = clientRs.getString("username");
                    clientGcashNumber = clientRs.getString("gcash_number");
                } else {
                    JOptionPane.showMessageDialog(this, "Error retrieving client information.",  "Database Error", JOptionPane.ERROR_MESSAGE);
                    connection.rollback();
                    connection.setAutoCommit(true);
                    return;
                }
            }

            if (clientUsername != null && clientGcashNumber != null) {
                String insertActiveQuery = "INSERT INTO paluwagan_active (client_id, client_username, gcash_number, paluwagan_id, paluwagan_name, chosen_slot, payout_date, join_date, status, contributions_left) VALUES (?, ?, ?, ?, ?, ?, ?, NOW(), ?, ?)";

                try (PreparedStatement insertStmt = connection.prepareStatement(insertActiveQuery)) {
                    insertStmt.setInt(1, loggedInClientId);
                    insertStmt.setString(2, clientUsername);
                    insertStmt.setString(3, clientGcashNumber);
                    insertStmt.setInt(4, planId);
                    insertStmt.setString(5, paluwaganName);
                    insertStmt.setInt(6, chosenSlot);
                    insertStmt.setTimestamp(7, (payoutDate != null) ? new Timestamp(payoutDate.getTime()) : null);
                    insertStmt.setString(8, "not released");
                    insertStmt.setInt(9, numberOfSlots);
                    int rowsAffected = insertStmt.executeUpdate();
                }

                connection.commit();
                
                SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
                String payoutDateString = (payoutDate != null) ? dateFormat.format(payoutDate) : "Not Set";

                String message =
                    """
                    <html>
                        <div style='font-family: "Segoe UI", sans-serif;'>
                            <h2 style='color: green; margin-top: -50px;'>Joined Successfully!</h2>
                            <p style='font-weight: normal;'>
                                You have successfully joined the <b>%s</b> Paluwagan in slot <b>#%d</b>!<br>
                                <br><b>Payout Date:</b> %s<br>
                                <b>Contributions Left:</b> %d
                            </p>
                        </div>
                    </html>
                    """.formatted(paluwaganName, chosenSlot, payoutDateString, numberOfSlots);

                JOptionPane.showMessageDialog(
                    this,
                    message,
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
                );

                connection.setAutoCommit(true);
                displayPaluwaganPlans();
                
            } else {
                JOptionPane.showMessageDialog(this, "Error retrieving client information (username or Gcash number).", "Database Error", JOptionPane.ERROR_MESSAGE);
                connection.rollback();
                connection.setAutoCommit(true);
            }
        } catch (SQLException ex) {
            try {
                connection.rollback();
                connection.setAutoCommit(true);
            } catch (SQLException rollbackEx) {
                rollbackEx.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error rolling back transaction: " + rollbackEx.getMessage(), 
                    "Database Error", JOptionPane.ERROR_MESSAGE);
            }
            JOptionPane.showMessageDialog(this, "Error joining Paluwagan: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private int getNumberOfSlots(int planId) {
        int numberOfSlots = 0;
        String query = "SELECT number_of_slots FROM paluwagan_plan WHERE plan_id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(query)) {
            pstmt.setInt(1, planId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                numberOfSlots = rs.getInt("number_of_slots");
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error retrieving number of slots: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
        return numberOfSlots;
    }
    
    private void displayContributionSchedule(int planId) {
        if (connection == null) {
            JOptionPane.showMessageDialog(this, "Database connection is not established.", "Connection Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String selectQuery = "SELECT 1st_contribution, 2nd_contribution, 3rd_contribution, 4th_contribution, 5th_contribution, 6th_contribution, 7th_contribution, 8th_contribution, 9th_contribution, 10th_contribution, 11th_contribution, 12th_contribution FROM paluwagan_plan WHERE plan_id = ?";

        try (PreparedStatement pstmt = connection.prepareStatement(selectQuery)) {
            pstmt.setInt(1, planId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                String[] contributionSchedule = new String[12];
                for (int i = 1; i <= 12; i++) {
                    String contribution = rs.getString(i);
                    contributionSchedule[i - 1] = contribution != null && !contribution.isEmpty() ? contribution : "Not Set";
                }
                new C_ContributionSchedulePopup(this, contributionSchedule, planId);
            } else {
                JOptionPane.showMessageDialog(this, "Paluwagan plan not found.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error retrieving contribution schedule: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void displayPayoutSchedule(int planId) {
        if (connection == null) {
            JOptionPane.showMessageDialog(this, "Database connection is not established.", "Connection Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String selectQuery = "SELECT payout_slot_1, payout_slot_2, payout_slot_3, payout_slot_4, payout_slot_5, payout_slot_6, payout_slot_7, payout_slot_8, payout_slot_9, payout_slot_10, payout_slot_11, payout_slot_12 FROM paluwagan_plan WHERE plan_id = ?";

        try (PreparedStatement pstmt = connection.prepareStatement(selectQuery)) {
            pstmt.setInt(1, planId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
                String[] payoutSchedule = new String[12];
                for (int i = 1; i <= 12; i++) {
                    Timestamp payoutDate = rs.getTimestamp(i);
                    payoutSchedule[i - 1] = payoutDate != null ? dateFormat.format(payoutDate) : "Not Set";
                }
                new C_PayoutSchedulePopup(this, payoutSchedule, planId);
            } else {
                JOptionPane.showMessageDialog(this, "Paluwagan plan not found.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error retrieving payout schedule: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        maiPanel = new javax.swing.JPanel();
        sidePanel = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel57 = new javax.swing.JLabel();
        myProfileBtn = new javax.swing.JButton();
        browsePaluwaganBtn = new javax.swing.JButton();
        myPaluwaganBtn = new javax.swing.JButton();
        signOut1 = new javax.swing.JLabel();
        homeBtn = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        back = new javax.swing.JLabel();
        minimize = new javax.swing.JLabel();
        close = new javax.swing.JLabel();
        paluwaganScroll = new javax.swing.JScrollPane();
        paluwaganLists = new javax.swing.JPanel();
        paluwagan1 = new javax.swing.JPanel();
        paluwaganNameDisplay1 = new javax.swing.JLabel();
        viewSlots1 = new javax.swing.JButton();
        clooseSlot1 = new javax.swing.JButton();
        paluwaganIdDisplay1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        contributionScheduleBtn1 = new javax.swing.JButton();
        payoutScheduleBtn1 = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        jLabel11 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        contributionAmountDisplay1 = new javax.swing.JLabel();
        contributionFrequencyDisplay1 = new javax.swing.JLabel();
        payoutAmountDisplay1 = new javax.swing.JLabel();
        numberOfSlotsDisplay1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        messageDisplay1 = new javax.swing.JTextArea();
        jScrollPane2 = new javax.swing.JScrollPane();
        rulesAndRegulationDisplay1 = new javax.swing.JTextArea();
        paluwagan2 = new javax.swing.JPanel();
        paluwaganNameDisplay2 = new javax.swing.JLabel();
        viewSlots2 = new javax.swing.JButton();
        clooseSlot2 = new javax.swing.JButton();
        paluwaganIdDisplay2 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jPanel8 = new javax.swing.JPanel();
        contributionScheduleBtn2 = new javax.swing.JButton();
        payoutScheduleBtn2 = new javax.swing.JButton();
        jLabel18 = new javax.swing.JLabel();
        jPanel9 = new javax.swing.JPanel();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        contributionAmountDisplay2 = new javax.swing.JLabel();
        contributionFrequencyDisplay2 = new javax.swing.JLabel();
        payoutAmountDisplay2 = new javax.swing.JLabel();
        numberOfSlotsDisplay2 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        messageDisplay2 = new javax.swing.JTextArea();
        jScrollPane4 = new javax.swing.JScrollPane();
        rulesAndRegulationDisplay2 = new javax.swing.JTextArea();
        paluwagan3 = new javax.swing.JPanel();
        paluwaganNameDisplay3 = new javax.swing.JLabel();
        viewSlots3 = new javax.swing.JButton();
        clooseSlot3 = new javax.swing.JButton();
        paluwaganIdDisplay3 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jLabel22 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        jPanel10 = new javax.swing.JPanel();
        contributionScheduleBtn3 = new javax.swing.JButton();
        payoutScheduleBtn3 = new javax.swing.JButton();
        jLabel27 = new javax.swing.JLabel();
        jPanel11 = new javax.swing.JPanel();
        jLabel28 = new javax.swing.JLabel();
        jLabel29 = new javax.swing.JLabel();
        contributionAmountDisplay3 = new javax.swing.JLabel();
        contributionFrequencyDisplay3 = new javax.swing.JLabel();
        payoutAmountDisplay3 = new javax.swing.JLabel();
        numberOfSlotsDisplay3 = new javax.swing.JLabel();
        jScrollPane5 = new javax.swing.JScrollPane();
        messageDisplay3 = new javax.swing.JTextArea();
        jScrollPane6 = new javax.swing.JScrollPane();
        rulesAndRegulationDisplay3 = new javax.swing.JTextArea();
        paluwagan4 = new javax.swing.JPanel();
        paluwaganNameDisplay4 = new javax.swing.JLabel();
        viewSlots4 = new javax.swing.JButton();
        clooseSlot4 = new javax.swing.JButton();
        paluwaganIdDisplay4 = new javax.swing.JLabel();
        jLabel30 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jLabel31 = new javax.swing.JLabel();
        jLabel32 = new javax.swing.JLabel();
        jLabel33 = new javax.swing.JLabel();
        jLabel34 = new javax.swing.JLabel();
        jLabel35 = new javax.swing.JLabel();
        jPanel12 = new javax.swing.JPanel();
        contributionScheduleBtn4 = new javax.swing.JButton();
        payoutScheduleBtn4 = new javax.swing.JButton();
        jLabel36 = new javax.swing.JLabel();
        jPanel13 = new javax.swing.JPanel();
        jLabel37 = new javax.swing.JLabel();
        jLabel38 = new javax.swing.JLabel();
        contributionAmountDisplay4 = new javax.swing.JLabel();
        contributionFrequencyDisplay4 = new javax.swing.JLabel();
        payoutAmountDisplay4 = new javax.swing.JLabel();
        numberOfSlotsDisplay4 = new javax.swing.JLabel();
        jScrollPane7 = new javax.swing.JScrollPane();
        messageDisplay4 = new javax.swing.JTextArea();
        jScrollPane8 = new javax.swing.JScrollPane();
        rulesAndRegulationDisplay4 = new javax.swing.JTextArea();
        paluwagan5 = new javax.swing.JPanel();
        paluwaganNameDisplay5 = new javax.swing.JLabel();
        viewSlots5 = new javax.swing.JButton();
        clooseSlot5 = new javax.swing.JButton();
        paluwaganIdDisplay5 = new javax.swing.JLabel();
        jLabel39 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        jLabel40 = new javax.swing.JLabel();
        jLabel41 = new javax.swing.JLabel();
        jLabel42 = new javax.swing.JLabel();
        jLabel43 = new javax.swing.JLabel();
        jLabel44 = new javax.swing.JLabel();
        jPanel14 = new javax.swing.JPanel();
        contributionScheduleBtn5 = new javax.swing.JButton();
        payoutScheduleBtn5 = new javax.swing.JButton();
        jLabel45 = new javax.swing.JLabel();
        jPanel15 = new javax.swing.JPanel();
        jLabel46 = new javax.swing.JLabel();
        jLabel47 = new javax.swing.JLabel();
        contributionAmountDisplay5 = new javax.swing.JLabel();
        contributionFrequencyDisplay5 = new javax.swing.JLabel();
        payoutAmountDisplay5 = new javax.swing.JLabel();
        numberOfSlotsDisplay5 = new javax.swing.JLabel();
        jScrollPane9 = new javax.swing.JScrollPane();
        messageDisplay5 = new javax.swing.JTextArea();
        jScrollPane10 = new javax.swing.JScrollPane();
        rulesAndRegulationDisplay5 = new javax.swing.JTextArea();
        paluwagan6 = new javax.swing.JPanel();
        paluwaganNameDisplay6 = new javax.swing.JLabel();
        viewSlots6 = new javax.swing.JButton();
        clooseSlot6 = new javax.swing.JButton();
        paluwaganIdDisplay6 = new javax.swing.JLabel();
        jLabel48 = new javax.swing.JLabel();
        jPanel16 = new javax.swing.JPanel();
        jLabel49 = new javax.swing.JLabel();
        jLabel50 = new javax.swing.JLabel();
        jLabel51 = new javax.swing.JLabel();
        jLabel52 = new javax.swing.JLabel();
        jLabel53 = new javax.swing.JLabel();
        jPanel17 = new javax.swing.JPanel();
        contributionScheduleBtn6 = new javax.swing.JButton();
        payoutScheduleBtn6 = new javax.swing.JButton();
        jLabel54 = new javax.swing.JLabel();
        jPanel18 = new javax.swing.JPanel();
        jLabel55 = new javax.swing.JLabel();
        jLabel56 = new javax.swing.JLabel();
        contributionAmountDisplay6 = new javax.swing.JLabel();
        contributionFrequencyDisplay6 = new javax.swing.JLabel();
        payoutAmountDisplay6 = new javax.swing.JLabel();
        numberOfSlotsDisplay6 = new javax.swing.JLabel();
        jScrollPane11 = new javax.swing.JScrollPane();
        messageDisplay6 = new javax.swing.JTextArea();
        jScrollPane12 = new javax.swing.JScrollPane();
        rulesAndRegulationDisplay6 = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(900, 601));
        setUndecorated(true);
        setResizable(false);

        maiPanel.setMaximumSize(new java.awt.Dimension(900, 601));
        maiPanel.setMinimumSize(new java.awt.Dimension(900, 601));
        maiPanel.setPreferredSize(new java.awt.Dimension(900, 601));

        sidePanel.setBackground(new java.awt.Color(51, 51, 51));
        sidePanel.setMaximumSize(new java.awt.Dimension(255, 601));
        sidePanel.setMinimumSize(new java.awt.Dimension(255, 601));

        jLabel1.setFont(new java.awt.Font("Segoe UI Black", 0, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("CLIENT");

        jLabel57.setFont(new java.awt.Font("Segoe UI Black", 0, 36)); // NOI18N
        jLabel57.setForeground(new java.awt.Color(255, 255, 255));
        jLabel57.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel57.setText("Panel");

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
        browsePaluwaganBtn.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(118, 204, 118), 3));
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
                            .addComponent(jLabel57, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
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
                .addComponent(jLabel57, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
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

        jLabel3.setFont(new java.awt.Font("Segoe UI Black", 0, 36)); // NOI18N
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("Browse Plans");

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

        paluwaganScroll.setBorder(null);
        paluwaganScroll.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        paluwaganScroll.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);
        paluwaganScroll.setPreferredSize(new java.awt.Dimension(850, 1967));

        paluwagan1.setBackground(new java.awt.Color(255, 255, 255));
        paluwagan1.setMaximumSize(new java.awt.Dimension(711, 415));
        paluwagan1.setMinimumSize(new java.awt.Dimension(711, 415));
        paluwagan1.setPreferredSize(new java.awt.Dimension(711, 500));

        paluwaganNameDisplay1.setBackground(new java.awt.Color(204, 204, 204));
        paluwaganNameDisplay1.setFont(new java.awt.Font("Segoe UI Black", 1, 24)); // NOI18N
        paluwaganNameDisplay1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        paluwaganNameDisplay1.setText("null");
        paluwaganNameDisplay1.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        viewSlots1.setBackground(new java.awt.Color(118, 204, 118));
        viewSlots1.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        viewSlots1.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\viewIcon.png")); // NOI18N
        viewSlots1.setText("View Slots");
        viewSlots1.setBorder(null);
        viewSlots1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        viewSlots1.setFocusPainted(false);
        viewSlots1.setFocusable(false);
        viewSlots1.setIconTextGap(8);
        viewSlots1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                viewSlots1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                viewSlots1MouseExited(evt);
            }
        });
        viewSlots1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                viewSlots1ActionPerformed(evt);
            }
        });
        viewSlots1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                viewSlots1KeyPressed(evt);
            }
        });

        clooseSlot1.setBackground(new java.awt.Color(102, 102, 255));
        clooseSlot1.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        clooseSlot1.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\chooseSlotIcon.png")); // NOI18N
        clooseSlot1.setText("Choose Slot");
        clooseSlot1.setBorder(null);
        clooseSlot1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        clooseSlot1.setFocusPainted(false);
        clooseSlot1.setFocusable(false);
        clooseSlot1.setIconTextGap(8);
        clooseSlot1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                clooseSlot1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                clooseSlot1MouseExited(evt);
            }
        });
        clooseSlot1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clooseSlot1ActionPerformed(evt);
            }
        });
        clooseSlot1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                clooseSlot1KeyPressed(evt);
            }
        });

        paluwaganIdDisplay1.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdDisplay1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        paluwaganIdDisplay1.setText("null");

        jLabel2.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel2.setText("Plan Details");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 450, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 3, Short.MAX_VALUE)
        );

        jLabel5.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel5.setText("Contribution Amount");

        jLabel8.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel8.setText("Contribution Frequency");

        jLabel10.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel10.setText("Number of Slots");

        jLabel12.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel12.setText("Payout Amount");

        jLabel13.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel13.setText("Schedules");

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

        contributionScheduleBtn1.setBackground(new java.awt.Color(118, 204, 118));
        contributionScheduleBtn1.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        contributionScheduleBtn1.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\calendarIcon.png")); // NOI18N
        contributionScheduleBtn1.setText("Contribution Schedule");
        contributionScheduleBtn1.setBorder(null);
        contributionScheduleBtn1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        contributionScheduleBtn1.setFocusPainted(false);
        contributionScheduleBtn1.setFocusable(false);
        contributionScheduleBtn1.setIconTextGap(8);
        contributionScheduleBtn1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                contributionScheduleBtn1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                contributionScheduleBtn1MouseExited(evt);
            }
        });
        contributionScheduleBtn1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                contributionScheduleBtn1ActionPerformed(evt);
            }
        });

        payoutScheduleBtn1.setBackground(new java.awt.Color(102, 102, 255));
        payoutScheduleBtn1.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        payoutScheduleBtn1.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\calendarIcon.png")); // NOI18N
        payoutScheduleBtn1.setText("Payout Schedule");
        payoutScheduleBtn1.setBorder(null);
        payoutScheduleBtn1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        payoutScheduleBtn1.setFocusPainted(false);
        payoutScheduleBtn1.setFocusable(false);
        payoutScheduleBtn1.setIconTextGap(8);
        payoutScheduleBtn1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                payoutScheduleBtn1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                payoutScheduleBtn1MouseExited(evt);
            }
        });
        payoutScheduleBtn1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                payoutScheduleBtn1ActionPerformed(evt);
            }
        });

        jLabel6.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel6.setText("Remarks");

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

        jLabel11.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel11.setText("Message");

        jLabel14.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel14.setText("Rules & Regulation");

        contributionAmountDisplay1.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        contributionAmountDisplay1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        contributionFrequencyDisplay1.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        contributionFrequencyDisplay1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        payoutAmountDisplay1.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        payoutAmountDisplay1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        numberOfSlotsDisplay1.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        numberOfSlotsDisplay1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jScrollPane1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jScrollPane1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane1.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        messageDisplay1.setColumns(1);
        messageDisplay1.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        messageDisplay1.setLineWrap(true);
        messageDisplay1.setRows(5);
        messageDisplay1.setTabSize(1);
        jScrollPane1.setViewportView(messageDisplay1);

        jScrollPane2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jScrollPane2.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane2.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        rulesAndRegulationDisplay1.setColumns(1);
        rulesAndRegulationDisplay1.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        rulesAndRegulationDisplay1.setLineWrap(true);
        rulesAndRegulationDisplay1.setRows(5);
        rulesAndRegulationDisplay1.setTabSize(1);
        jScrollPane2.setViewportView(rulesAndRegulationDisplay1);

        javax.swing.GroupLayout paluwagan1Layout = new javax.swing.GroupLayout(paluwagan1);
        paluwagan1.setLayout(paluwagan1Layout);
        paluwagan1Layout.setHorizontalGroup(
            paluwagan1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paluwagan1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(paluwagan1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(numberOfSlotsDisplay1, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(paluwagan1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(paluwaganIdDisplay1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(paluwaganNameDisplay1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 450, Short.MAX_VALUE))
                    .addGroup(paluwagan1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(paluwagan1Layout.createSequentialGroup()
                            .addGroup(paluwagan1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(contributionAmountDisplay1, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGap(50, 50, 50)
                            .addGroup(paluwagan1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(paluwagan1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(payoutAmountDisplay1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(paluwagan1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                                    .addComponent(contributionFrequencyDisplay1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))))
                    .addGroup(paluwagan1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(jLabel6, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, paluwagan1Layout.createSequentialGroup()
                            .addComponent(contributionScheduleBtn1, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 50, Short.MAX_VALUE)
                            .addComponent(payoutScheduleBtn1, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addComponent(jLabel13, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jPanel6, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(paluwagan1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(paluwagan1Layout.createSequentialGroup()
                            .addGroup(paluwagan1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jScrollPane1)
                                .addComponent(jLabel11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(viewSlots1, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(paluwagan1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jLabel14, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(clooseSlot1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jScrollPane2)))
                        .addComponent(jPanel7, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        paluwagan1Layout.setVerticalGroup(
            paluwagan1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paluwagan1Layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(paluwaganNameDisplay1, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(paluwaganIdDisplay1, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(paluwagan1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(paluwagan1Layout.createSequentialGroup()
                        .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(contributionAmountDisplay1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(paluwagan1Layout.createSequentialGroup()
                        .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(contributionFrequencyDisplay1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(paluwagan1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(paluwagan1Layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(numberOfSlotsDisplay1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(paluwagan1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(payoutAmountDisplay1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(paluwagan1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(contributionScheduleBtn1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(payoutScheduleBtn1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(paluwagan1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(paluwagan1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(paluwagan1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(viewSlots1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(clooseSlot1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(47, Short.MAX_VALUE))
        );

        paluwagan2.setBackground(new java.awt.Color(255, 255, 255));
        paluwagan2.setMaximumSize(new java.awt.Dimension(711, 415));
        paluwagan2.setMinimumSize(new java.awt.Dimension(711, 415));
        paluwagan2.setPreferredSize(new java.awt.Dimension(711, 500));

        paluwaganNameDisplay2.setBackground(new java.awt.Color(204, 204, 204));
        paluwaganNameDisplay2.setFont(new java.awt.Font("Segoe UI Black", 1, 24)); // NOI18N
        paluwaganNameDisplay2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        paluwaganNameDisplay2.setText("null");
        paluwaganNameDisplay2.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        viewSlots2.setBackground(new java.awt.Color(118, 204, 118));
        viewSlots2.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        viewSlots2.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\viewIcon.png")); // NOI18N
        viewSlots2.setText("View Slots");
        viewSlots2.setBorder(null);
        viewSlots2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        viewSlots2.setFocusPainted(false);
        viewSlots2.setFocusable(false);
        viewSlots2.setIconTextGap(8);
        viewSlots2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                viewSlots2MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                viewSlots2MouseExited(evt);
            }
        });
        viewSlots2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                viewSlots2ActionPerformed(evt);
            }
        });
        viewSlots2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                viewSlots2KeyPressed(evt);
            }
        });

        clooseSlot2.setBackground(new java.awt.Color(102, 102, 255));
        clooseSlot2.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        clooseSlot2.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\chooseSlotIcon.png")); // NOI18N
        clooseSlot2.setText("Choose Slot");
        clooseSlot2.setBorder(null);
        clooseSlot2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        clooseSlot2.setFocusPainted(false);
        clooseSlot2.setFocusable(false);
        clooseSlot2.setIconTextGap(8);
        clooseSlot2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                clooseSlot2MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                clooseSlot2MouseExited(evt);
            }
        });
        clooseSlot2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clooseSlot2ActionPerformed(evt);
            }
        });
        clooseSlot2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                clooseSlot2KeyPressed(evt);
            }
        });

        paluwaganIdDisplay2.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdDisplay2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        paluwaganIdDisplay2.setText("null");

        jLabel4.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel4.setText("Plan Details");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 450, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 3, Short.MAX_VALUE)
        );

        jLabel7.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel7.setText("Contribution Amount");

        jLabel9.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel9.setText("Contribution Frequency");

        jLabel15.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel15.setText("Number of Slots");

        jLabel16.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel16.setText("Payout Amount");

        jLabel17.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel17.setText("Schedules");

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

        contributionScheduleBtn2.setBackground(new java.awt.Color(118, 204, 118));
        contributionScheduleBtn2.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        contributionScheduleBtn2.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\calendarIcon.png")); // NOI18N
        contributionScheduleBtn2.setText("Contribution Schedule");
        contributionScheduleBtn2.setBorder(null);
        contributionScheduleBtn2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        contributionScheduleBtn2.setFocusPainted(false);
        contributionScheduleBtn2.setFocusable(false);
        contributionScheduleBtn2.setIconTextGap(8);
        contributionScheduleBtn2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                contributionScheduleBtn2MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                contributionScheduleBtn2MouseExited(evt);
            }
        });
        contributionScheduleBtn2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                contributionScheduleBtn2ActionPerformed(evt);
            }
        });

        payoutScheduleBtn2.setBackground(new java.awt.Color(102, 102, 255));
        payoutScheduleBtn2.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        payoutScheduleBtn2.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\calendarIcon.png")); // NOI18N
        payoutScheduleBtn2.setText("Payout Schedule");
        payoutScheduleBtn2.setBorder(null);
        payoutScheduleBtn2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        payoutScheduleBtn2.setFocusPainted(false);
        payoutScheduleBtn2.setFocusable(false);
        payoutScheduleBtn2.setIconTextGap(8);
        payoutScheduleBtn2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                payoutScheduleBtn2MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                payoutScheduleBtn2MouseExited(evt);
            }
        });
        payoutScheduleBtn2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                payoutScheduleBtn2ActionPerformed(evt);
            }
        });

        jLabel18.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel18.setText("Remarks");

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

        jLabel19.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel19.setText("Message");

        jLabel20.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel20.setText("Rules & Regulation");

        contributionAmountDisplay2.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        contributionAmountDisplay2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        contributionFrequencyDisplay2.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        contributionFrequencyDisplay2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        payoutAmountDisplay2.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        payoutAmountDisplay2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        numberOfSlotsDisplay2.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        numberOfSlotsDisplay2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jScrollPane3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jScrollPane3.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane3.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        messageDisplay2.setColumns(1);
        messageDisplay2.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        messageDisplay2.setLineWrap(true);
        messageDisplay2.setRows(5);
        messageDisplay2.setTabSize(1);
        jScrollPane3.setViewportView(messageDisplay2);

        jScrollPane4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jScrollPane4.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane4.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        rulesAndRegulationDisplay2.setColumns(1);
        rulesAndRegulationDisplay2.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        rulesAndRegulationDisplay2.setLineWrap(true);
        rulesAndRegulationDisplay2.setRows(5);
        rulesAndRegulationDisplay2.setTabSize(1);
        jScrollPane4.setViewportView(rulesAndRegulationDisplay2);

        javax.swing.GroupLayout paluwagan2Layout = new javax.swing.GroupLayout(paluwagan2);
        paluwagan2.setLayout(paluwagan2Layout);
        paluwagan2Layout.setHorizontalGroup(
            paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paluwagan2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(numberOfSlotsDisplay2, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(paluwaganIdDisplay2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(paluwaganNameDisplay2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel4, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 450, Short.MAX_VALUE))
                    .addGroup(paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(paluwagan2Layout.createSequentialGroup()
                            .addGroup(paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(contributionAmountDisplay2, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel15, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGap(50, 50, 50)
                            .addGroup(paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(payoutAmountDisplay2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jLabel9, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                                    .addComponent(contributionFrequencyDisplay2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))))
                    .addGroup(paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(jLabel18, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, paluwagan2Layout.createSequentialGroup()
                            .addComponent(contributionScheduleBtn2, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 50, Short.MAX_VALUE)
                            .addComponent(payoutScheduleBtn2, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addComponent(jLabel17, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jPanel8, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(paluwagan2Layout.createSequentialGroup()
                            .addGroup(paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jScrollPane3)
                                .addComponent(jLabel19, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(viewSlots2, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jLabel20, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(clooseSlot2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jScrollPane4)))
                        .addComponent(jPanel9, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        paluwagan2Layout.setVerticalGroup(
            paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paluwagan2Layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(paluwaganNameDisplay2, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(paluwaganIdDisplay2, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(paluwagan2Layout.createSequentialGroup()
                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(contributionAmountDisplay2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(paluwagan2Layout.createSequentialGroup()
                        .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(contributionFrequencyDisplay2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(paluwagan2Layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addComponent(jLabel15, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(numberOfSlotsDisplay2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(paluwagan2Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(payoutAmountDisplay2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(jLabel17, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(contributionScheduleBtn2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(payoutScheduleBtn2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jLabel18, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel19, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel20, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(viewSlots2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(clooseSlot2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(47, Short.MAX_VALUE))
        );

        paluwagan3.setBackground(new java.awt.Color(255, 255, 255));
        paluwagan3.setMaximumSize(new java.awt.Dimension(711, 415));
        paluwagan3.setMinimumSize(new java.awt.Dimension(711, 415));
        paluwagan3.setPreferredSize(new java.awt.Dimension(711, 500));

        paluwaganNameDisplay3.setBackground(new java.awt.Color(204, 204, 204));
        paluwaganNameDisplay3.setFont(new java.awt.Font("Segoe UI Black", 1, 24)); // NOI18N
        paluwaganNameDisplay3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        paluwaganNameDisplay3.setText("null");
        paluwaganNameDisplay3.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        viewSlots3.setBackground(new java.awt.Color(118, 204, 118));
        viewSlots3.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        viewSlots3.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\viewIcon.png")); // NOI18N
        viewSlots3.setText("View Slots");
        viewSlots3.setBorder(null);
        viewSlots3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        viewSlots3.setFocusPainted(false);
        viewSlots3.setFocusable(false);
        viewSlots3.setIconTextGap(8);
        viewSlots3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                viewSlots3MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                viewSlots3MouseExited(evt);
            }
        });
        viewSlots3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                viewSlots3ActionPerformed(evt);
            }
        });
        viewSlots3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                viewSlots3KeyPressed(evt);
            }
        });

        clooseSlot3.setBackground(new java.awt.Color(102, 102, 255));
        clooseSlot3.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        clooseSlot3.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\chooseSlotIcon.png")); // NOI18N
        clooseSlot3.setText("Choose Slot");
        clooseSlot3.setBorder(null);
        clooseSlot3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        clooseSlot3.setFocusPainted(false);
        clooseSlot3.setFocusable(false);
        clooseSlot3.setIconTextGap(8);
        clooseSlot3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                clooseSlot3MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                clooseSlot3MouseExited(evt);
            }
        });
        clooseSlot3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clooseSlot3ActionPerformed(evt);
            }
        });
        clooseSlot3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                clooseSlot3KeyPressed(evt);
            }
        });

        paluwaganIdDisplay3.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdDisplay3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        paluwaganIdDisplay3.setText("null");

        jLabel21.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel21.setText("Plan Details");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 450, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 3, Short.MAX_VALUE)
        );

        jLabel22.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel22.setText("Contribution Amount");

        jLabel23.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel23.setText("Contribution Frequency");

        jLabel24.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel24.setText("Number of Slots");

        jLabel25.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel25.setText("Payout Amount");

        jLabel26.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel26.setText("Schedules");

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

        contributionScheduleBtn3.setBackground(new java.awt.Color(118, 204, 118));
        contributionScheduleBtn3.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        contributionScheduleBtn3.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\calendarIcon.png")); // NOI18N
        contributionScheduleBtn3.setText("Contribution Schedule");
        contributionScheduleBtn3.setBorder(null);
        contributionScheduleBtn3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        contributionScheduleBtn3.setFocusPainted(false);
        contributionScheduleBtn3.setFocusable(false);
        contributionScheduleBtn3.setIconTextGap(8);
        contributionScheduleBtn3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                contributionScheduleBtn3MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                contributionScheduleBtn3MouseExited(evt);
            }
        });
        contributionScheduleBtn3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                contributionScheduleBtn3ActionPerformed(evt);
            }
        });

        payoutScheduleBtn3.setBackground(new java.awt.Color(102, 102, 255));
        payoutScheduleBtn3.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        payoutScheduleBtn3.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\calendarIcon.png")); // NOI18N
        payoutScheduleBtn3.setText("Payout Schedule");
        payoutScheduleBtn3.setBorder(null);
        payoutScheduleBtn3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        payoutScheduleBtn3.setFocusPainted(false);
        payoutScheduleBtn3.setFocusable(false);
        payoutScheduleBtn3.setIconTextGap(8);
        payoutScheduleBtn3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                payoutScheduleBtn3MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                payoutScheduleBtn3MouseExited(evt);
            }
        });
        payoutScheduleBtn3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                payoutScheduleBtn3ActionPerformed(evt);
            }
        });

        jLabel27.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel27.setText("Remarks");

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

        jLabel28.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel28.setText("Message");

        jLabel29.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel29.setText("Rules & Regulation");

        contributionAmountDisplay3.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        contributionAmountDisplay3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        contributionFrequencyDisplay3.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        contributionFrequencyDisplay3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        payoutAmountDisplay3.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        payoutAmountDisplay3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        numberOfSlotsDisplay3.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        numberOfSlotsDisplay3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jScrollPane5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jScrollPane5.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane5.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        messageDisplay3.setColumns(1);
        messageDisplay3.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        messageDisplay3.setLineWrap(true);
        messageDisplay3.setRows(5);
        messageDisplay3.setTabSize(1);
        jScrollPane5.setViewportView(messageDisplay3);

        jScrollPane6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jScrollPane6.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane6.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        rulesAndRegulationDisplay3.setColumns(1);
        rulesAndRegulationDisplay3.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        rulesAndRegulationDisplay3.setLineWrap(true);
        rulesAndRegulationDisplay3.setRows(5);
        rulesAndRegulationDisplay3.setTabSize(1);
        jScrollPane6.setViewportView(rulesAndRegulationDisplay3);

        javax.swing.GroupLayout paluwagan3Layout = new javax.swing.GroupLayout(paluwagan3);
        paluwagan3.setLayout(paluwagan3Layout);
        paluwagan3Layout.setHorizontalGroup(
            paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paluwagan3Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(numberOfSlotsDisplay3, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(paluwaganIdDisplay3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(paluwaganNameDisplay3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel21, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 450, Short.MAX_VALUE))
                    .addGroup(paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(paluwagan3Layout.createSequentialGroup()
                            .addGroup(paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel22, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(contributionAmountDisplay3, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel24, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGap(50, 50, 50)
                            .addGroup(paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(payoutAmountDisplay3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel25, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jLabel23, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                                    .addComponent(contributionFrequencyDisplay3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))))
                    .addGroup(paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(jLabel27, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, paluwagan3Layout.createSequentialGroup()
                            .addComponent(contributionScheduleBtn3, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 50, Short.MAX_VALUE)
                            .addComponent(payoutScheduleBtn3, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addComponent(jLabel26, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jPanel10, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(paluwagan3Layout.createSequentialGroup()
                            .addGroup(paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jScrollPane5)
                                .addComponent(jLabel28, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(viewSlots3, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jLabel29, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(clooseSlot3, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jScrollPane6)))
                        .addComponent(jPanel11, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        paluwagan3Layout.setVerticalGroup(
            paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paluwagan3Layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(paluwaganNameDisplay3, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(paluwaganIdDisplay3, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel21, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(paluwagan3Layout.createSequentialGroup()
                        .addComponent(jLabel22, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(contributionAmountDisplay3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(paluwagan3Layout.createSequentialGroup()
                        .addComponent(jLabel23, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(contributionFrequencyDisplay3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(paluwagan3Layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addComponent(jLabel24, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(numberOfSlotsDisplay3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(paluwagan3Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel25, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(payoutAmountDisplay3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(jLabel26, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(contributionScheduleBtn3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(payoutScheduleBtn3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jLabel27, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel28, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel29, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane6, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(viewSlots3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(clooseSlot3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(47, Short.MAX_VALUE))
        );

        paluwagan4.setBackground(new java.awt.Color(255, 255, 255));
        paluwagan4.setMaximumSize(new java.awt.Dimension(711, 415));
        paluwagan4.setMinimumSize(new java.awt.Dimension(711, 415));
        paluwagan4.setPreferredSize(new java.awt.Dimension(711, 500));

        paluwaganNameDisplay4.setBackground(new java.awt.Color(204, 204, 204));
        paluwaganNameDisplay4.setFont(new java.awt.Font("Segoe UI Black", 1, 24)); // NOI18N
        paluwaganNameDisplay4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        paluwaganNameDisplay4.setText("null");
        paluwaganNameDisplay4.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        viewSlots4.setBackground(new java.awt.Color(118, 204, 118));
        viewSlots4.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        viewSlots4.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\viewIcon.png")); // NOI18N
        viewSlots4.setText("View Slots");
        viewSlots4.setBorder(null);
        viewSlots4.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        viewSlots4.setFocusPainted(false);
        viewSlots4.setFocusable(false);
        viewSlots4.setIconTextGap(8);
        viewSlots4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                viewSlots4MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                viewSlots4MouseExited(evt);
            }
        });
        viewSlots4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                viewSlots4ActionPerformed(evt);
            }
        });
        viewSlots4.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                viewSlots4KeyPressed(evt);
            }
        });

        clooseSlot4.setBackground(new java.awt.Color(102, 102, 255));
        clooseSlot4.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        clooseSlot4.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\chooseSlotIcon.png")); // NOI18N
        clooseSlot4.setText("Choose Slot");
        clooseSlot4.setBorder(null);
        clooseSlot4.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        clooseSlot4.setFocusPainted(false);
        clooseSlot4.setFocusable(false);
        clooseSlot4.setIconTextGap(8);
        clooseSlot4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                clooseSlot4MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                clooseSlot4MouseExited(evt);
            }
        });
        clooseSlot4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clooseSlot4ActionPerformed(evt);
            }
        });
        clooseSlot4.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                clooseSlot4KeyPressed(evt);
            }
        });

        paluwaganIdDisplay4.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdDisplay4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        paluwaganIdDisplay4.setText("null");

        jLabel30.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel30.setText("Plan Details");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 450, Short.MAX_VALUE)
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 3, Short.MAX_VALUE)
        );

        jLabel31.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel31.setText("Contribution Amount");

        jLabel32.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel32.setText("Contribution Frequency");

        jLabel33.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel33.setText("Number of Slots");

        jLabel34.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel34.setText("Payout Amount");

        jLabel35.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel35.setText("Schedules");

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

        contributionScheduleBtn4.setBackground(new java.awt.Color(118, 204, 118));
        contributionScheduleBtn4.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        contributionScheduleBtn4.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\calendarIcon.png")); // NOI18N
        contributionScheduleBtn4.setText("Contribution Schedule");
        contributionScheduleBtn4.setBorder(null);
        contributionScheduleBtn4.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        contributionScheduleBtn4.setFocusPainted(false);
        contributionScheduleBtn4.setFocusable(false);
        contributionScheduleBtn4.setIconTextGap(8);
        contributionScheduleBtn4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                contributionScheduleBtn4MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                contributionScheduleBtn4MouseExited(evt);
            }
        });
        contributionScheduleBtn4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                contributionScheduleBtn4ActionPerformed(evt);
            }
        });

        payoutScheduleBtn4.setBackground(new java.awt.Color(102, 102, 255));
        payoutScheduleBtn4.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        payoutScheduleBtn4.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\calendarIcon.png")); // NOI18N
        payoutScheduleBtn4.setText("Payout Schedule");
        payoutScheduleBtn4.setBorder(null);
        payoutScheduleBtn4.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        payoutScheduleBtn4.setFocusPainted(false);
        payoutScheduleBtn4.setFocusable(false);
        payoutScheduleBtn4.setIconTextGap(8);
        payoutScheduleBtn4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                payoutScheduleBtn4MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                payoutScheduleBtn4MouseExited(evt);
            }
        });
        payoutScheduleBtn4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                payoutScheduleBtn4ActionPerformed(evt);
            }
        });

        jLabel36.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel36.setText("Remarks");

        javax.swing.GroupLayout jPanel13Layout = new javax.swing.GroupLayout(jPanel13);
        jPanel13.setLayout(jPanel13Layout);
        jPanel13Layout.setHorizontalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 450, Short.MAX_VALUE)
        );
        jPanel13Layout.setVerticalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 3, Short.MAX_VALUE)
        );

        jLabel37.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel37.setText("Message");

        jLabel38.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel38.setText("Rules & Regulation");

        contributionAmountDisplay4.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        contributionAmountDisplay4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        contributionFrequencyDisplay4.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        contributionFrequencyDisplay4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        payoutAmountDisplay4.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        payoutAmountDisplay4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        numberOfSlotsDisplay4.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        numberOfSlotsDisplay4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jScrollPane7.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jScrollPane7.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane7.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        messageDisplay4.setColumns(1);
        messageDisplay4.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        messageDisplay4.setLineWrap(true);
        messageDisplay4.setRows(5);
        messageDisplay4.setTabSize(1);
        jScrollPane7.setViewportView(messageDisplay4);

        jScrollPane8.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jScrollPane8.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane8.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        rulesAndRegulationDisplay4.setColumns(1);
        rulesAndRegulationDisplay4.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        rulesAndRegulationDisplay4.setLineWrap(true);
        rulesAndRegulationDisplay4.setRows(5);
        rulesAndRegulationDisplay4.setTabSize(1);
        jScrollPane8.setViewportView(rulesAndRegulationDisplay4);

        javax.swing.GroupLayout paluwagan4Layout = new javax.swing.GroupLayout(paluwagan4);
        paluwagan4.setLayout(paluwagan4Layout);
        paluwagan4Layout.setHorizontalGroup(
            paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paluwagan4Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(numberOfSlotsDisplay4, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(paluwaganIdDisplay4, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(paluwaganNameDisplay4, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel30, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 450, Short.MAX_VALUE))
                    .addGroup(paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(paluwagan4Layout.createSequentialGroup()
                            .addGroup(paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel31, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(contributionAmountDisplay4, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel33, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGap(50, 50, 50)
                            .addGroup(paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(payoutAmountDisplay4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel34, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jLabel32, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                                    .addComponent(contributionFrequencyDisplay4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))))
                    .addGroup(paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(jLabel36, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, paluwagan4Layout.createSequentialGroup()
                            .addComponent(contributionScheduleBtn4, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 50, Short.MAX_VALUE)
                            .addComponent(payoutScheduleBtn4, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addComponent(jLabel35, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jPanel12, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(paluwagan4Layout.createSequentialGroup()
                            .addGroup(paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jScrollPane7)
                                .addComponent(jLabel37, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(viewSlots4, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jLabel38, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(clooseSlot4, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jScrollPane8)))
                        .addComponent(jPanel13, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        paluwagan4Layout.setVerticalGroup(
            paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paluwagan4Layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(paluwaganNameDisplay4, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(paluwaganIdDisplay4, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel30, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(paluwagan4Layout.createSequentialGroup()
                        .addComponent(jLabel31, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(contributionAmountDisplay4, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(paluwagan4Layout.createSequentialGroup()
                        .addComponent(jLabel32, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(contributionFrequencyDisplay4, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(paluwagan4Layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addComponent(jLabel33, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(numberOfSlotsDisplay4, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(paluwagan4Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel34, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(payoutAmountDisplay4, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(jLabel35, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel12, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(contributionScheduleBtn4, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(payoutScheduleBtn4, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jLabel36, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel13, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel37, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel38, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane7, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane8, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(viewSlots4, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(clooseSlot4, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(47, Short.MAX_VALUE))
        );

        paluwagan5.setBackground(new java.awt.Color(255, 255, 255));
        paluwagan5.setMaximumSize(new java.awt.Dimension(711, 415));
        paluwagan5.setMinimumSize(new java.awt.Dimension(711, 415));
        paluwagan5.setPreferredSize(new java.awt.Dimension(711, 500));

        paluwaganNameDisplay5.setBackground(new java.awt.Color(204, 204, 204));
        paluwaganNameDisplay5.setFont(new java.awt.Font("Segoe UI Black", 1, 24)); // NOI18N
        paluwaganNameDisplay5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        paluwaganNameDisplay5.setText("null");
        paluwaganNameDisplay5.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        viewSlots5.setBackground(new java.awt.Color(118, 204, 118));
        viewSlots5.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        viewSlots5.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\viewIcon.png")); // NOI18N
        viewSlots5.setText("View Slots");
        viewSlots5.setBorder(null);
        viewSlots5.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        viewSlots5.setFocusPainted(false);
        viewSlots5.setFocusable(false);
        viewSlots5.setIconTextGap(8);
        viewSlots5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                viewSlots5MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                viewSlots5MouseExited(evt);
            }
        });
        viewSlots5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                viewSlots5ActionPerformed(evt);
            }
        });
        viewSlots5.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                viewSlots5KeyPressed(evt);
            }
        });

        clooseSlot5.setBackground(new java.awt.Color(102, 102, 255));
        clooseSlot5.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        clooseSlot5.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\chooseSlotIcon.png")); // NOI18N
        clooseSlot5.setText("Choose Slot");
        clooseSlot5.setBorder(null);
        clooseSlot5.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        clooseSlot5.setFocusPainted(false);
        clooseSlot5.setFocusable(false);
        clooseSlot5.setIconTextGap(8);
        clooseSlot5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                clooseSlot5MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                clooseSlot5MouseExited(evt);
            }
        });
        clooseSlot5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clooseSlot5ActionPerformed(evt);
            }
        });
        clooseSlot5.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                clooseSlot5KeyPressed(evt);
            }
        });

        paluwaganIdDisplay5.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdDisplay5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        paluwaganIdDisplay5.setText("null");

        jLabel39.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel39.setText("Plan Details");

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 450, Short.MAX_VALUE)
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 3, Short.MAX_VALUE)
        );

        jLabel40.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel40.setText("Contribution Amount");

        jLabel41.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel41.setText("Contribution Frequency");

        jLabel42.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel42.setText("Number of Slots");

        jLabel43.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel43.setText("Payout Amount");

        jLabel44.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel44.setText("Schedules");

        javax.swing.GroupLayout jPanel14Layout = new javax.swing.GroupLayout(jPanel14);
        jPanel14.setLayout(jPanel14Layout);
        jPanel14Layout.setHorizontalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel14Layout.setVerticalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 3, Short.MAX_VALUE)
        );

        contributionScheduleBtn5.setBackground(new java.awt.Color(118, 204, 118));
        contributionScheduleBtn5.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        contributionScheduleBtn5.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\calendarIcon.png")); // NOI18N
        contributionScheduleBtn5.setText("Contribution Schedule");
        contributionScheduleBtn5.setBorder(null);
        contributionScheduleBtn5.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        contributionScheduleBtn5.setFocusPainted(false);
        contributionScheduleBtn5.setFocusable(false);
        contributionScheduleBtn5.setIconTextGap(8);
        contributionScheduleBtn5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                contributionScheduleBtn5MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                contributionScheduleBtn5MouseExited(evt);
            }
        });
        contributionScheduleBtn5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                contributionScheduleBtn5ActionPerformed(evt);
            }
        });

        payoutScheduleBtn5.setBackground(new java.awt.Color(102, 102, 255));
        payoutScheduleBtn5.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        payoutScheduleBtn5.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\calendarIcon.png")); // NOI18N
        payoutScheduleBtn5.setText("Payout Schedule");
        payoutScheduleBtn5.setBorder(null);
        payoutScheduleBtn5.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        payoutScheduleBtn5.setFocusPainted(false);
        payoutScheduleBtn5.setFocusable(false);
        payoutScheduleBtn5.setIconTextGap(8);
        payoutScheduleBtn5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                payoutScheduleBtn5MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                payoutScheduleBtn5MouseExited(evt);
            }
        });
        payoutScheduleBtn5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                payoutScheduleBtn5ActionPerformed(evt);
            }
        });

        jLabel45.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel45.setText("Remarks");

        javax.swing.GroupLayout jPanel15Layout = new javax.swing.GroupLayout(jPanel15);
        jPanel15.setLayout(jPanel15Layout);
        jPanel15Layout.setHorizontalGroup(
            jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 450, Short.MAX_VALUE)
        );
        jPanel15Layout.setVerticalGroup(
            jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 3, Short.MAX_VALUE)
        );

        jLabel46.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel46.setText("Message");

        jLabel47.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel47.setText("Rules & Regulation");

        contributionAmountDisplay5.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        contributionAmountDisplay5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        contributionFrequencyDisplay5.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        contributionFrequencyDisplay5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        payoutAmountDisplay5.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        payoutAmountDisplay5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        numberOfSlotsDisplay5.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        numberOfSlotsDisplay5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jScrollPane9.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jScrollPane9.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane9.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        messageDisplay5.setColumns(1);
        messageDisplay5.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        messageDisplay5.setLineWrap(true);
        messageDisplay5.setRows(5);
        messageDisplay5.setTabSize(1);
        jScrollPane9.setViewportView(messageDisplay5);

        jScrollPane10.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jScrollPane10.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane10.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        rulesAndRegulationDisplay5.setColumns(1);
        rulesAndRegulationDisplay5.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        rulesAndRegulationDisplay5.setLineWrap(true);
        rulesAndRegulationDisplay5.setRows(5);
        rulesAndRegulationDisplay5.setTabSize(1);
        jScrollPane10.setViewportView(rulesAndRegulationDisplay5);

        javax.swing.GroupLayout paluwagan5Layout = new javax.swing.GroupLayout(paluwagan5);
        paluwagan5.setLayout(paluwagan5Layout);
        paluwagan5Layout.setHorizontalGroup(
            paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paluwagan5Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(numberOfSlotsDisplay5, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(paluwaganIdDisplay5, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(paluwaganNameDisplay5, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel39, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 450, Short.MAX_VALUE))
                    .addGroup(paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(paluwagan5Layout.createSequentialGroup()
                            .addGroup(paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel40, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(contributionAmountDisplay5, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel42, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGap(50, 50, 50)
                            .addGroup(paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(payoutAmountDisplay5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel43, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jLabel41, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                                    .addComponent(contributionFrequencyDisplay5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))))
                    .addGroup(paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(jLabel45, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, paluwagan5Layout.createSequentialGroup()
                            .addComponent(contributionScheduleBtn5, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 50, Short.MAX_VALUE)
                            .addComponent(payoutScheduleBtn5, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addComponent(jLabel44, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jPanel14, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(paluwagan5Layout.createSequentialGroup()
                            .addGroup(paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jScrollPane9)
                                .addComponent(jLabel46, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(viewSlots5, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jLabel47, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(clooseSlot5, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jScrollPane10)))
                        .addComponent(jPanel15, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        paluwagan5Layout.setVerticalGroup(
            paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paluwagan5Layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(paluwaganNameDisplay5, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(paluwaganIdDisplay5, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel39, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(paluwagan5Layout.createSequentialGroup()
                        .addComponent(jLabel40, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(contributionAmountDisplay5, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(paluwagan5Layout.createSequentialGroup()
                        .addComponent(jLabel41, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(contributionFrequencyDisplay5, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(paluwagan5Layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addComponent(jLabel42, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(numberOfSlotsDisplay5, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(paluwagan5Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel43, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(payoutAmountDisplay5, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(jLabel44, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel14, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(contributionScheduleBtn5, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(payoutScheduleBtn5, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jLabel45, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel15, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel46, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel47, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane9, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane10, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(viewSlots5, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(clooseSlot5, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(47, Short.MAX_VALUE))
        );

        paluwagan6.setBackground(new java.awt.Color(255, 255, 255));
        paluwagan6.setMaximumSize(new java.awt.Dimension(711, 415));
        paluwagan6.setMinimumSize(new java.awt.Dimension(711, 415));
        paluwagan6.setPreferredSize(new java.awt.Dimension(711, 500));

        paluwaganNameDisplay6.setBackground(new java.awt.Color(204, 204, 204));
        paluwaganNameDisplay6.setFont(new java.awt.Font("Segoe UI Black", 1, 24)); // NOI18N
        paluwaganNameDisplay6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        paluwaganNameDisplay6.setText("null");
        paluwaganNameDisplay6.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        viewSlots6.setBackground(new java.awt.Color(118, 204, 118));
        viewSlots6.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        viewSlots6.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\viewIcon.png")); // NOI18N
        viewSlots6.setText("View Slots");
        viewSlots6.setBorder(null);
        viewSlots6.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        viewSlots6.setFocusPainted(false);
        viewSlots6.setFocusable(false);
        viewSlots6.setIconTextGap(8);
        viewSlots6.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                viewSlots6MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                viewSlots6MouseExited(evt);
            }
        });
        viewSlots6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                viewSlots6ActionPerformed(evt);
            }
        });
        viewSlots6.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                viewSlots6KeyPressed(evt);
            }
        });

        clooseSlot6.setBackground(new java.awt.Color(102, 102, 255));
        clooseSlot6.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        clooseSlot6.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\chooseSlotIcon.png")); // NOI18N
        clooseSlot6.setText("Choose Slot");
        clooseSlot6.setBorder(null);
        clooseSlot6.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        clooseSlot6.setFocusPainted(false);
        clooseSlot6.setFocusable(false);
        clooseSlot6.setIconTextGap(8);
        clooseSlot6.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                clooseSlot6MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                clooseSlot6MouseExited(evt);
            }
        });
        clooseSlot6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clooseSlot6ActionPerformed(evt);
            }
        });
        clooseSlot6.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                clooseSlot6KeyPressed(evt);
            }
        });

        paluwaganIdDisplay6.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdDisplay6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        paluwaganIdDisplay6.setText("null");

        jLabel48.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel48.setText("Plan Details");

        javax.swing.GroupLayout jPanel16Layout = new javax.swing.GroupLayout(jPanel16);
        jPanel16.setLayout(jPanel16Layout);
        jPanel16Layout.setHorizontalGroup(
            jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 450, Short.MAX_VALUE)
        );
        jPanel16Layout.setVerticalGroup(
            jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 3, Short.MAX_VALUE)
        );

        jLabel49.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel49.setText("Contribution Amount");

        jLabel50.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel50.setText("Contribution Frequency");

        jLabel51.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel51.setText("Number of Slots");

        jLabel52.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel52.setText("Payout Amount");

        jLabel53.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel53.setText("Schedules");

        javax.swing.GroupLayout jPanel17Layout = new javax.swing.GroupLayout(jPanel17);
        jPanel17.setLayout(jPanel17Layout);
        jPanel17Layout.setHorizontalGroup(
            jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel17Layout.setVerticalGroup(
            jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 3, Short.MAX_VALUE)
        );

        contributionScheduleBtn6.setBackground(new java.awt.Color(118, 204, 118));
        contributionScheduleBtn6.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        contributionScheduleBtn6.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\calendarIcon.png")); // NOI18N
        contributionScheduleBtn6.setText("Contribution Schedule");
        contributionScheduleBtn6.setBorder(null);
        contributionScheduleBtn6.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        contributionScheduleBtn6.setFocusPainted(false);
        contributionScheduleBtn6.setFocusable(false);
        contributionScheduleBtn6.setIconTextGap(8);
        contributionScheduleBtn6.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                contributionScheduleBtn6MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                contributionScheduleBtn6MouseExited(evt);
            }
        });
        contributionScheduleBtn6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                contributionScheduleBtn6ActionPerformed(evt);
            }
        });

        payoutScheduleBtn6.setBackground(new java.awt.Color(102, 102, 255));
        payoutScheduleBtn6.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        payoutScheduleBtn6.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\calendarIcon.png")); // NOI18N
        payoutScheduleBtn6.setText("Payout Schedule");
        payoutScheduleBtn6.setBorder(null);
        payoutScheduleBtn6.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        payoutScheduleBtn6.setFocusPainted(false);
        payoutScheduleBtn6.setFocusable(false);
        payoutScheduleBtn6.setIconTextGap(8);
        payoutScheduleBtn6.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                payoutScheduleBtn6MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                payoutScheduleBtn6MouseExited(evt);
            }
        });
        payoutScheduleBtn6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                payoutScheduleBtn6ActionPerformed(evt);
            }
        });

        jLabel54.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel54.setText("Remarks");

        javax.swing.GroupLayout jPanel18Layout = new javax.swing.GroupLayout(jPanel18);
        jPanel18.setLayout(jPanel18Layout);
        jPanel18Layout.setHorizontalGroup(
            jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 450, Short.MAX_VALUE)
        );
        jPanel18Layout.setVerticalGroup(
            jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 3, Short.MAX_VALUE)
        );

        jLabel55.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel55.setText("Message");

        jLabel56.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel56.setText("Rules & Regulation");

        contributionAmountDisplay6.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        contributionAmountDisplay6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        contributionFrequencyDisplay6.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        contributionFrequencyDisplay6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        payoutAmountDisplay6.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        payoutAmountDisplay6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        numberOfSlotsDisplay6.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        numberOfSlotsDisplay6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jScrollPane11.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jScrollPane11.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane11.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        messageDisplay6.setColumns(1);
        messageDisplay6.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        messageDisplay6.setLineWrap(true);
        messageDisplay6.setRows(5);
        messageDisplay6.setTabSize(1);
        jScrollPane11.setViewportView(messageDisplay6);

        jScrollPane12.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jScrollPane12.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane12.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        rulesAndRegulationDisplay6.setColumns(1);
        rulesAndRegulationDisplay6.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        rulesAndRegulationDisplay6.setLineWrap(true);
        rulesAndRegulationDisplay6.setRows(5);
        rulesAndRegulationDisplay6.setTabSize(1);
        jScrollPane12.setViewportView(rulesAndRegulationDisplay6);

        javax.swing.GroupLayout paluwagan6Layout = new javax.swing.GroupLayout(paluwagan6);
        paluwagan6.setLayout(paluwagan6Layout);
        paluwagan6Layout.setHorizontalGroup(
            paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paluwagan6Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(numberOfSlotsDisplay6, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(paluwaganIdDisplay6, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(paluwaganNameDisplay6, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel48, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 450, Short.MAX_VALUE))
                    .addGroup(paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(jPanel16, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(paluwagan6Layout.createSequentialGroup()
                            .addGroup(paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel49, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(contributionAmountDisplay6, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel51, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGap(50, 50, 50)
                            .addGroup(paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(payoutAmountDisplay6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel52, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jLabel50, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                                    .addComponent(contributionFrequencyDisplay6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))))
                    .addGroup(paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(jLabel54, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, paluwagan6Layout.createSequentialGroup()
                            .addComponent(contributionScheduleBtn6, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 50, Short.MAX_VALUE)
                            .addComponent(payoutScheduleBtn6, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addComponent(jLabel53, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jPanel17, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(paluwagan6Layout.createSequentialGroup()
                            .addGroup(paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jScrollPane11)
                                .addComponent(jLabel55, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(viewSlots6, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jLabel56, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(clooseSlot6, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jScrollPane12)))
                        .addComponent(jPanel18, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        paluwagan6Layout.setVerticalGroup(
            paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paluwagan6Layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(paluwaganNameDisplay6, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(paluwaganIdDisplay6, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel48, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel16, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(paluwagan6Layout.createSequentialGroup()
                        .addComponent(jLabel49, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(contributionAmountDisplay6, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(paluwagan6Layout.createSequentialGroup()
                        .addComponent(jLabel50, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(contributionFrequencyDisplay6, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(paluwagan6Layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addComponent(jLabel51, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(numberOfSlotsDisplay6, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(paluwagan6Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel52, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(payoutAmountDisplay6, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(jLabel53, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel17, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(contributionScheduleBtn6, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(payoutScheduleBtn6, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jLabel54, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel18, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel55, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel56, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane11, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane12, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(viewSlots6, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(clooseSlot6, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(47, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout paluwaganListsLayout = new javax.swing.GroupLayout(paluwaganLists);
        paluwaganLists.setLayout(paluwaganListsLayout);
        paluwaganListsLayout.setHorizontalGroup(
            paluwaganListsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paluwaganListsLayout.createSequentialGroup()
                .addGap(63, 63, 63)
                .addGroup(paluwaganListsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(paluwagan1, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(paluwagan2, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(paluwagan3, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(paluwagan4, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(paluwagan5, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(paluwagan6, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(287, Short.MAX_VALUE))
        );
        paluwaganListsLayout.setVerticalGroup(
            paluwaganListsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paluwaganListsLayout.createSequentialGroup()
                .addComponent(paluwagan1, javax.swing.GroupLayout.PREFERRED_SIZE, 650, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(paluwagan2, javax.swing.GroupLayout.PREFERRED_SIZE, 650, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(paluwagan3, javax.swing.GroupLayout.PREFERRED_SIZE, 650, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(paluwagan4, javax.swing.GroupLayout.PREFERRED_SIZE, 650, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(paluwagan5, javax.swing.GroupLayout.PREFERRED_SIZE, 650, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(paluwagan6, javax.swing.GroupLayout.PREFERRED_SIZE, 650, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 50, Short.MAX_VALUE))
        );

        paluwaganScroll.setViewportView(paluwaganLists);

        javax.swing.GroupLayout maiPanelLayout = new javax.swing.GroupLayout(maiPanel);
        maiPanel.setLayout(maiPanelLayout);
        maiPanelLayout.setHorizontalGroup(
            maiPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(maiPanelLayout.createSequentialGroup()
                .addComponent(sidePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(maiPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(maiPanelLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 284, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(108, 108, 108)
                        .addComponent(back, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(minimize, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(close, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(paluwaganScroll, javax.swing.GroupLayout.DEFAULT_SIZE, 633, Short.MAX_VALUE))
                .addContainerGap())
        );
        maiPanelLayout.setVerticalGroup(
            maiPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(maiPanelLayout.createSequentialGroup()
                .addGroup(maiPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(sidePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(maiPanelLayout.createSequentialGroup()
                        .addGroup(maiPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(maiPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(minimize, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                                .addComponent(close, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(back, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(18, 18, 18)
                        .addComponent(paluwaganScroll, javax.swing.GroupLayout.PREFERRED_SIZE, 534, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(0, 0, Short.MAX_VALUE))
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

    private void myProfileBtnMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_myProfileBtnMouseClicked
        //MyProfile profile = new MyProfile(clientId);
        //profile.setVisible(true);
        //this.dispose();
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
        C_MyProfile myProfile = new C_MyProfile(loggedInClientId);
        myProfile.setVisible(true);
        this.setVisible(false);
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

    }//GEN-LAST:event_browsePaluwaganBtnActionPerformed

    private void myPaluwaganBtnMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_myPaluwaganBtnMouseClicked
        //MyPaluwagan myPaluwagan = new MyPaluwagan(clientId);
        //myPaluwagan.setVisible(true);
        //this.dispose();
    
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
        this.setVisible(false);
    }//GEN-LAST:event_homeBtnActionPerformed

    private void backMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_backMouseClicked
        C_Home home = new C_Home(loggedInClientId);
        home.setVisible(true);
        this.dispose();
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

    private void viewSlots1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_viewSlots1MouseEntered
        
    }//GEN-LAST:event_viewSlots1MouseEntered

    private void viewSlots1MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_viewSlots1MouseExited
        
    }//GEN-LAST:event_viewSlots1MouseExited

    private void viewSlots1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_viewSlots1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_viewSlots1ActionPerformed

    private void viewSlots1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_viewSlots1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_viewSlots1KeyPressed

    private void clooseSlot1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_clooseSlot1MouseEntered
        
    }//GEN-LAST:event_clooseSlot1MouseEntered

    private void clooseSlot1MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_clooseSlot1MouseExited
        
    }//GEN-LAST:event_clooseSlot1MouseExited

    private void clooseSlot1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clooseSlot1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_clooseSlot1ActionPerformed

    private void clooseSlot1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_clooseSlot1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_clooseSlot1KeyPressed

    private void contributionScheduleBtn1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_contributionScheduleBtn1MouseEntered
        
    }//GEN-LAST:event_contributionScheduleBtn1MouseEntered

    private void contributionScheduleBtn1MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_contributionScheduleBtn1MouseExited
        
    }//GEN-LAST:event_contributionScheduleBtn1MouseExited

    private void contributionScheduleBtn1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_contributionScheduleBtn1ActionPerformed

    }//GEN-LAST:event_contributionScheduleBtn1ActionPerformed

    private void payoutScheduleBtn1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_payoutScheduleBtn1MouseEntered
        
    }//GEN-LAST:event_payoutScheduleBtn1MouseEntered

    private void payoutScheduleBtn1MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_payoutScheduleBtn1MouseExited
       
    }//GEN-LAST:event_payoutScheduleBtn1MouseExited

    private void payoutScheduleBtn1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_payoutScheduleBtn1ActionPerformed

    }//GEN-LAST:event_payoutScheduleBtn1ActionPerformed

    private void closeMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_closeMouseEntered
        close.setForeground(new Color(255,102,102));
    }//GEN-LAST:event_closeMouseEntered

    private void closeMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_closeMouseExited
        close.setForeground(new Color(0,0,0));
    }//GEN-LAST:event_closeMouseExited

    private void viewSlots2MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_viewSlots2MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_viewSlots2MouseEntered

    private void viewSlots2MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_viewSlots2MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_viewSlots2MouseExited

    private void viewSlots2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_viewSlots2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_viewSlots2ActionPerformed

    private void viewSlots2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_viewSlots2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_viewSlots2KeyPressed

    private void clooseSlot2MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_clooseSlot2MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_clooseSlot2MouseEntered

    private void clooseSlot2MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_clooseSlot2MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_clooseSlot2MouseExited

    private void clooseSlot2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clooseSlot2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_clooseSlot2ActionPerformed

    private void clooseSlot2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_clooseSlot2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_clooseSlot2KeyPressed

    private void contributionScheduleBtn2MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_contributionScheduleBtn2MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_contributionScheduleBtn2MouseEntered

    private void contributionScheduleBtn2MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_contributionScheduleBtn2MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_contributionScheduleBtn2MouseExited

    private void contributionScheduleBtn2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_contributionScheduleBtn2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_contributionScheduleBtn2ActionPerformed

    private void payoutScheduleBtn2MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_payoutScheduleBtn2MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_payoutScheduleBtn2MouseEntered

    private void payoutScheduleBtn2MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_payoutScheduleBtn2MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_payoutScheduleBtn2MouseExited

    private void payoutScheduleBtn2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_payoutScheduleBtn2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_payoutScheduleBtn2ActionPerformed

    private void viewSlots3MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_viewSlots3MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_viewSlots3MouseEntered

    private void viewSlots3MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_viewSlots3MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_viewSlots3MouseExited

    private void viewSlots3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_viewSlots3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_viewSlots3ActionPerformed

    private void viewSlots3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_viewSlots3KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_viewSlots3KeyPressed

    private void clooseSlot3MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_clooseSlot3MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_clooseSlot3MouseEntered

    private void clooseSlot3MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_clooseSlot3MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_clooseSlot3MouseExited

    private void clooseSlot3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clooseSlot3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_clooseSlot3ActionPerformed

    private void clooseSlot3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_clooseSlot3KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_clooseSlot3KeyPressed

    private void contributionScheduleBtn3MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_contributionScheduleBtn3MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_contributionScheduleBtn3MouseEntered

    private void contributionScheduleBtn3MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_contributionScheduleBtn3MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_contributionScheduleBtn3MouseExited

    private void contributionScheduleBtn3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_contributionScheduleBtn3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_contributionScheduleBtn3ActionPerformed

    private void payoutScheduleBtn3MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_payoutScheduleBtn3MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_payoutScheduleBtn3MouseEntered

    private void payoutScheduleBtn3MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_payoutScheduleBtn3MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_payoutScheduleBtn3MouseExited

    private void payoutScheduleBtn3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_payoutScheduleBtn3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_payoutScheduleBtn3ActionPerformed

    private void viewSlots4MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_viewSlots4MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_viewSlots4MouseEntered

    private void viewSlots4MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_viewSlots4MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_viewSlots4MouseExited

    private void viewSlots4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_viewSlots4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_viewSlots4ActionPerformed

    private void viewSlots4KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_viewSlots4KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_viewSlots4KeyPressed

    private void clooseSlot4MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_clooseSlot4MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_clooseSlot4MouseEntered

    private void clooseSlot4MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_clooseSlot4MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_clooseSlot4MouseExited

    private void clooseSlot4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clooseSlot4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_clooseSlot4ActionPerformed

    private void clooseSlot4KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_clooseSlot4KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_clooseSlot4KeyPressed

    private void contributionScheduleBtn4MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_contributionScheduleBtn4MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_contributionScheduleBtn4MouseEntered

    private void contributionScheduleBtn4MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_contributionScheduleBtn4MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_contributionScheduleBtn4MouseExited

    private void contributionScheduleBtn4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_contributionScheduleBtn4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_contributionScheduleBtn4ActionPerformed

    private void payoutScheduleBtn4MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_payoutScheduleBtn4MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_payoutScheduleBtn4MouseEntered

    private void payoutScheduleBtn4MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_payoutScheduleBtn4MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_payoutScheduleBtn4MouseExited

    private void payoutScheduleBtn4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_payoutScheduleBtn4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_payoutScheduleBtn4ActionPerformed

    private void viewSlots5MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_viewSlots5MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_viewSlots5MouseEntered

    private void viewSlots5MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_viewSlots5MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_viewSlots5MouseExited

    private void viewSlots5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_viewSlots5ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_viewSlots5ActionPerformed

    private void viewSlots5KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_viewSlots5KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_viewSlots5KeyPressed

    private void clooseSlot5MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_clooseSlot5MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_clooseSlot5MouseEntered

    private void clooseSlot5MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_clooseSlot5MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_clooseSlot5MouseExited

    private void clooseSlot5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clooseSlot5ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_clooseSlot5ActionPerformed

    private void clooseSlot5KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_clooseSlot5KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_clooseSlot5KeyPressed

    private void contributionScheduleBtn5MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_contributionScheduleBtn5MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_contributionScheduleBtn5MouseEntered

    private void contributionScheduleBtn5MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_contributionScheduleBtn5MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_contributionScheduleBtn5MouseExited

    private void contributionScheduleBtn5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_contributionScheduleBtn5ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_contributionScheduleBtn5ActionPerformed

    private void payoutScheduleBtn5MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_payoutScheduleBtn5MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_payoutScheduleBtn5MouseEntered

    private void payoutScheduleBtn5MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_payoutScheduleBtn5MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_payoutScheduleBtn5MouseExited

    private void payoutScheduleBtn5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_payoutScheduleBtn5ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_payoutScheduleBtn5ActionPerformed

    private void viewSlots6MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_viewSlots6MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_viewSlots6MouseEntered

    private void viewSlots6MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_viewSlots6MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_viewSlots6MouseExited

    private void viewSlots6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_viewSlots6ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_viewSlots6ActionPerformed

    private void viewSlots6KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_viewSlots6KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_viewSlots6KeyPressed

    private void clooseSlot6MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_clooseSlot6MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_clooseSlot6MouseEntered

    private void clooseSlot6MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_clooseSlot6MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_clooseSlot6MouseExited

    private void clooseSlot6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clooseSlot6ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_clooseSlot6ActionPerformed

    private void clooseSlot6KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_clooseSlot6KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_clooseSlot6KeyPressed

    private void contributionScheduleBtn6MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_contributionScheduleBtn6MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_contributionScheduleBtn6MouseEntered

    private void contributionScheduleBtn6MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_contributionScheduleBtn6MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_contributionScheduleBtn6MouseExited

    private void contributionScheduleBtn6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_contributionScheduleBtn6ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_contributionScheduleBtn6ActionPerformed

    private void payoutScheduleBtn6MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_payoutScheduleBtn6MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_payoutScheduleBtn6MouseEntered

    private void payoutScheduleBtn6MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_payoutScheduleBtn6MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_payoutScheduleBtn6MouseExited

    private void payoutScheduleBtn6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_payoutScheduleBtn6ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_payoutScheduleBtn6ActionPerformed

    private void minimizeMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_minimizeMouseEntered
        minimize.setForeground(new Color(200, 200, 200));
    }//GEN-LAST:event_minimizeMouseEntered

    private void minimizeMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_minimizeMouseExited
        minimize.setForeground(new Color(0, 0, 0));
    }//GEN-LAST:event_minimizeMouseExited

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
            java.util.logging.Logger.getLogger(C_BrowsePaluwagan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(C_BrowsePaluwagan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(C_BrowsePaluwagan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(C_BrowsePaluwagan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new C_BrowsePaluwagan().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel back;
    private javax.swing.JButton browsePaluwaganBtn;
    private javax.swing.JButton clooseSlot1;
    private javax.swing.JButton clooseSlot2;
    private javax.swing.JButton clooseSlot3;
    private javax.swing.JButton clooseSlot4;
    private javax.swing.JButton clooseSlot5;
    private javax.swing.JButton clooseSlot6;
    private javax.swing.JLabel close;
    private javax.swing.JLabel contributionAmountDisplay1;
    private javax.swing.JLabel contributionAmountDisplay2;
    private javax.swing.JLabel contributionAmountDisplay3;
    private javax.swing.JLabel contributionAmountDisplay4;
    private javax.swing.JLabel contributionAmountDisplay5;
    private javax.swing.JLabel contributionAmountDisplay6;
    private javax.swing.JLabel contributionFrequencyDisplay1;
    private javax.swing.JLabel contributionFrequencyDisplay2;
    private javax.swing.JLabel contributionFrequencyDisplay3;
    private javax.swing.JLabel contributionFrequencyDisplay4;
    private javax.swing.JLabel contributionFrequencyDisplay5;
    private javax.swing.JLabel contributionFrequencyDisplay6;
    private javax.swing.JButton contributionScheduleBtn1;
    private javax.swing.JButton contributionScheduleBtn2;
    private javax.swing.JButton contributionScheduleBtn3;
    private javax.swing.JButton contributionScheduleBtn4;
    private javax.swing.JButton contributionScheduleBtn5;
    private javax.swing.JButton contributionScheduleBtn6;
    private javax.swing.JButton homeBtn;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel33;
    private javax.swing.JLabel jLabel34;
    private javax.swing.JLabel jLabel35;
    private javax.swing.JLabel jLabel36;
    private javax.swing.JLabel jLabel37;
    private javax.swing.JLabel jLabel38;
    private javax.swing.JLabel jLabel39;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel40;
    private javax.swing.JLabel jLabel41;
    private javax.swing.JLabel jLabel42;
    private javax.swing.JLabel jLabel43;
    private javax.swing.JLabel jLabel44;
    private javax.swing.JLabel jLabel45;
    private javax.swing.JLabel jLabel46;
    private javax.swing.JLabel jLabel47;
    private javax.swing.JLabel jLabel48;
    private javax.swing.JLabel jLabel49;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel50;
    private javax.swing.JLabel jLabel51;
    private javax.swing.JLabel jLabel52;
    private javax.swing.JLabel jLabel53;
    private javax.swing.JLabel jLabel54;
    private javax.swing.JLabel jLabel55;
    private javax.swing.JLabel jLabel56;
    private javax.swing.JLabel jLabel57;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel14;
    private javax.swing.JPanel jPanel15;
    private javax.swing.JPanel jPanel16;
    private javax.swing.JPanel jPanel17;
    private javax.swing.JPanel jPanel18;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane10;
    private javax.swing.JScrollPane jScrollPane11;
    private javax.swing.JScrollPane jScrollPane12;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JScrollPane jScrollPane6;
    private javax.swing.JScrollPane jScrollPane7;
    private javax.swing.JScrollPane jScrollPane8;
    private javax.swing.JScrollPane jScrollPane9;
    private javax.swing.JPanel maiPanel;
    private javax.swing.JTextArea messageDisplay1;
    private javax.swing.JTextArea messageDisplay2;
    private javax.swing.JTextArea messageDisplay3;
    private javax.swing.JTextArea messageDisplay4;
    private javax.swing.JTextArea messageDisplay5;
    private javax.swing.JTextArea messageDisplay6;
    private javax.swing.JLabel minimize;
    private javax.swing.JButton myPaluwaganBtn;
    private javax.swing.JButton myProfileBtn;
    private javax.swing.JLabel numberOfSlotsDisplay1;
    private javax.swing.JLabel numberOfSlotsDisplay2;
    private javax.swing.JLabel numberOfSlotsDisplay3;
    private javax.swing.JLabel numberOfSlotsDisplay4;
    private javax.swing.JLabel numberOfSlotsDisplay5;
    private javax.swing.JLabel numberOfSlotsDisplay6;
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
    private javax.swing.JPanel paluwaganLists;
    private javax.swing.JLabel paluwaganNameDisplay1;
    private javax.swing.JLabel paluwaganNameDisplay2;
    private javax.swing.JLabel paluwaganNameDisplay3;
    private javax.swing.JLabel paluwaganNameDisplay4;
    private javax.swing.JLabel paluwaganNameDisplay5;
    private javax.swing.JLabel paluwaganNameDisplay6;
    private javax.swing.JScrollPane paluwaganScroll;
    private javax.swing.JLabel payoutAmountDisplay1;
    private javax.swing.JLabel payoutAmountDisplay2;
    private javax.swing.JLabel payoutAmountDisplay3;
    private javax.swing.JLabel payoutAmountDisplay4;
    private javax.swing.JLabel payoutAmountDisplay5;
    private javax.swing.JLabel payoutAmountDisplay6;
    private javax.swing.JButton payoutScheduleBtn1;
    private javax.swing.JButton payoutScheduleBtn2;
    private javax.swing.JButton payoutScheduleBtn3;
    private javax.swing.JButton payoutScheduleBtn4;
    private javax.swing.JButton payoutScheduleBtn5;
    private javax.swing.JButton payoutScheduleBtn6;
    private javax.swing.JTextArea rulesAndRegulationDisplay1;
    private javax.swing.JTextArea rulesAndRegulationDisplay2;
    private javax.swing.JTextArea rulesAndRegulationDisplay3;
    private javax.swing.JTextArea rulesAndRegulationDisplay4;
    private javax.swing.JTextArea rulesAndRegulationDisplay5;
    private javax.swing.JTextArea rulesAndRegulationDisplay6;
    private javax.swing.JPanel sidePanel;
    private javax.swing.JLabel signOut1;
    private javax.swing.JButton viewSlots1;
    private javax.swing.JButton viewSlots2;
    private javax.swing.JButton viewSlots3;
    private javax.swing.JButton viewSlots4;
    private javax.swing.JButton viewSlots5;
    private javax.swing.JButton viewSlots6;
    // End of variables declaration//GEN-END:variables
}
