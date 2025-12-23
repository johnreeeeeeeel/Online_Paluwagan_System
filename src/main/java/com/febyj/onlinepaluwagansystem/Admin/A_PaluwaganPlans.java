package com.febyj.onlinepaluwagansystem.Admin;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.text.*;
import javax.swing.*;

public class A_PaluwaganPlans extends javax.swing.JFrame {

    private Connection connection;

    // PANEL
    private JPanel[] paluwaganDisplayPanels;
    // BUTTONS
    private JButton[] allDeletePlanButtons;
    private JButton[] allViewSlotsButtons;
    private JButton[] allContributionScheduleButtons;
    private JButton[] allPayoutScheduleButtons;
    // LABELS
    private JLabel[] allNameLabels;
    private JLabel[] allIdLabels;
    private JLabel[] allContributionAmountLabels;
    private JLabel[] allContributionFrequencyLabels;
    private JLabel[] allNumberOfSlotsLabels;
    private JLabel[] allPayoutAmountLabels;
    // TEXT AREAS
    private JTextArea[] allMessageAreas;
    private JTextArea[] allRulesAndRegulationAreas;


   public A_PaluwaganPlans() {
        initComponents();
        Connect();
        initializePaluwaganDisplay();
        displayPaluwaganPlans();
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
        customizeComponent(contributionAmountDisplay1);
        customizeComponent(contributionFrequencyDisplay1);
        customizeComponent(numberOfSlotsDisplay1);
        customizeComponent(payoutAmountDisplay1);
        customizeComponent(messageDisplay1);
        customizeComponent(rulesAndRegulationDisplay1);

        customizeComponent(contributionAmountDisplay2);
        customizeComponent(contributionFrequencyDisplay2);
        customizeComponent(numberOfSlotsDisplay2);
        customizeComponent(payoutAmountDisplay2);
        customizeComponent(messageDisplay2);
        customizeComponent(rulesAndRegulationDisplay2);

        customizeComponent(contributionAmountDisplay3);
        customizeComponent(contributionFrequencyDisplay3);
        customizeComponent(numberOfSlotsDisplay3);
        customizeComponent(payoutAmountDisplay3);
        customizeComponent(messageDisplay3);
        customizeComponent(rulesAndRegulationDisplay3);

        customizeComponent(contributionAmountDisplay4);
        customizeComponent(contributionFrequencyDisplay4);
        customizeComponent(numberOfSlotsDisplay4);
        customizeComponent(payoutAmountDisplay4);
        customizeComponent(messageDisplay4);
        customizeComponent(rulesAndRegulationDisplay4);

        customizeComponent(contributionAmountDisplay5);
        customizeComponent(contributionFrequencyDisplay5);
        customizeComponent(numberOfSlotsDisplay5);
        customizeComponent(payoutAmountDisplay5);
        customizeComponent(messageDisplay5);
        customizeComponent(rulesAndRegulationDisplay5);

        customizeComponent(contributionAmountDisplay6);
        customizeComponent(contributionFrequencyDisplay6);
        customizeComponent(numberOfSlotsDisplay6);
        customizeComponent(payoutAmountDisplay6);
        customizeComponent(messageDisplay6);
        customizeComponent(rulesAndRegulationDisplay6);
    }

    private void initializePaluwaganDisplay() {
        // PANELS
        paluwaganDisplayPanels = new JPanel[]{
            paluwagan1, paluwagan2, paluwagan3, paluwagan4, paluwagan5, paluwagan6
        };
        
        // LABELS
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

        // TEXT AREAS
        allMessageAreas = new JTextArea[]{
            messageDisplay1, messageDisplay2, messageDisplay3, messageDisplay4, messageDisplay5, messageDisplay6
        };

        allRulesAndRegulationAreas = new JTextArea[]{
            rulesAndRegulationDisplay1, rulesAndRegulationDisplay2, rulesAndRegulationDisplay3, rulesAndRegulationDisplay4, rulesAndRegulationDisplay5, rulesAndRegulationDisplay6
        };

        // BUTTONS
        allViewSlotsButtons = new JButton[]{
            viewSlots1, viewSlots2, viewSlots3, viewSlots4, viewSlots5, viewSlots6
        };

        allDeletePlanButtons = new JButton[]{
            deletePlan1, deletePlan2, deletePlan3, deletePlan4, deletePlan5, deletePlan6
        };

        allContributionScheduleButtons = new JButton[]{
            contributionScheduleBtn1, contributionScheduleBtn2, contributionScheduleBtn3, contributionScheduleBtn4, contributionScheduleBtn5, contributionScheduleBtn6
        };

        allPayoutScheduleButtons = new JButton[]{
            payoutScheduleBtn1, payoutScheduleBtn2, payoutScheduleBtn3, payoutScheduleBtn4, payoutScheduleBtn5, payoutScheduleBtn6
        };

        // MAKE ALL PANELS VISIBLE
        for (JPanel panel : paluwaganDisplayPanels) {
            if (panel != null) {
                panel.setVisible(true);
            }
        }

        // SET MESSAGE AREAS 
        for (JTextArea messageArea : allMessageAreas) {
            if (messageArea != null) {
                messageArea.setEditable(false);
                messageArea.setLineWrap(true);
                messageArea.setWrapStyleWord(true);
            }
        }

        // SET RULES AREAS 
        for (JTextArea rulesArea : allRulesAndRegulationAreas) {
            if (rulesArea != null) {
                rulesArea.setEditable(false);
                rulesArea.setLineWrap(true);
                rulesArea.setWrapStyleWord(true);
            }
        }
    }

    private void displayPaluwaganPlans() {
        if (connection == null) {
            JOptionPane.showMessageDialog(this, "Database connection is not established.", "Connection Error", JOptionPane.ERROR_MESSAGE); setAllPanelsToPlaceholder();
            return;
        }

        String selectQuery = "SELECT plan_id, plan_name, contribution_amount, contribution_frequency, number_of_slots, payout_amount, message, rules_and_regulation FROM paluwagan_plan";

        try (PreparedStatement pstmt = connection.prepareStatement(selectQuery);
             ResultSet rs = pstmt.executeQuery()) {

            // MAKE PANELS AS PLACEHOLDER FOR PLANS
            for (int i = 0; i < paluwaganDisplayPanels.length; i++) {
                clearPaluwaganPanel(i);
                setPanelToPlaceholder(i);
                removeAllActionListeners(allViewSlotsButtons, i);
                removeAllActionListeners(allDeletePlanButtons, i);
                removeAllActionListeners(allContributionScheduleButtons, i);
                removeAllActionListeners(allPayoutScheduleButtons, i);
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
                JButton currentViewSlotsButton = allViewSlotsButtons[panelIndex];
                JButton currentDeleteButton = allDeletePlanButtons[panelIndex];
                JButton currentContributionScheduleButton = allContributionScheduleButtons[panelIndex];
                JButton currentPayoutScheduleButton = allPayoutScheduleButtons[panelIndex];

                if (currentPanel == null) {
                    continue;
                }

                // POPULATE FIELDS
                currentNameLabel.setText(rs.getString("plan_name"));
                currentIdLabel.setText("Plan ID: " + planId);
                currentContributionAmountLabel.setText(String.format("%.2f", rs.getDouble("contribution_amount")));
                currentContributionFrequencyLabel.setText(rs.getString("contribution_frequency"));
                currentNumberOfSlotsLabel.setText(String.valueOf(numberOfSlots));
                currentPayoutAmountLabel.setText(String.format("%.2f", rs.getDouble("payout_amount")));
                currentMessageArea.setText(rs.getString("message"));
                currentRulesAndRegulationArea.setText(rs.getString("rules_and_regulation"));

                currentPanel.setVisible(true);

                // ENABLE ALL BUTTONS
                currentViewSlotsButton.setEnabled(true);
                currentDeleteButton.setEnabled(true);
                currentContributionScheduleButton.setEnabled(true);
                currentPayoutScheduleButton.setEnabled(true);

                final int currentPlanIdForSlots = planId;
                final int currentNumberOfSlotsForSlots = numberOfSlots;
                currentViewSlotsButton.addActionListener(e -> {
                    String[] slotStatus = getSlotStatus(currentPlanIdForSlots, currentNumberOfSlotsForSlots);
                    showSlotStatus(currentPlanIdForSlots, slotStatus, currentNumberOfSlotsForSlots);
                });

                // BUTTON ACTION LISTENERS
                final int currentPlanIdForDelete = planId;
                currentDeleteButton.addActionListener(e -> {
                    new A_DeletePlanPopup(A_PaluwaganPlans.this, currentPlanIdForDelete, -1);
                });

                final int currentPlanIdForContribution = planId;
                currentContributionScheduleButton.addActionListener(e -> {
                    displayContributionSchedule(currentPlanIdForContribution);
                });

                final int currentPlanIdForPayout = planId;
                currentPayoutScheduleButton.addActionListener(e -> {
                    displayPayoutSchedule(currentPlanIdForPayout);
                });

                panelIndex++;
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error retrieving paluwagan plans: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            setAllPanelsToPlaceholder();
        }
    }

    private void setPanelToPlaceholder(int index) {
        if (index >= paluwaganDisplayPanels.length || paluwaganDisplayPanels[index] == null) {
            return;
        }

        // MAKE THE FIELDS N/A IF PANEL NOT OCCUPIED
        allNameLabels[index].setText("N/A");
        allIdLabels[index].setText("N/A");
        allContributionAmountLabels[index].setText("N/A");
        allContributionFrequencyLabels[index].setText("N/A");
        allNumberOfSlotsLabels[index].setText("N/A");
        allPayoutAmountLabels[index].setText("N/A");
        allMessageAreas[index].setText("N/A");
        allRulesAndRegulationAreas[index].setText("N/A");
    }

    private void setAllPanelsToPlaceholder() {
        for (int i = 0; i < paluwaganDisplayPanels.length; i++) {
            setPanelToPlaceholder(i);
        }
    }

    private void clearPaluwaganPanel(int index) {
        if (index >= paluwaganDisplayPanels.length || paluwaganDisplayPanels[index] == null) {
            return;
        }

        allNameLabels[index].setText("");
        allIdLabels[index].setText("");
        allContributionAmountLabels[index].setText("");
        allContributionFrequencyLabels[index].setText("");
        allNumberOfSlotsLabels[index].setText("");
        allPayoutAmountLabels[index].setText("");
        allMessageAreas[index].setText("");
        allRulesAndRegulationAreas[index].setText("");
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
                new A_ContributionSchedulePopup(this, contributionSchedule, planId);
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
                new A_PayoutSchedulePopup(this, payoutSchedule, planId);
            } else {
                JOptionPane.showMessageDialog(this, "Paluwagan plan not found.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error retrieving payout schedule: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void deletePaluwaganPlan(int planId) {
        String deleteActiveQuery = "DELETE FROM paluwagan_active WHERE paluwagan_id = ?";
        try (PreparedStatement activeStmt = connection.prepareStatement(deleteActiveQuery)) {
            activeStmt.setInt(1, planId);
            activeStmt.executeUpdate();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error deleting related active records: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String deletePlanQuery = "DELETE FROM paluwagan_plan WHERE plan_id = ?";
        try (PreparedStatement planStmt = connection.prepareStatement(deletePlanQuery)) {
            planStmt.setInt(1, planId);
            int affectedRows = planStmt.executeUpdate();
            if (affectedRows > 0) {
                displayPaluwaganPlans();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete Paluwagan Plan ID: " + planId + ".", "Deletion Failed", JOptionPane.ERROR_MESSAGE);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error deleting paluwagan plan: " + ex.getMessage(),
                    "Database Error", JOptionPane.ERROR_MESSAGE);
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
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error retrieving slot occupancy: " + ex.getMessage(),
                    "Database Error", JOptionPane.ERROR_MESSAGE);
            return new String[]{"Error: Unable to retrieve slot status."};
        }

        return slotInfo;
    }

    private void showSlotStatus(int planId, String[] slotStatus, int numberOfSlots) {
        new A_SlotStatusPopup(this, slotStatus, planId, numberOfSlots);
    }


    private void removeAllActionListeners(JButton[] buttons, int index) {
        if (index >= 0 && index < buttons.length && buttons[index] != null) {
            ActionListener[] listeners = buttons[index].getActionListeners();
            for (ActionListener al : listeners) {
                buttons[index].removeActionListener(al);
            }
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        maiPanel = new javax.swing.JPanel();
        close1 = new javax.swing.JLabel();
        minimize1 = new javax.swing.JLabel();
        back1 = new javax.swing.JLabel();
        sidePanel1 = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        clientListBtn1 = new javax.swing.JButton();
        paluwaganPlansBtn1 = new javax.swing.JButton();
        releasePayoutBtn1 = new javax.swing.JButton();
        addPlanBtn1 = new javax.swing.JButton();
        signOut1 = new javax.swing.JLabel();
        dashboardBtn = new javax.swing.JButton();
        paluwaganScroll = new javax.swing.JScrollPane();
        paluwaganLists = new javax.swing.JPanel();
        paluwagan1 = new javax.swing.JPanel();
        paluwaganNameDisplay1 = new javax.swing.JLabel();
        viewSlots1 = new javax.swing.JButton();
        deletePlan1 = new javax.swing.JButton();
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
        deletePlan2 = new javax.swing.JButton();
        paluwaganIdDisplay2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jPanel8 = new javax.swing.JPanel();
        contributionScheduleBtn2 = new javax.swing.JButton();
        payoutScheduleBtn2 = new javax.swing.JButton();
        jLabel20 = new javax.swing.JLabel();
        jPanel9 = new javax.swing.JPanel();
        jLabel21 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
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
        deletePlan3 = new javax.swing.JButton();
        paluwaganIdDisplay3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jLabel23 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        jPanel10 = new javax.swing.JPanel();
        contributionScheduleBtn3 = new javax.swing.JButton();
        payoutScheduleBtn3 = new javax.swing.JButton();
        jLabel28 = new javax.swing.JLabel();
        jPanel11 = new javax.swing.JPanel();
        jLabel29 = new javax.swing.JLabel();
        jLabel30 = new javax.swing.JLabel();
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
        deletePlan4 = new javax.swing.JButton();
        paluwaganIdDisplay4 = new javax.swing.JLabel();
        jLabel31 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jLabel32 = new javax.swing.JLabel();
        jLabel33 = new javax.swing.JLabel();
        jLabel34 = new javax.swing.JLabel();
        jLabel35 = new javax.swing.JLabel();
        jLabel36 = new javax.swing.JLabel();
        jPanel12 = new javax.swing.JPanel();
        contributionScheduleBtn4 = new javax.swing.JButton();
        payoutScheduleBtn4 = new javax.swing.JButton();
        jLabel37 = new javax.swing.JLabel();
        jPanel13 = new javax.swing.JPanel();
        jLabel38 = new javax.swing.JLabel();
        jLabel39 = new javax.swing.JLabel();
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
        deletePlan5 = new javax.swing.JButton();
        paluwaganIdDisplay5 = new javax.swing.JLabel();
        jLabel40 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        jLabel41 = new javax.swing.JLabel();
        jLabel42 = new javax.swing.JLabel();
        jLabel43 = new javax.swing.JLabel();
        jLabel44 = new javax.swing.JLabel();
        jLabel45 = new javax.swing.JLabel();
        jPanel14 = new javax.swing.JPanel();
        contributionScheduleBtn5 = new javax.swing.JButton();
        payoutScheduleBtn5 = new javax.swing.JButton();
        jLabel46 = new javax.swing.JLabel();
        jPanel15 = new javax.swing.JPanel();
        jLabel47 = new javax.swing.JLabel();
        jLabel48 = new javax.swing.JLabel();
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
        deletePlan6 = new javax.swing.JButton();
        paluwaganIdDisplay6 = new javax.swing.JLabel();
        jLabel49 = new javax.swing.JLabel();
        jPanel16 = new javax.swing.JPanel();
        jLabel50 = new javax.swing.JLabel();
        jLabel51 = new javax.swing.JLabel();
        jLabel52 = new javax.swing.JLabel();
        jLabel53 = new javax.swing.JLabel();
        jLabel54 = new javax.swing.JLabel();
        jPanel17 = new javax.swing.JPanel();
        contributionScheduleBtn6 = new javax.swing.JButton();
        payoutScheduleBtn6 = new javax.swing.JButton();
        jLabel55 = new javax.swing.JLabel();
        jPanel18 = new javax.swing.JPanel();
        jLabel56 = new javax.swing.JLabel();
        jLabel57 = new javax.swing.JLabel();
        contributionAmountDisplay6 = new javax.swing.JLabel();
        contributionFrequencyDisplay6 = new javax.swing.JLabel();
        payoutAmountDisplay6 = new javax.swing.JLabel();
        numberOfSlotsDisplay6 = new javax.swing.JLabel();
        jScrollPane11 = new javax.swing.JScrollPane();
        messageDisplay6 = new javax.swing.JTextArea();
        jScrollPane12 = new javax.swing.JScrollPane();
        rulesAndRegulationDisplay6 = new javax.swing.JTextArea();
        jLabel58 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(900, 601));
        setUndecorated(true);
        setResizable(false);

        maiPanel.setMaximumSize(new java.awt.Dimension(900, 601));
        maiPanel.setMinimumSize(new java.awt.Dimension(900, 601));
        maiPanel.setPreferredSize(new java.awt.Dimension(900, 601));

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
        paluwaganPlansBtn1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(118, 204, 118), 3));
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
        releasePayoutBtn1.setBorder(null);
        releasePayoutBtn1.setBorderPainted(false);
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
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(addPlanBtn1, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(signOut1, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(9, 9, 9))
        );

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
        viewSlots1.setFont(new java.awt.Font("Segoe UI Light", 0, 14)); // NOI18N
        viewSlots1.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\viewIcon.png")); // NOI18N
        viewSlots1.setText("View Slots");
        viewSlots1.setBorder(null);
        viewSlots1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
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

        deletePlan1.setBackground(new java.awt.Color(255, 102, 102));
        deletePlan1.setFont(new java.awt.Font("Segoe UI Light", 0, 14)); // NOI18N
        deletePlan1.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\deleteIcon.png")); // NOI18N
        deletePlan1.setText("Delete Plan");
        deletePlan1.setBorder(null);
        deletePlan1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        deletePlan1.setIconTextGap(8);
        deletePlan1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                deletePlan1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                deletePlan1MouseExited(evt);
            }
        });
        deletePlan1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deletePlan1ActionPerformed(evt);
            }
        });
        deletePlan1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                deletePlan1KeyPressed(evt);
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
        contributionScheduleBtn1.setFont(new java.awt.Font("Segoe UI Light", 0, 14)); // NOI18N
        contributionScheduleBtn1.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\calendarIcon.png")); // NOI18N
        contributionScheduleBtn1.setText("Contribution Schedule");
        contributionScheduleBtn1.setBorder(null);
        contributionScheduleBtn1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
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
        payoutScheduleBtn1.setFont(new java.awt.Font("Segoe UI Light", 0, 14)); // NOI18N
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
                                .addComponent(deletePlan1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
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
                    .addComponent(deletePlan1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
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
        viewSlots2.setFont(new java.awt.Font("Segoe UI Light", 0, 14)); // NOI18N
        viewSlots2.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\viewIcon.png")); // NOI18N
        viewSlots2.setText("View Slots");
        viewSlots2.setBorder(null);
        viewSlots2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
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

        deletePlan2.setBackground(new java.awt.Color(255, 102, 102));
        deletePlan2.setFont(new java.awt.Font("Segoe UI Light", 0, 14)); // NOI18N
        deletePlan2.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\deleteIcon.png")); // NOI18N
        deletePlan2.setText("Delete Plan");
        deletePlan2.setBorder(null);
        deletePlan2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        deletePlan2.setIconTextGap(8);
        deletePlan2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                deletePlan2MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                deletePlan2MouseExited(evt);
            }
        });
        deletePlan2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deletePlan2ActionPerformed(evt);
            }
        });
        deletePlan2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                deletePlan2KeyPressed(evt);
            }
        });

        paluwaganIdDisplay2.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdDisplay2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        paluwaganIdDisplay2.setText("null");

        jLabel3.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel3.setText("Plan Details");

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

        jLabel16.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel16.setText("Contribution Frequency");

        jLabel17.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel17.setText("Number of Slots");

        jLabel18.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel18.setText("Payout Amount");

        jLabel19.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel19.setText("Schedules");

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
        contributionScheduleBtn2.setFont(new java.awt.Font("Segoe UI Light", 0, 14)); // NOI18N
        contributionScheduleBtn2.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\calendarIcon.png")); // NOI18N
        contributionScheduleBtn2.setText("Contribution Schedule");
        contributionScheduleBtn2.setBorder(null);
        contributionScheduleBtn2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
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
        payoutScheduleBtn2.setFont(new java.awt.Font("Segoe UI Light", 0, 14)); // NOI18N
        payoutScheduleBtn2.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\calendarIcon.png")); // NOI18N
        payoutScheduleBtn2.setText("Payout Schedule");
        payoutScheduleBtn2.setBorder(null);
        payoutScheduleBtn2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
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

        jLabel20.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel20.setText("Remarks");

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

        jLabel21.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel21.setText("Message");

        jLabel22.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel22.setText("Rules & Regulation");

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
                        .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 450, Short.MAX_VALUE))
                    .addGroup(paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(paluwagan2Layout.createSequentialGroup()
                            .addGroup(paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(contributionAmountDisplay2, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel17, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGap(50, 50, 50)
                            .addGroup(paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(payoutAmountDisplay2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel18, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jLabel16, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                                    .addComponent(contributionFrequencyDisplay2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))))
                    .addGroup(paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(jLabel20, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, paluwagan2Layout.createSequentialGroup()
                            .addComponent(contributionScheduleBtn2, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 50, Short.MAX_VALUE)
                            .addComponent(payoutScheduleBtn2, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addComponent(jLabel19, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jPanel8, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(paluwagan2Layout.createSequentialGroup()
                            .addGroup(paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jScrollPane3)
                                .addComponent(jLabel21, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(viewSlots2, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jLabel22, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(deletePlan2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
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
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(paluwagan2Layout.createSequentialGroup()
                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(contributionAmountDisplay2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(paluwagan2Layout.createSequentialGroup()
                        .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(contributionFrequencyDisplay2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(paluwagan2Layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addComponent(jLabel17, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(numberOfSlotsDisplay2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(paluwagan2Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel18, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(payoutAmountDisplay2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(jLabel19, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(contributionScheduleBtn2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(payoutScheduleBtn2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jLabel20, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel21, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel22, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(paluwagan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(viewSlots2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(deletePlan2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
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
        viewSlots3.setFont(new java.awt.Font("Segoe UI Light", 0, 14)); // NOI18N
        viewSlots3.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\viewIcon.png")); // NOI18N
        viewSlots3.setText("View Slots");
        viewSlots3.setBorder(null);
        viewSlots3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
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

        deletePlan3.setBackground(new java.awt.Color(255, 102, 102));
        deletePlan3.setFont(new java.awt.Font("Segoe UI Light", 0, 14)); // NOI18N
        deletePlan3.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\deleteIcon.png")); // NOI18N
        deletePlan3.setText("Delete Plan");
        deletePlan3.setBorder(null);
        deletePlan3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        deletePlan3.setIconTextGap(8);
        deletePlan3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                deletePlan3MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                deletePlan3MouseExited(evt);
            }
        });
        deletePlan3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deletePlan3ActionPerformed(evt);
            }
        });
        deletePlan3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                deletePlan3KeyPressed(evt);
            }
        });

        paluwaganIdDisplay3.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdDisplay3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        paluwaganIdDisplay3.setText("null");

        jLabel4.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel4.setText("Plan Details");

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

        jLabel23.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel23.setText("Contribution Amount");

        jLabel24.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel24.setText("Contribution Frequency");

        jLabel25.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel25.setText("Number of Slots");

        jLabel26.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel26.setText("Payout Amount");

        jLabel27.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel27.setText("Schedules");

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
        contributionScheduleBtn3.setFont(new java.awt.Font("Segoe UI Light", 0, 14)); // NOI18N
        contributionScheduleBtn3.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\calendarIcon.png")); // NOI18N
        contributionScheduleBtn3.setText("Contribution Schedule");
        contributionScheduleBtn3.setBorder(null);
        contributionScheduleBtn3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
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
        payoutScheduleBtn3.setFont(new java.awt.Font("Segoe UI Light", 0, 14)); // NOI18N
        payoutScheduleBtn3.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\calendarIcon.png")); // NOI18N
        payoutScheduleBtn3.setText("Payout Schedule");
        payoutScheduleBtn3.setBorder(null);
        payoutScheduleBtn3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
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

        jLabel28.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel28.setText("Remarks");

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

        jLabel29.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel29.setText("Message");

        jLabel30.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel30.setText("Rules & Regulation");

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
                        .addComponent(jLabel4, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 450, Short.MAX_VALUE))
                    .addGroup(paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(paluwagan3Layout.createSequentialGroup()
                            .addGroup(paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel23, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(contributionAmountDisplay3, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel25, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGap(50, 50, 50)
                            .addGroup(paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(payoutAmountDisplay3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel26, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jLabel24, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                                    .addComponent(contributionFrequencyDisplay3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))))
                    .addGroup(paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(jLabel28, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, paluwagan3Layout.createSequentialGroup()
                            .addComponent(contributionScheduleBtn3, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 50, Short.MAX_VALUE)
                            .addComponent(payoutScheduleBtn3, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addComponent(jLabel27, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jPanel10, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(paluwagan3Layout.createSequentialGroup()
                            .addGroup(paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jScrollPane5)
                                .addComponent(jLabel29, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(viewSlots3, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jLabel30, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(deletePlan3, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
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
                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(paluwagan3Layout.createSequentialGroup()
                        .addComponent(jLabel23, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(contributionAmountDisplay3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(paluwagan3Layout.createSequentialGroup()
                        .addComponent(jLabel24, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(contributionFrequencyDisplay3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(paluwagan3Layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addComponent(jLabel25, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(numberOfSlotsDisplay3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(paluwagan3Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel26, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(payoutAmountDisplay3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(jLabel27, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(contributionScheduleBtn3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(payoutScheduleBtn3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jLabel28, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel29, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel30, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane6, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(paluwagan3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(viewSlots3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(deletePlan3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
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
        viewSlots4.setFont(new java.awt.Font("Segoe UI Light", 0, 14)); // NOI18N
        viewSlots4.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\viewIcon.png")); // NOI18N
        viewSlots4.setText("View Slots");
        viewSlots4.setBorder(null);
        viewSlots4.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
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

        deletePlan4.setBackground(new java.awt.Color(255, 102, 102));
        deletePlan4.setFont(new java.awt.Font("Segoe UI Light", 0, 14)); // NOI18N
        deletePlan4.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\deleteIcon.png")); // NOI18N
        deletePlan4.setText("Delete Plan");
        deletePlan4.setBorder(null);
        deletePlan4.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        deletePlan4.setIconTextGap(8);
        deletePlan4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                deletePlan4MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                deletePlan4MouseExited(evt);
            }
        });
        deletePlan4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deletePlan4ActionPerformed(evt);
            }
        });
        deletePlan4.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                deletePlan4KeyPressed(evt);
            }
        });

        paluwaganIdDisplay4.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdDisplay4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        paluwaganIdDisplay4.setText("null");

        jLabel31.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel31.setText("Plan Details");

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

        jLabel32.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel32.setText("Contribution Amount");

        jLabel33.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel33.setText("Contribution Frequency");

        jLabel34.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel34.setText("Number of Slots");

        jLabel35.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel35.setText("Payout Amount");

        jLabel36.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel36.setText("Schedules");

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
        contributionScheduleBtn4.setFont(new java.awt.Font("Segoe UI Light", 0, 14)); // NOI18N
        contributionScheduleBtn4.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\calendarIcon.png")); // NOI18N
        contributionScheduleBtn4.setText("Contribution Schedule");
        contributionScheduleBtn4.setBorder(null);
        contributionScheduleBtn4.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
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
        payoutScheduleBtn4.setFont(new java.awt.Font("Segoe UI Light", 0, 14)); // NOI18N
        payoutScheduleBtn4.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\calendarIcon.png")); // NOI18N
        payoutScheduleBtn4.setText("Payout Schedule");
        payoutScheduleBtn4.setBorder(null);
        payoutScheduleBtn4.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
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

        jLabel37.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel37.setText("Remarks");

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

        jLabel38.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel38.setText("Message");

        jLabel39.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel39.setText("Rules & Regulation");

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
                        .addComponent(jLabel31, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 450, Short.MAX_VALUE))
                    .addGroup(paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(paluwagan4Layout.createSequentialGroup()
                            .addGroup(paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel32, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(contributionAmountDisplay4, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel34, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGap(50, 50, 50)
                            .addGroup(paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(payoutAmountDisplay4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel35, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jLabel33, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                                    .addComponent(contributionFrequencyDisplay4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))))
                    .addGroup(paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(jLabel37, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, paluwagan4Layout.createSequentialGroup()
                            .addComponent(contributionScheduleBtn4, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 50, Short.MAX_VALUE)
                            .addComponent(payoutScheduleBtn4, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addComponent(jLabel36, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jPanel12, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(paluwagan4Layout.createSequentialGroup()
                            .addGroup(paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jScrollPane7)
                                .addComponent(jLabel38, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(viewSlots4, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jLabel39, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(deletePlan4, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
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
                .addComponent(jLabel31, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(paluwagan4Layout.createSequentialGroup()
                        .addComponent(jLabel32, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(contributionAmountDisplay4, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(paluwagan4Layout.createSequentialGroup()
                        .addComponent(jLabel33, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(contributionFrequencyDisplay4, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(paluwagan4Layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addComponent(jLabel34, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(numberOfSlotsDisplay4, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(paluwagan4Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel35, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(payoutAmountDisplay4, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(jLabel36, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel12, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(contributionScheduleBtn4, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(payoutScheduleBtn4, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jLabel37, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel13, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel38, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel39, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane7, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane8, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(paluwagan4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(viewSlots4, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(deletePlan4, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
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
        viewSlots5.setFont(new java.awt.Font("Segoe UI Light", 0, 14)); // NOI18N
        viewSlots5.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\viewIcon.png")); // NOI18N
        viewSlots5.setText("View Slots");
        viewSlots5.setBorder(null);
        viewSlots5.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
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

        deletePlan5.setBackground(new java.awt.Color(255, 102, 102));
        deletePlan5.setFont(new java.awt.Font("Segoe UI Light", 0, 14)); // NOI18N
        deletePlan5.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\deleteIcon.png")); // NOI18N
        deletePlan5.setText("Delete Plan");
        deletePlan5.setBorder(null);
        deletePlan5.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        deletePlan5.setIconTextGap(8);
        deletePlan5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                deletePlan5MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                deletePlan5MouseExited(evt);
            }
        });
        deletePlan5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deletePlan5ActionPerformed(evt);
            }
        });
        deletePlan5.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                deletePlan5KeyPressed(evt);
            }
        });

        paluwaganIdDisplay5.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdDisplay5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        paluwaganIdDisplay5.setText("null");

        jLabel40.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel40.setText("Plan Details");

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

        jLabel41.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel41.setText("Contribution Amount");

        jLabel42.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel42.setText("Contribution Frequency");

        jLabel43.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel43.setText("Number of Slots");

        jLabel44.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel44.setText("Payout Amount");

        jLabel45.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel45.setText("Schedules");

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
        contributionScheduleBtn5.setFont(new java.awt.Font("Segoe UI Light", 0, 14)); // NOI18N
        contributionScheduleBtn5.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\calendarIcon.png")); // NOI18N
        contributionScheduleBtn5.setText("Contribution Schedule");
        contributionScheduleBtn5.setBorder(null);
        contributionScheduleBtn5.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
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
        payoutScheduleBtn5.setFont(new java.awt.Font("Segoe UI Light", 0, 14)); // NOI18N
        payoutScheduleBtn5.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\calendarIcon.png")); // NOI18N
        payoutScheduleBtn5.setText("Payout Schedule");
        payoutScheduleBtn5.setBorder(null);
        payoutScheduleBtn5.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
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

        jLabel46.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel46.setText("Remarks");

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

        jLabel47.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel47.setText("Message");

        jLabel48.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel48.setText("Rules & Regulation");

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
                        .addComponent(jLabel40, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 450, Short.MAX_VALUE))
                    .addGroup(paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(paluwagan5Layout.createSequentialGroup()
                            .addGroup(paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel41, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(contributionAmountDisplay5, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel43, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGap(50, 50, 50)
                            .addGroup(paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(payoutAmountDisplay5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel44, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jLabel42, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                                    .addComponent(contributionFrequencyDisplay5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))))
                    .addGroup(paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(jLabel46, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, paluwagan5Layout.createSequentialGroup()
                            .addComponent(contributionScheduleBtn5, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 50, Short.MAX_VALUE)
                            .addComponent(payoutScheduleBtn5, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addComponent(jLabel45, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jPanel14, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(paluwagan5Layout.createSequentialGroup()
                            .addGroup(paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jScrollPane9)
                                .addComponent(jLabel47, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(viewSlots5, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jLabel48, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(deletePlan5, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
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
                .addComponent(jLabel40, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(paluwagan5Layout.createSequentialGroup()
                        .addComponent(jLabel41, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(contributionAmountDisplay5, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(paluwagan5Layout.createSequentialGroup()
                        .addComponent(jLabel42, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(contributionFrequencyDisplay5, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(paluwagan5Layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addComponent(jLabel43, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(numberOfSlotsDisplay5, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(paluwagan5Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel44, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(payoutAmountDisplay5, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(jLabel45, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel14, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(contributionScheduleBtn5, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(payoutScheduleBtn5, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jLabel46, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel15, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel47, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel48, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane9, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane10, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(paluwagan5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(viewSlots5, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(deletePlan5, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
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
        viewSlots6.setFont(new java.awt.Font("Segoe UI Light", 0, 14)); // NOI18N
        viewSlots6.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\viewIcon.png")); // NOI18N
        viewSlots6.setText("View Slots");
        viewSlots6.setBorder(null);
        viewSlots6.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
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

        deletePlan6.setBackground(new java.awt.Color(255, 102, 102));
        deletePlan6.setFont(new java.awt.Font("Segoe UI Light", 0, 14)); // NOI18N
        deletePlan6.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\deleteIcon.png")); // NOI18N
        deletePlan6.setText("Delete Plan");
        deletePlan6.setBorder(null);
        deletePlan6.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        deletePlan6.setIconTextGap(8);
        deletePlan6.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                deletePlan6MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                deletePlan6MouseExited(evt);
            }
        });
        deletePlan6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deletePlan6ActionPerformed(evt);
            }
        });
        deletePlan6.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                deletePlan6KeyPressed(evt);
            }
        });

        paluwaganIdDisplay6.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        paluwaganIdDisplay6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        paluwaganIdDisplay6.setText("null");

        jLabel49.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel49.setText("Plan Details");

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

        jLabel50.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel50.setText("Contribution Amount");

        jLabel51.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel51.setText("Contribution Frequency");

        jLabel52.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel52.setText("Number of Slots");

        jLabel53.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel53.setText("Payout Amount");

        jLabel54.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel54.setText("Schedules");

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
        contributionScheduleBtn6.setFont(new java.awt.Font("Segoe UI Light", 0, 14)); // NOI18N
        contributionScheduleBtn6.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\calendarIcon.png")); // NOI18N
        contributionScheduleBtn6.setText("Contribution Schedule");
        contributionScheduleBtn6.setBorder(null);
        contributionScheduleBtn6.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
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
        payoutScheduleBtn6.setFont(new java.awt.Font("Segoe UI Light", 0, 14)); // NOI18N
        payoutScheduleBtn6.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\calendarIcon.png")); // NOI18N
        payoutScheduleBtn6.setText("Payout Schedule");
        payoutScheduleBtn6.setBorder(null);
        payoutScheduleBtn6.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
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

        jLabel55.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        jLabel55.setText("Remarks");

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

        jLabel56.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel56.setText("Message");

        jLabel57.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel57.setText("Rules & Regulation");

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
                        .addComponent(jLabel49, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 450, Short.MAX_VALUE))
                    .addGroup(paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(jPanel16, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(paluwagan6Layout.createSequentialGroup()
                            .addGroup(paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel50, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(contributionAmountDisplay6, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel52, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGap(50, 50, 50)
                            .addGroup(paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(payoutAmountDisplay6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel53, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jLabel51, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                                    .addComponent(contributionFrequencyDisplay6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))))
                    .addGroup(paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(jLabel55, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, paluwagan6Layout.createSequentialGroup()
                            .addComponent(contributionScheduleBtn6, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 50, Short.MAX_VALUE)
                            .addComponent(payoutScheduleBtn6, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addComponent(jLabel54, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jPanel17, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(paluwagan6Layout.createSequentialGroup()
                            .addGroup(paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jScrollPane11)
                                .addComponent(jLabel56, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(viewSlots6, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jLabel57, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(deletePlan6, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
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
                .addComponent(jLabel49, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel16, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(paluwagan6Layout.createSequentialGroup()
                        .addComponent(jLabel50, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(contributionAmountDisplay6, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(paluwagan6Layout.createSequentialGroup()
                        .addComponent(jLabel51, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(contributionFrequencyDisplay6, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(paluwagan6Layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addComponent(jLabel52, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(numberOfSlotsDisplay6, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(paluwagan6Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel53, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(payoutAmountDisplay6, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(jLabel54, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel17, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(contributionScheduleBtn6, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(payoutScheduleBtn6, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jLabel55, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel18, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel56, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel57, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane11, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane12, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(paluwagan6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(viewSlots6, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(deletePlan6, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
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

        jLabel58.setFont(new java.awt.Font("Segoe UI Black", 0, 36)); // NOI18N
        jLabel58.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel58.setText("Paluwagan Plans");

        javax.swing.GroupLayout maiPanelLayout = new javax.swing.GroupLayout(maiPanel);
        maiPanel.setLayout(maiPanelLayout);
        maiPanelLayout.setHorizontalGroup(
            maiPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(maiPanelLayout.createSequentialGroup()
                .addComponent(sidePanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(maiPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(maiPanelLayout.createSequentialGroup()
                        .addComponent(jLabel58, javax.swing.GroupLayout.PREFERRED_SIZE, 410, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 151, Short.MAX_VALUE)
                        .addComponent(back1, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(minimize1, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(close1, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(paluwaganScroll, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addContainerGap())
        );
        maiPanelLayout.setVerticalGroup(
            maiPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, maiPanelLayout.createSequentialGroup()
                .addGroup(maiPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(sidePanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(maiPanelLayout.createSequentialGroup()
                        .addGroup(maiPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, maiPanelLayout.createSequentialGroup()
                                .addGroup(maiPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(close1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(minimize1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                                    .addComponent(back1, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18))
                            .addGroup(maiPanelLayout.createSequentialGroup()
                                .addComponent(jLabel58, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                        .addComponent(paluwaganScroll, javax.swing.GroupLayout.PREFERRED_SIZE, 532, javax.swing.GroupLayout.PREFERRED_SIZE)))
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
            .addComponent(maiPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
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

    private void viewSlots1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_viewSlots1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_viewSlots1ActionPerformed

    private void viewSlots1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_viewSlots1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_viewSlots1KeyPressed

    private void deletePlan1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deletePlan1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_deletePlan1ActionPerformed

    private void deletePlan1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_deletePlan1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_deletePlan1KeyPressed

    private void contributionScheduleBtn1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_contributionScheduleBtn1ActionPerformed

    }//GEN-LAST:event_contributionScheduleBtn1ActionPerformed

    private void payoutScheduleBtn1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_payoutScheduleBtn1ActionPerformed

    }//GEN-LAST:event_payoutScheduleBtn1ActionPerformed

    private void contributionScheduleBtn1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_contributionScheduleBtn1MouseEntered
        contributionScheduleBtn1.setBackground(new Color(88, 174, 88));
    }//GEN-LAST:event_contributionScheduleBtn1MouseEntered

    private void contributionScheduleBtn1MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_contributionScheduleBtn1MouseExited
        contributionScheduleBtn1.setBackground(new Color(118,204,118));
    }//GEN-LAST:event_contributionScheduleBtn1MouseExited

    private void payoutScheduleBtn1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_payoutScheduleBtn1MouseEntered
        payoutScheduleBtn1.setBackground(new Color(72, 72, 225));
    }//GEN-LAST:event_payoutScheduleBtn1MouseEntered

    private void payoutScheduleBtn1MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_payoutScheduleBtn1MouseExited
        payoutScheduleBtn1.setBackground(new Color(102,102,255));
    }//GEN-LAST:event_payoutScheduleBtn1MouseExited

    private void viewSlots1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_viewSlots1MouseEntered
        viewSlots1.setBackground(new Color(88, 174, 88));
    }//GEN-LAST:event_viewSlots1MouseEntered

    private void viewSlots1MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_viewSlots1MouseExited
        viewSlots1.setBackground(new Color(118,204,118));
    }//GEN-LAST:event_viewSlots1MouseExited

    private void deletePlan1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_deletePlan1MouseEntered
        deletePlan1.setBackground(new Color(225, 72, 72));
    }//GEN-LAST:event_deletePlan1MouseEntered

    private void deletePlan1MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_deletePlan1MouseExited
        deletePlan1.setBackground(new Color(255,102,102));
    }//GEN-LAST:event_deletePlan1MouseExited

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

    private void deletePlan2MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_deletePlan2MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_deletePlan2MouseEntered

    private void deletePlan2MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_deletePlan2MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_deletePlan2MouseExited

    private void deletePlan2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deletePlan2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_deletePlan2ActionPerformed

    private void deletePlan2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_deletePlan2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_deletePlan2KeyPressed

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

    private void deletePlan3MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_deletePlan3MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_deletePlan3MouseEntered

    private void deletePlan3MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_deletePlan3MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_deletePlan3MouseExited

    private void deletePlan3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deletePlan3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_deletePlan3ActionPerformed

    private void deletePlan3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_deletePlan3KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_deletePlan3KeyPressed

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

    private void deletePlan4MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_deletePlan4MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_deletePlan4MouseEntered

    private void deletePlan4MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_deletePlan4MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_deletePlan4MouseExited

    private void deletePlan4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deletePlan4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_deletePlan4ActionPerformed

    private void deletePlan4KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_deletePlan4KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_deletePlan4KeyPressed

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

    private void deletePlan5MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_deletePlan5MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_deletePlan5MouseEntered

    private void deletePlan5MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_deletePlan5MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_deletePlan5MouseExited

    private void deletePlan5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deletePlan5ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_deletePlan5ActionPerformed

    private void deletePlan5KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_deletePlan5KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_deletePlan5KeyPressed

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

    private void deletePlan6MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_deletePlan6MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_deletePlan6MouseEntered

    private void deletePlan6MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_deletePlan6MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_deletePlan6MouseExited

    private void deletePlan6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deletePlan6ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_deletePlan6ActionPerformed

    private void deletePlan6KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_deletePlan6KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_deletePlan6KeyPressed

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

    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new A_PaluwaganPlans().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addPlanBtn1;
    private javax.swing.JLabel back1;
    private javax.swing.JButton clientListBtn1;
    private javax.swing.JLabel close1;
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
    private javax.swing.JButton dashboardBtn;
    private javax.swing.JButton deletePlan1;
    private javax.swing.JButton deletePlan2;
    private javax.swing.JButton deletePlan3;
    private javax.swing.JButton deletePlan4;
    private javax.swing.JButton deletePlan5;
    private javax.swing.JButton deletePlan6;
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
    private javax.swing.JLabel jLabel58;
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
    private javax.swing.JLabel minimize1;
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
    private javax.swing.JButton paluwaganPlansBtn1;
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
    private javax.swing.JButton releasePayoutBtn1;
    private javax.swing.JTextArea rulesAndRegulationDisplay1;
    private javax.swing.JTextArea rulesAndRegulationDisplay2;
    private javax.swing.JTextArea rulesAndRegulationDisplay3;
    private javax.swing.JTextArea rulesAndRegulationDisplay4;
    private javax.swing.JTextArea rulesAndRegulationDisplay5;
    private javax.swing.JTextArea rulesAndRegulationDisplay6;
    private javax.swing.JPanel sidePanel1;
    private javax.swing.JLabel signOut1;
    private javax.swing.JButton viewSlots1;
    private javax.swing.JButton viewSlots2;
    private javax.swing.JButton viewSlots3;
    private javax.swing.JButton viewSlots4;
    private javax.swing.JButton viewSlots5;
    private javax.swing.JButton viewSlots6;
    // End of variables declaration//GEN-END:variables
}
