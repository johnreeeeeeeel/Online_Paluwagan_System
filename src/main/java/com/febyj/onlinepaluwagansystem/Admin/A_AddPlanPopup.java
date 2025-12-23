package com.febyj.onlinepaluwagansystem.Admin;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Random;
import javax.swing.BorderFactory;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.border.Border;

public class A_AddPlanPopup extends JDialog {

    private A_Dashboard parentFrame;
    private Connection connection;
    private int pressedX, pressedY;
    private JComponent glassPane;

    public A_AddPlanPopup() {
        initComponents();
    }

    public A_AddPlanPopup(A_Dashboard parent, Connection connection) {
        super(parent, true);
        this.parentFrame = parent;
        this.connection = connection;

        setUndecorated(true);
        initComponents();
        CustomizeFields();
        setSize(new Dimension(350, 520)); 
        setLocationRelativeTo(parent);

        // GLASSPANE
        glassPane = new JComponent() {
            @Override
            protected void paintComponent(Graphics g) {
                g.setColor(new Color(0, 0, 0, 150));
                g.fillRect(0, 0, 900, 603);
            }
        };
        glassPane.setOpaque(false);

        // GLASSPANE VISIBLE
        if (parentFrame != null) {
            parentFrame.setGlassPane(glassPane);
            parentFrame.getGlassPane().setVisible(true);
            parentFrame.setEnabled(false);
        }

        // HIDE POPUP WHEN CLOSED
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                if (parentFrame != null) {
                    parentFrame.setEnabled(true);
                    parentFrame.getGlassPane().setVisible(false);
                    parentFrame.toFront();
                }
            }
        });

        setVisible(true);
    }
    
    private void customizeComponent(JComponent component) {
        Border padding = BorderFactory.createEmptyBorder(5, 10, 5, 10);
        component.setBorder(padding);
        component.setOpaque(true);
    }

    public void CustomizeFields() {
        customizeComponent(planNameField);
        customizeComponent(contributionamountField);
        customizeComponent(payoutAmountField);
        customizeComponent(bdoAccountNameInput);
        customizeComponent(bdoAccountNumberInput);
        customizeComponent(bpiAccountNameInput1);
        customizeComponent(bpiAccountNumberInput1);
        customizeComponent(landbankAccountNameInput2);
        customizeComponent(landbankAccountNumberInput2);
        customizeComponent(gcashAccountNameInput3);
        customizeComponent(gcashAccountNumberInput3);
        customizeComponent(mayaAccountNameInput4);
        customizeComponent(mayaAccountNumberInput4);
        customizeComponent(messageField);
        customizeComponent(rulesField);

        // Default values
        bdoAccountNameInput.setText("Johnrel Malbino");
        bdoAccountNameInput.setEditable(false);
        bdoAccountNameInput.setFocusable(false);

        bdoAccountNumberInput.setText("0012345678");
        bdoAccountNumberInput.setEditable(false);
        bdoAccountNumberInput.setFocusable(false);

        bpiAccountNameInput1.setText("Johnrel Malbino");
        bpiAccountNameInput1.setEditable(false);
        bpiAccountNameInput1.setFocusable(false);

        bpiAccountNumberInput1.setText("1234567890");
        bpiAccountNumberInput1.setEditable(false);
        bpiAccountNumberInput1.setFocusable(false);

        landbankAccountNameInput2.setText("Johnrel Malbino");
        landbankAccountNameInput2.setEditable(false);
        landbankAccountNameInput2.setFocusable(false);

        landbankAccountNumberInput2.setText("0123456789");
        landbankAccountNumberInput2.setEditable(false);
        landbankAccountNumberInput2.setFocusable(false);

        gcashAccountNameInput3.setText("Johnrel Malbino");
        gcashAccountNameInput3.setEditable(false);
        gcashAccountNameInput3.setFocusable(false);

        gcashAccountNumberInput3.setText("09728819231");
        gcashAccountNumberInput3.setEditable(false);
        gcashAccountNumberInput3.setFocusable(false);

        mayaAccountNameInput4.setText("Johnrel Malbino");
        mayaAccountNameInput4.setEditable(false);
        mayaAccountNameInput4.setFocusable(false);

        mayaAccountNumberInput4.setText("09727219121");
        mayaAccountNumberInput4.setEditable(false);
        mayaAccountNumberInput4.setFocusable(false);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainPanel = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        close1 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jPanel2 = new javax.swing.JPanel();
        scheduleLabel = new javax.swing.JLabel();
        contributionLabel = new javax.swing.JLabel();
        planNameLabel = new javax.swing.JLabel();
        planNameField = new javax.swing.JTextField();
        contributionDetailsLabel = new javax.swing.JLabel();
        frequencyLabel = new javax.swing.JLabel();
        contributionfrequencyField = new javax.swing.JComboBox<>();
        contributionamountField = new javax.swing.JTextField();
        amountLabel = new javax.swing.JLabel();
        numberSlotsLabel = new javax.swing.JLabel();
        numberSlotField = new javax.swing.JComboBox<>();
        contributionSchedule3 = new com.toedter.calendar.JDateChooser();
        contributionSchedule11 = new com.toedter.calendar.JDateChooser();
        schedulebySlotsLabel13 = new javax.swing.JLabel();
        schedulebySlotsLabel14 = new javax.swing.JLabel();
        contributionSchedule2 = new com.toedter.calendar.JDateChooser();
        schedulebySlotsLabel15 = new javax.swing.JLabel();
        schedulebySlotsLabel16 = new javax.swing.JLabel();
        schedulebySlotsLabel17 = new javax.swing.JLabel();
        contributionSchedule8 = new com.toedter.calendar.JDateChooser();
        contributionSchedule1 = new com.toedter.calendar.JDateChooser();
        contributionSchedule10 = new com.toedter.calendar.JDateChooser();
        contributionSchedule7 = new com.toedter.calendar.JDateChooser();
        contributionSchedule5 = new com.toedter.calendar.JDateChooser();
        schedulebySlotsLabel18 = new javax.swing.JLabel();
        schedulebySlotsLabel19 = new javax.swing.JLabel();
        schedulebySlotsLabel20 = new javax.swing.JLabel();
        schedulebySlotsLabel21 = new javax.swing.JLabel();
        contributionSchedule4 = new com.toedter.calendar.JDateChooser();
        contributionSchedule9 = new com.toedter.calendar.JDateChooser();
        schedulebySlotsLabel22 = new javax.swing.JLabel();
        contributionSchedBySlots = new javax.swing.JLabel();
        contributionSchedule6 = new com.toedter.calendar.JDateChooser();
        contributionSchedule12 = new com.toedter.calendar.JDateChooser();
        schedulebySlotsLabel24 = new javax.swing.JLabel();
        schedulebySlotsLabel25 = new javax.swing.JLabel();
        accountName1 = new javax.swing.JLabel();
        bdoLabel1 = new javax.swing.JLabel();
        accountNumber1 = new javax.swing.JLabel();
        bpiAccountNumberInput1 = new javax.swing.JTextField();
        payoutSlot9 = new com.toedter.calendar.JDateChooser();
        bdoLabel2 = new javax.swing.JLabel();
        schedulebySlotsLabel9 = new javax.swing.JLabel();
        accountName2 = new javax.swing.JLabel();
        payoutSlot10 = new com.toedter.calendar.JDateChooser();
        landbankAccountNameInput2 = new javax.swing.JTextField();
        schedulebySlotsLabel10 = new javax.swing.JLabel();
        landbankAccountNumberInput2 = new javax.swing.JTextField();
        payoutSlot11 = new com.toedter.calendar.JDateChooser();
        accountNumber2 = new javax.swing.JLabel();
        payoutSlot12 = new com.toedter.calendar.JDateChooser();
        gcashAccountNumberInput3 = new javax.swing.JTextField();
        payoutSlot6 = new com.toedter.calendar.JDateChooser();
        schedulebySlotsLabel11 = new javax.swing.JLabel();
        schedulebySlotsLabel12 = new javax.swing.JLabel();
        payoutDetailsLabel = new javax.swing.JLabel();
        payoutAmountLabel = new javax.swing.JLabel();
        payoutAmountField = new javax.swing.JTextField();
        accountNumber3 = new javax.swing.JLabel();
        schedulebySlotsLabel = new javax.swing.JLabel();
        gcashAccountNameInput3 = new javax.swing.JTextField();
        transactionLabel = new javax.swing.JLabel();
        accountName3 = new javax.swing.JLabel();
        bdoLabel3 = new javax.swing.JLabel();
        mayaAccountNameInput4 = new javax.swing.JTextField();
        accountName4 = new javax.swing.JLabel();
        bdoLabel4 = new javax.swing.JLabel();
        mayaAccountNumberInput4 = new javax.swing.JTextField();
        accountNumber4 = new javax.swing.JLabel();
        schedulebySlotsLabel1 = new javax.swing.JLabel();
        payoutSlot1 = new com.toedter.calendar.JDateChooser();
        payoutSlot2 = new com.toedter.calendar.JDateChooser();
        schedulebySlotsLabel2 = new javax.swing.JLabel();
        schedulebySlotsLabel3 = new javax.swing.JLabel();
        payoutSlot3 = new com.toedter.calendar.JDateChooser();
        bdoLabel = new javax.swing.JLabel();
        schedulebySlotsLabel4 = new javax.swing.JLabel();
        bdoAccountNameInput = new javax.swing.JTextField();
        payoutSlot4 = new com.toedter.calendar.JDateChooser();
        accountName = new javax.swing.JLabel();
        payoutSlot5 = new com.toedter.calendar.JDateChooser();
        accountNumber = new javax.swing.JLabel();
        schedulebySlotsLabel5 = new javax.swing.JLabel();
        bdoAccountNumberInput = new javax.swing.JTextField();
        schedulebySlotsLabel6 = new javax.swing.JLabel();
        bpiAccountNameInput1 = new javax.swing.JTextField();
        payoutSlot7 = new com.toedter.calendar.JDateChooser();
        schedulebySlotsLabel7 = new javax.swing.JLabel();
        payoutSlot8 = new com.toedter.calendar.JDateChooser();
        schedulebySlotsLabel8 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        messageField = new javax.swing.JTextArea();
        messageLabel = new javax.swing.JLabel();
        rulesLabel = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        rulesField = new javax.swing.JTextArea();
        addPlanNowBtn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        setMinimumSize(new java.awt.Dimension(350, 200));
        addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseDragged(java.awt.event.MouseEvent evt) {
                formMouseDragged(evt);
            }
        });
        addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                formMouseClicked(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt) {
                formMousePressed(evt);
            }
        });

        mainPanel.setBackground(new java.awt.Color(250, 250, 250));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseDragged(java.awt.event.MouseEvent evt) {
                jPanel1MouseDragged(evt);
            }
        });
        jPanel1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jPanel1MouseEntered(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt) {
                jPanel1MousePressed(evt);
            }
        });

        close1.setBackground(new java.awt.Color(255, 255, 255));
        close1.setFont(new java.awt.Font("Sans Serif Collection", 1, 14)); // NOI18N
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

        jLabel1.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel1.setText("Add Paluwagan Plan");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 275, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 35, Short.MAX_VALUE)
                .addComponent(close1, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 13, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(close1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jScrollPane1.setBorder(null);
        jScrollPane1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane1.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        jPanel2.setBackground(new java.awt.Color(250, 250, 250));

        scheduleLabel.setFont(new java.awt.Font("Segoe UI Black", 0, 36)); // NOI18N
        scheduleLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        scheduleLabel.setText("PLAN");

        contributionLabel.setFont(new java.awt.Font("Segoe UI Black", 0, 24)); // NOI18N
        contributionLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        contributionLabel.setText("A D D");

        planNameLabel.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        planNameLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        planNameLabel.setText("Plan Name");

        planNameField.setBackground(new java.awt.Color(240, 240, 240));
        planNameField.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        planNameField.setBorder(null);
        planNameField.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        planNameField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                planNameFieldActionPerformed(evt);
            }
        });

        contributionDetailsLabel.setFont(new java.awt.Font("Segoe UI Semibold", 1, 14)); // NOI18N
        contributionDetailsLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        contributionDetailsLabel.setText("Contribution Details");

        frequencyLabel.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        frequencyLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        frequencyLabel.setText("Frequency");

        contributionfrequencyField.setBackground(new java.awt.Color(244, 244, 244));
        contributionfrequencyField.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        contributionfrequencyField.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-Select Item-", "Weekly", "Bi-Monthly", "Monthly" }));
        contributionfrequencyField.setBorder(null);
        contributionfrequencyField.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        contributionfrequencyField.setFocusable(false);

        contributionamountField.setBackground(new java.awt.Color(240, 240, 240));
        contributionamountField.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        contributionamountField.setBorder(null);
        contributionamountField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                contributionamountFieldActionPerformed(evt);
            }
        });
        contributionamountField.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                contributionamountFieldKeyTyped(evt);
            }
        });

        amountLabel.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        amountLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        amountLabel.setText("Amount");

        numberSlotsLabel.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        numberSlotsLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        numberSlotsLabel.setText("Number of Slots");

        numberSlotField.setBackground(new java.awt.Color(244, 244, 244));
        numberSlotField.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        numberSlotField.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-Select Item-", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12" }));
        numberSlotField.setBorder(null);
        numberSlotField.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        numberSlotField.setFocusable(false);

        contributionSchedule3.setBackground(new java.awt.Color(244, 244, 244));
        contributionSchedule3.setFocusable(false);
        contributionSchedule3.setOpaque(false);

        contributionSchedule11.setBackground(new java.awt.Color(244, 244, 244));
        contributionSchedule11.setFocusable(false);
        contributionSchedule11.setOpaque(false);

        schedulebySlotsLabel13.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        schedulebySlotsLabel13.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        schedulebySlotsLabel13.setText("4th Contribution");

        schedulebySlotsLabel14.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        schedulebySlotsLabel14.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        schedulebySlotsLabel14.setText("2nd Contribution");

        contributionSchedule2.setBackground(new java.awt.Color(244, 244, 244));
        contributionSchedule2.setFocusable(false);
        contributionSchedule2.setOpaque(false);

        schedulebySlotsLabel15.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        schedulebySlotsLabel15.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        schedulebySlotsLabel15.setText("3rd Contribution");

        schedulebySlotsLabel16.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        schedulebySlotsLabel16.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        schedulebySlotsLabel16.setText("10th Contribution");

        schedulebySlotsLabel17.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        schedulebySlotsLabel17.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        schedulebySlotsLabel17.setText("5th Contribution");

        contributionSchedule8.setBackground(new java.awt.Color(244, 244, 244));
        contributionSchedule8.setFocusable(false);
        contributionSchedule8.setOpaque(false);

        contributionSchedule1.setBackground(new java.awt.Color(244, 244, 244));
        contributionSchedule1.setFocusable(false);
        contributionSchedule1.setOpaque(false);

        contributionSchedule10.setBackground(new java.awt.Color(244, 244, 244));
        contributionSchedule10.setFocusable(false);
        contributionSchedule10.setOpaque(false);

        contributionSchedule7.setBackground(new java.awt.Color(244, 244, 244));
        contributionSchedule7.setFocusable(false);
        contributionSchedule7.setOpaque(false);

        contributionSchedule5.setBackground(new java.awt.Color(244, 244, 244));
        contributionSchedule5.setFocusable(false);
        contributionSchedule5.setOpaque(false);

        schedulebySlotsLabel18.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        schedulebySlotsLabel18.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        schedulebySlotsLabel18.setText("9th Contribution");

        schedulebySlotsLabel19.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        schedulebySlotsLabel19.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        schedulebySlotsLabel19.setText("1st Contribution");

        schedulebySlotsLabel20.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        schedulebySlotsLabel20.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        schedulebySlotsLabel20.setText("8th Contribution");

        schedulebySlotsLabel21.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        schedulebySlotsLabel21.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        schedulebySlotsLabel21.setText("11th Contribution");

        contributionSchedule4.setBackground(new java.awt.Color(244, 244, 244));
        contributionSchedule4.setFocusable(false);
        contributionSchedule4.setOpaque(false);

        contributionSchedule9.setBackground(new java.awt.Color(244, 244, 244));
        contributionSchedule9.setFocusable(false);
        contributionSchedule9.setOpaque(false);

        schedulebySlotsLabel22.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        schedulebySlotsLabel22.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        schedulebySlotsLabel22.setText("7th Contribution");

        contributionSchedBySlots.setFont(new java.awt.Font("Segoe UI Semibold", 1, 14)); // NOI18N
        contributionSchedBySlots.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        contributionSchedBySlots.setText("Contribution Schedule");

        contributionSchedule6.setBackground(new java.awt.Color(244, 244, 244));
        contributionSchedule6.setFocusable(false);
        contributionSchedule6.setOpaque(false);

        contributionSchedule12.setBackground(new java.awt.Color(244, 244, 244));
        contributionSchedule12.setFocusable(false);
        contributionSchedule12.setOpaque(false);

        schedulebySlotsLabel24.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        schedulebySlotsLabel24.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        schedulebySlotsLabel24.setText("12th Contribution");

        schedulebySlotsLabel25.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        schedulebySlotsLabel25.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        schedulebySlotsLabel25.setText("6th Contribution");

        accountName1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        accountName1.setText("Account Name");

        bdoLabel1.setFont(new java.awt.Font("Segoe UI Semibold", 1, 14)); // NOI18N
        bdoLabel1.setText("BPI");

        accountNumber1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        accountNumber1.setText("Account Number");

        bpiAccountNumberInput1.setBackground(new java.awt.Color(240, 240, 240));
        bpiAccountNumberInput1.setBorder(null);
        bpiAccountNumberInput1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bpiAccountNumberInput1ActionPerformed(evt);
            }
        });

        payoutSlot9.setBackground(new java.awt.Color(244, 244, 244));
        payoutSlot9.setFocusable(false);
        payoutSlot9.setOpaque(false);

        bdoLabel2.setFont(new java.awt.Font("Segoe UI Semibold", 1, 14)); // NOI18N
        bdoLabel2.setText("LandBank");

        schedulebySlotsLabel9.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        schedulebySlotsLabel9.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        schedulebySlotsLabel9.setText("Slot 10");

        accountName2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        accountName2.setText("Account Name");

        payoutSlot10.setBackground(new java.awt.Color(244, 244, 244));
        payoutSlot10.setFocusable(false);
        payoutSlot10.setOpaque(false);

        landbankAccountNameInput2.setBackground(new java.awt.Color(240, 240, 240));
        landbankAccountNameInput2.setBorder(null);
        landbankAccountNameInput2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                landbankAccountNameInput2ActionPerformed(evt);
            }
        });

        schedulebySlotsLabel10.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        schedulebySlotsLabel10.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        schedulebySlotsLabel10.setText("Slot 11");

        landbankAccountNumberInput2.setBackground(new java.awt.Color(240, 240, 240));
        landbankAccountNumberInput2.setBorder(null);
        landbankAccountNumberInput2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                landbankAccountNumberInput2ActionPerformed(evt);
            }
        });

        payoutSlot11.setBackground(new java.awt.Color(244, 244, 244));
        payoutSlot11.setFocusable(false);
        payoutSlot11.setOpaque(false);

        accountNumber2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        accountNumber2.setText("Account Number");

        payoutSlot12.setBackground(new java.awt.Color(244, 244, 244));
        payoutSlot12.setFocusable(false);
        payoutSlot12.setOpaque(false);

        gcashAccountNumberInput3.setBackground(new java.awt.Color(240, 240, 240));
        gcashAccountNumberInput3.setBorder(null);
        gcashAccountNumberInput3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                gcashAccountNumberInput3ActionPerformed(evt);
            }
        });

        payoutSlot6.setBackground(new java.awt.Color(244, 244, 244));
        payoutSlot6.setFocusable(false);
        payoutSlot6.setOpaque(false);

        schedulebySlotsLabel11.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        schedulebySlotsLabel11.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        schedulebySlotsLabel11.setText("Slot 6");

        schedulebySlotsLabel12.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        schedulebySlotsLabel12.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        schedulebySlotsLabel12.setText("Slot 12");

        payoutDetailsLabel.setFont(new java.awt.Font("Segoe UI Semibold", 1, 14)); // NOI18N
        payoutDetailsLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        payoutDetailsLabel.setText("Payout Details");

        payoutAmountLabel.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        payoutAmountLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        payoutAmountLabel.setText("Amount");

        payoutAmountField.setBackground(new java.awt.Color(240, 240, 240));
        payoutAmountField.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        payoutAmountField.setBorder(null);
        payoutAmountField.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                payoutAmountFieldKeyTyped(evt);
            }
        });

        accountNumber3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        accountNumber3.setText("Account Number");

        schedulebySlotsLabel.setFont(new java.awt.Font("Segoe UI Semibold", 1, 14)); // NOI18N
        schedulebySlotsLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        schedulebySlotsLabel.setText("Payout Schedule By Slots");

        gcashAccountNameInput3.setBackground(new java.awt.Color(240, 240, 240));
        gcashAccountNameInput3.setBorder(null);
        gcashAccountNameInput3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                gcashAccountNameInput3ActionPerformed(evt);
            }
        });

        transactionLabel.setFont(new java.awt.Font("Segoe UI Semibold", 1, 14)); // NOI18N
        transactionLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        transactionLabel.setText("Transaction Method");

        accountName3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        accountName3.setText("Account Name");

        bdoLabel3.setFont(new java.awt.Font("Segoe UI Semibold", 1, 14)); // NOI18N
        bdoLabel3.setText("GCash");

        mayaAccountNameInput4.setBackground(new java.awt.Color(240, 240, 240));
        mayaAccountNameInput4.setBorder(null);
        mayaAccountNameInput4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mayaAccountNameInput4ActionPerformed(evt);
            }
        });

        accountName4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        accountName4.setText("Account Name");

        bdoLabel4.setFont(new java.awt.Font("Segoe UI Semibold", 1, 14)); // NOI18N
        bdoLabel4.setText("Maya");

        mayaAccountNumberInput4.setBackground(new java.awt.Color(240, 240, 240));
        mayaAccountNumberInput4.setBorder(null);
        mayaAccountNumberInput4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mayaAccountNumberInput4ActionPerformed(evt);
            }
        });

        accountNumber4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        accountNumber4.setText("Account Number");

        schedulebySlotsLabel1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        schedulebySlotsLabel1.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        schedulebySlotsLabel1.setText("Slot 1");

        payoutSlot1.setBackground(new java.awt.Color(244, 244, 244));
        payoutSlot1.setFocusable(false);
        payoutSlot1.setOpaque(false);

        payoutSlot2.setBackground(new java.awt.Color(244, 244, 244));
        payoutSlot2.setFocusable(false);
        payoutSlot2.setOpaque(false);

        schedulebySlotsLabel2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        schedulebySlotsLabel2.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        schedulebySlotsLabel2.setText("Slot 2");

        schedulebySlotsLabel3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        schedulebySlotsLabel3.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        schedulebySlotsLabel3.setText("Slot 3");

        payoutSlot3.setBackground(new java.awt.Color(244, 244, 244));
        payoutSlot3.setFocusable(false);
        payoutSlot3.setOpaque(false);

        bdoLabel.setFont(new java.awt.Font("Segoe UI Semibold", 1, 14)); // NOI18N
        bdoLabel.setText("BDO");

        schedulebySlotsLabel4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        schedulebySlotsLabel4.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        schedulebySlotsLabel4.setText("Slot 4");

        bdoAccountNameInput.setBackground(new java.awt.Color(240, 240, 240));
        bdoAccountNameInput.setBorder(null);
        bdoAccountNameInput.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bdoAccountNameInputActionPerformed(evt);
            }
        });

        payoutSlot4.setBackground(new java.awt.Color(244, 244, 244));
        payoutSlot4.setFocusable(false);
        payoutSlot4.setOpaque(false);

        accountName.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        accountName.setText("Account Name");

        payoutSlot5.setBackground(new java.awt.Color(244, 244, 244));
        payoutSlot5.setFocusable(false);
        payoutSlot5.setOpaque(false);

        accountNumber.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        accountNumber.setText("Account Number");

        schedulebySlotsLabel5.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        schedulebySlotsLabel5.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        schedulebySlotsLabel5.setText("Slot 5");

        bdoAccountNumberInput.setBackground(new java.awt.Color(240, 240, 240));
        bdoAccountNumberInput.setBorder(null);
        bdoAccountNumberInput.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bdoAccountNumberInputActionPerformed(evt);
            }
        });

        schedulebySlotsLabel6.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        schedulebySlotsLabel6.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        schedulebySlotsLabel6.setText("Slot 7");

        bpiAccountNameInput1.setBackground(new java.awt.Color(240, 240, 240));
        bpiAccountNameInput1.setBorder(null);
        bpiAccountNameInput1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bpiAccountNameInput1ActionPerformed(evt);
            }
        });

        payoutSlot7.setBackground(new java.awt.Color(244, 244, 244));
        payoutSlot7.setFocusable(false);
        payoutSlot7.setOpaque(false);

        schedulebySlotsLabel7.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        schedulebySlotsLabel7.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        schedulebySlotsLabel7.setText("Slot 8");

        payoutSlot8.setBackground(new java.awt.Color(244, 244, 244));
        payoutSlot8.setFocusable(false);
        payoutSlot8.setOpaque(false);

        schedulebySlotsLabel8.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        schedulebySlotsLabel8.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        schedulebySlotsLabel8.setText("Slot 9");

        jScrollPane2.setBorder(null);
        jScrollPane2.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane2.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        messageField.setBackground(new java.awt.Color(240, 240, 240));
        messageField.setColumns(1);
        messageField.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        messageField.setLineWrap(true);
        messageField.setRows(8);
        messageField.setTabSize(0);
        messageField.setBorder(null);
        jScrollPane2.setViewportView(messageField);

        messageLabel.setFont(new java.awt.Font("Segoe UI Semibold", 1, 14)); // NOI18N
        messageLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        messageLabel.setText("Message");

        rulesLabel.setFont(new java.awt.Font("Segoe UI Semibold", 1, 14)); // NOI18N
        rulesLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        rulesLabel.setText("Rules and Regulation");

        jScrollPane3.setBorder(null);
        jScrollPane3.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane3.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        rulesField.setBackground(new java.awt.Color(240, 240, 240));
        rulesField.setColumns(1);
        rulesField.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        rulesField.setLineWrap(true);
        rulesField.setRows(8);
        rulesField.setTabSize(0);
        rulesField.setBorder(null);
        jScrollPane3.setViewportView(rulesField);

        addPlanNowBtn.setBackground(new java.awt.Color(118, 204, 118));
        addPlanNowBtn.setFont(new java.awt.Font("Segoe UI Semibold", 1, 14)); // NOI18N
        addPlanNowBtn.setText("ADD PLAN NOW");
        addPlanNowBtn.setBorder(null);
        addPlanNowBtn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        addPlanNowBtn.setFocusPainted(false);
        addPlanNowBtn.setFocusable(false);
        addPlanNowBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                addPlanNowBtnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                addPlanNowBtnMouseExited(evt);
            }
        });
        addPlanNowBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addPlanNowBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(numberSlotsLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 325, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(98, 98, 98)
                                .addComponent(numberSlotField, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(payoutAmountLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(schedulebySlotsLabel11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(payoutSlot6, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(26, 26, 26)
                                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(schedulebySlotsLabel12, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(payoutSlot12, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                                .addComponent(schedulebySlotsLabel5, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(payoutSlot4, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE)
                                                .addComponent(schedulebySlotsLabel4, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(payoutSlot3, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(schedulebySlotsLabel3, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(payoutSlot2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(schedulebySlotsLabel2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(schedulebySlotsLabel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(payoutSlot1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                            .addComponent(payoutSlot5, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                            .addComponent(schedulebySlotsLabel7, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(payoutSlot8, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE)
                                            .addComponent(schedulebySlotsLabel6, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(schedulebySlotsLabel10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(payoutSlot10, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(schedulebySlotsLabel9, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(schedulebySlotsLabel8, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(payoutSlot9, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(payoutSlot11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(payoutSlot7, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                                    .addComponent(schedulebySlotsLabel, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 325, Short.MAX_VALUE)
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addGap(0, 0, Short.MAX_VALUE)
                                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(bdoAccountNumberInput, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(accountNumber, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                    .addComponent(transactionLabel, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGap(18, 18, 18))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(accountName3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(gcashAccountNameInput3, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(22, 22, 22)
                                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(accountNumber3, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE)
                                            .addComponent(gcashAccountNumberInput3)))
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(landbankAccountNameInput2, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(accountName2, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(22, 22, 22)
                                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(accountNumber2, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE)
                                            .addComponent(landbankAccountNumberInput2)))
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(bpiAccountNameInput1, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(accountName1, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(22, 22, 22)
                                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(bpiAccountNumberInput1)
                                            .addComponent(accountNumber1, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE)))
                                    .addComponent(accountName, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(bdoAccountNameInput, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(bdoLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 167, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(bdoLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 167, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addGap(107, 107, 107)
                                        .addComponent(payoutAmountField, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(bdoLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 167, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(bdoLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 167, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(contributionLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 325, Short.MAX_VALUE)
                                    .addComponent(scheduleLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(planNameLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(planNameField)
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(amountLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 145, Short.MAX_VALUE)
                                            .addComponent(contributionamountField))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(contributionfrequencyField, 0, 145, Short.MAX_VALUE)
                                            .addComponent(frequencyLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                                    .addComponent(contributionDetailsLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(contributionSchedBySlots, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addGap(3, 3, 3)
                                        .addComponent(schedulebySlotsLabel25, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(payoutDetailsLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(bdoLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(rulesLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(messageLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 325, Short.MAX_VALUE)
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(accountName4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(mayaAccountNameInput4, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(22, 22, 22)
                                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(accountNumber4, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE)
                                            .addComponent(mayaAccountNumberInput4)))
                                    .addComponent(jScrollPane2)
                                    .addComponent(jScrollPane3)
                                    .addComponent(addPlanNowBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(contributionSchedule2, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(contributionSchedule3, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(contributionSchedule4, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(contributionSchedule5, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                                            .addComponent(contributionSchedule1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                            .addComponent(schedulebySlotsLabel14, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                            .addComponent(schedulebySlotsLabel19, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                                        .addGap(25, 25, 25))
                                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                                        .addComponent(schedulebySlotsLabel17, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                        .addGap(26, 26, 26))
                                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                                        .addComponent(contributionSchedule6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                        .addGap(22, 22, 22)))
                                                .addGroup(jPanel2Layout.createSequentialGroup()
                                                    .addComponent(schedulebySlotsLabel15, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                    .addGap(25, 25, 25)))
                                            .addGroup(jPanel2Layout.createSequentialGroup()
                                                .addComponent(schedulebySlotsLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(25, 25, 25)))
                                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(schedulebySlotsLabel16, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(schedulebySlotsLabel18, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(schedulebySlotsLabel20, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(contributionSchedule8, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(schedulebySlotsLabel21, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE)
                                            .addComponent(contributionSchedule11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(contributionSchedule10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(contributionSchedule9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(schedulebySlotsLabel22, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(contributionSchedule7, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(contributionSchedule12, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE)
                                            .addComponent(schedulebySlotsLabel24, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE))))
                                .addGap(0, 0, Short.MAX_VALUE)))))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(contributionLabel)
                .addGap(0, 0, 0)
                .addComponent(scheduleLabel)
                .addGap(18, 18, 18)
                .addComponent(planNameLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(planNameField, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(contributionDetailsLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(amountLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(frequencyLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(contributionamountField, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(contributionfrequencyField, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(numberSlotsLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(numberSlotField, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(contributionSchedBySlots, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(schedulebySlotsLabel19, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(contributionSchedule1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(schedulebySlotsLabel20, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(schedulebySlotsLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(contributionSchedule2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(schedulebySlotsLabel18, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(schedulebySlotsLabel15, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(contributionSchedule3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(schedulebySlotsLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(schedulebySlotsLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(contributionSchedule4, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(schedulebySlotsLabel17, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(contributionSchedule5, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(schedulebySlotsLabel25, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(contributionSchedule6, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(schedulebySlotsLabel22, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(26, 26, 26)
                                .addComponent(contributionSchedule7, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(38, 38, 38)
                                .addComponent(contributionSchedule8, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(38, 38, 38)
                                .addComponent(contributionSchedule9, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(32, 32, 32)
                                .addComponent(contributionSchedule10, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(schedulebySlotsLabel21, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(contributionSchedule11, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(schedulebySlotsLabel24, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(contributionSchedule12, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(payoutDetailsLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(payoutAmountLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(payoutAmountField, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(schedulebySlotsLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(schedulebySlotsLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(payoutSlot1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(schedulebySlotsLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(payoutSlot2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(schedulebySlotsLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(payoutSlot3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(schedulebySlotsLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(payoutSlot4, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(schedulebySlotsLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(payoutSlot5, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(schedulebySlotsLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(payoutSlot7, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(schedulebySlotsLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(payoutSlot8, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(schedulebySlotsLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(payoutSlot9, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(schedulebySlotsLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(payoutSlot10, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(schedulebySlotsLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(payoutSlot11, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(schedulebySlotsLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(payoutSlot6, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(schedulebySlotsLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(payoutSlot12, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(transactionLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(bdoLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(accountName, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(bdoAccountNameInput, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(accountNumber, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(bdoAccountNumberInput, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(bdoLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(accountName1, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(accountNumber1, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(bpiAccountNameInput1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(bpiAccountNumberInput1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(bdoLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(accountName2, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(landbankAccountNameInput2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(landbankAccountNumberInput2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(accountNumber2, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(bdoLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(accountName3, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(gcashAccountNameInput3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(gcashAccountNumberInput3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(accountNumber3, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(bdoLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(accountName4, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(mayaAccountNameInput4, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(mayaAccountNumberInput4, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(accountNumber4, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(messageLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(rulesLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(addPlanNowBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(23, Short.MAX_VALUE))
        );

        jScrollPane1.setViewportView(jPanel2);

        javax.swing.GroupLayout mainPanelLayout = new javax.swing.GroupLayout(mainPanel);
        mainPanel.setLayout(mainPanelLayout);
        mainPanelLayout.setHorizontalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(0, 0, Short.MAX_VALUE))
        );
        mainPanelLayout.setVerticalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 526, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(mainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(mainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        setSize(new java.awt.Dimension(366, 566));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void close1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_close1MouseClicked
        this.dispose();
    }//GEN-LAST:event_close1MouseClicked

    private void formMouseDragged(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_formMouseDragged
        
    }//GEN-LAST:event_formMouseDragged

    private void formMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_formMouseClicked
       
    }//GEN-LAST:event_formMouseClicked

    private void formMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_formMousePressed
        
    }//GEN-LAST:event_formMousePressed

    private void close1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_close1MouseEntered
        close1.setForeground(new Color(255,102,102));
    }//GEN-LAST:event_close1MouseEntered

    private void close1MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_close1MouseExited
        close1.setForeground(new Color(0,0,0));
    }//GEN-LAST:event_close1MouseExited

    private void planNameFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_planNameFieldActionPerformed

    }//GEN-LAST:event_planNameFieldActionPerformed

    private void bpiAccountNumberInput1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bpiAccountNumberInput1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_bpiAccountNumberInput1ActionPerformed

    private void landbankAccountNameInput2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_landbankAccountNameInput2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_landbankAccountNameInput2ActionPerformed

    private void landbankAccountNumberInput2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_landbankAccountNumberInput2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_landbankAccountNumberInput2ActionPerformed

    private void gcashAccountNumberInput3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_gcashAccountNumberInput3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_gcashAccountNumberInput3ActionPerformed

    private void gcashAccountNameInput3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_gcashAccountNameInput3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_gcashAccountNameInput3ActionPerformed

    private void mayaAccountNameInput4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mayaAccountNameInput4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_mayaAccountNameInput4ActionPerformed

    private void mayaAccountNumberInput4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mayaAccountNumberInput4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_mayaAccountNumberInput4ActionPerformed

    private void bdoAccountNameInputActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bdoAccountNameInputActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_bdoAccountNameInputActionPerformed

    private void bdoAccountNumberInputActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bdoAccountNumberInputActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_bdoAccountNumberInputActionPerformed

    private void bpiAccountNameInput1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bpiAccountNameInput1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_bpiAccountNameInput1ActionPerformed

    private void addPlanNowBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addPlanNowBtnActionPerformed
        String planName = planNameField.getText();
        String conAmount = contributionamountField.getText();
        String conFrequency = (String) contributionfrequencyField.getSelectedItem();
        String numSlots = (String) numberSlotField.getSelectedItem();
        String payoutAmount = payoutAmountField.getText();
        String message = messageField.getText();
        String rules = rulesField.getText();

        // Validate required fields
        if (planName.isEmpty() || conAmount.isEmpty() || payoutAmount.isEmpty()) {
            String fillinAddPlanMessage = """
                <html>
                    <div style='font-family: "Segoe UI", sans-serif;'>
                        <h2 style='font-family: "Segoe UI Black", "Segoe UI", sans-serif; color: red; margin-top: -50px;'>Failed</h2>
                        <p style="font-weight: normal;">Please fill in Plan Name, Contribution and Payout Amount!</p>
                    </div>
                </html>
            """;

            JOptionPane optionPane = new JOptionPane(
                fillinAddPlanMessage,
                JOptionPane.ERROR_MESSAGE,
                JOptionPane.DEFAULT_OPTION
            );

            JDialog dialog = optionPane.createDialog(this, "Failed");
            dialog.setFocusableWindowState(false);
            dialog.setVisible(true);
            return;
        }

        // Get the dates
        java.util.Date[] contributionSchedules = new java.util.Date[12];
        contributionSchedules[0] = contributionSchedule1.getDate();
        contributionSchedules[1] = contributionSchedule2.getDate();
        contributionSchedules[2] = contributionSchedule3.getDate();
        contributionSchedules[3] = contributionSchedule4.getDate();
        contributionSchedules[4] = contributionSchedule5.getDate();
        contributionSchedules[5] = contributionSchedule6.getDate();
        contributionSchedules[6] = contributionSchedule7.getDate();
        contributionSchedules[7] = contributionSchedule8.getDate();
        contributionSchedules[8] = contributionSchedule9.getDate();
        contributionSchedules[9] = contributionSchedule10.getDate();
        contributionSchedules[10] = contributionSchedule11.getDate();
        contributionSchedules[11] = contributionSchedule12.getDate();

        java.util.Date[] payoutSchedules = new java.util.Date[12];
        payoutSchedules[0] = payoutSlot1.getDate();
        payoutSchedules[1] = payoutSlot2.getDate();
        payoutSchedules[2] = payoutSlot3.getDate();
        payoutSchedules[3] = payoutSlot4.getDate();
        payoutSchedules[4] = payoutSlot5.getDate();
        payoutSchedules[5] = payoutSlot6.getDate();
        payoutSchedules[6] = payoutSlot7.getDate();
        payoutSchedules[7] = payoutSlot8.getDate();
        payoutSchedules[8] = payoutSlot9.getDate();
        payoutSchedules[9] = payoutSlot10.getDate();
        payoutSchedules[10] = payoutSlot11.getDate();
        payoutSchedules[11] = payoutSlot12.getDate();

        String bdoAccountName = bdoAccountNameInput.getText();
        String bdoAccountNumber = bdoAccountNumberInput.getText();
        String bpiAccountName = bpiAccountNameInput1.getText();
        String bpiAccountNumber = bpiAccountNumberInput1.getText();
        String landbankAccountName = landbankAccountNameInput2.getText();
        String landbankAccountNumber = landbankAccountNumberInput2.getText();
        String gcashAccountName = gcashAccountNameInput3.getText();
        String gcashAccountNumber = gcashAccountNumberInput3.getText();
        String mayaAccountName = mayaAccountNameInput4.getText();
        String mayaAccountNumber = mayaAccountNumberInput4.getText();

        // Generate a unique plan ID
        Random random = new Random();
        int planId;
        boolean uniqueId = false;
        do {
            planId = random.nextInt(1000000);
            try (PreparedStatement checkStmt = connection.prepareStatement("SELECT COUNT(*) FROM paluwagan_plan WHERE plan_id = ?")) {
                checkStmt.setInt(1, planId);
                ResultSet rs = checkStmt.executeQuery();
                if (rs.next() && rs.getInt(1) == 0) {
                    uniqueId = true;
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Error checking plan ID: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
        } while (!uniqueId);

        try {
            PreparedStatement prepStatement = connection.prepareStatement(
                "INSERT INTO paluwagan_plan (plan_id, plan_name, contribution_amount, contribution_frequency, number_of_slots, " +
                "1st_contribution, 2nd_contribution, 3rd_contribution, 4th_contribution, 5th_contribution, 6th_contribution, " +
                "7th_contribution, 8th_contribution, 9th_contribution, 10th_contribution, 11th_contribution, 12th_contribution, " +
                "payout_amount, payout_slot_1, payout_slot_2, payout_slot_3, payout_slot_4, payout_slot_5, payout_slot_6, " +
                "payout_slot_7, payout_slot_8, payout_slot_9, payout_slot_10, payout_slot_11, payout_slot_12, message, " +
                "rules_and_regulation, bdo_account_name, bdo_account_number, bpi_account_name, bpi_account_number, " +
                "landbank_account_name, landbank_account_number, gcash_account_name, gcash_account_number, maya_account_name, " +
                "maya_account_number) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)"
            );

            prepStatement.setInt(1, planId);
            prepStatement.setString(2, planName);
            prepStatement.setString(3, conAmount);
            prepStatement.setString(4, conFrequency);
            prepStatement.setString(5, numSlots);

            // Contribution Dates
            for (int i = 0; i < 12; i++) {
                prepStatement.setDate(6 + i, contributionSchedules[i] != null ? new Date(contributionSchedules[i].getTime()) : null);
            }

            // Payout Amount
            prepStatement.setString(18, payoutAmount);

            // Payout Dates
            for (int i = 0; i < 12; i++) {
                prepStatement.setDate(19 + i, payoutSchedules[i] != null ? new Date(payoutSchedules[i].getTime()) : null);
            }

            // Other fields
            prepStatement.setString(31, message);
            prepStatement.setString(32, rules);
            prepStatement.setString(33, bdoAccountName);
            prepStatement.setString(34, bdoAccountNumber);
            prepStatement.setString(35, bpiAccountName);
            prepStatement.setString(36, bpiAccountNumber);
            prepStatement.setString(37, landbankAccountName);
            prepStatement.setString(38, landbankAccountNumber);
            prepStatement.setString(39, gcashAccountName);
            prepStatement.setString(40, gcashAccountNumber);
            prepStatement.setString(41, mayaAccountName);
            prepStatement.setString(42, mayaAccountNumber);

            int k = prepStatement.executeUpdate();

            if (k == 1) {
            String successAddPlanMessage =
                """
                    <html>
                        <div style='font-family: "Segoe UI", sans-serif;'>
                                <h2 style='font-family: "Segoe UI Black", "Segoe UI", sans-serif; color: green; margin-top: -50px;'>Success!</h2>
                                <p style="font-weight: normal;">Paluwagan Plan added successfully!</p>
                        </div>
                    </html>
                """;

            JOptionPane optionPane = new JOptionPane(
                successAddPlanMessage,
                JOptionPane.INFORMATION_MESSAGE
            );

            JDialog dialog = optionPane.createDialog(this, "Success");
            dialog.setFocusableWindowState(false);
            dialog.setVisible(true);

            parentFrame.fetchPaluwaganPlansCount();
            this.dispose();
        } else {
            String failedAddPlanMessage =
                """
                    <html>
                        <div style='font-family: "Segoe UI", sans-serif;'>
                                <h2 style='font-family: "Segoe UI Black", "Segoe UI", sans-serif; color: red; margin-top: -50px;'>Failed!</h2>
                                <p style="font-weight: normal;">Failed to add Paluwagan Plan.</p>
                        </div>
                    </html>
                """;

            JOptionPane optionPane = new JOptionPane(
                failedAddPlanMessage,
                JOptionPane.ERROR_MESSAGE,
                JOptionPane.DEFAULT_OPTION
            );

            JDialog dialog = optionPane.createDialog(this, "Failed");
            dialog.setFocusableWindowState(false);
            dialog.setVisible(true);
        }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage());
        }
    }//GEN-LAST:event_addPlanNowBtnActionPerformed

    private void jPanel1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel1MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_jPanel1MouseEntered

    private void addPlanNowBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_addPlanNowBtnMouseEntered
        addPlanNowBtn.setBackground(new Color(88, 174, 88));
    }//GEN-LAST:event_addPlanNowBtnMouseEntered

    private void addPlanNowBtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_addPlanNowBtnMouseExited
        addPlanNowBtn.setBackground(new Color(118,204,118));
    }//GEN-LAST:event_addPlanNowBtnMouseExited

    private void contributionamountFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_contributionamountFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_contributionamountFieldActionPerformed

    private void contributionamountFieldKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_contributionamountFieldKeyTyped
        char c = evt.getKeyChar();
        if (!Character.isDigit(c) && c != KeyEvent.VK_BACK_SPACE && c != KeyEvent.VK_DELETE) {
            evt.consume(); 
        }
    }//GEN-LAST:event_contributionamountFieldKeyTyped

    private void payoutAmountFieldKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_payoutAmountFieldKeyTyped
        char c = evt.getKeyChar();
        if (!Character.isDigit(c) && c != KeyEvent.VK_BACK_SPACE && c != KeyEvent.VK_DELETE) {
            evt.consume(); 
        }
    }//GEN-LAST:event_payoutAmountFieldKeyTyped

    private void jPanel1MousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel1MousePressed
        pressedX = evt.getX();
        pressedY = evt.getY();
    }//GEN-LAST:event_jPanel1MousePressed

    private void jPanel1MouseDragged(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel1MouseDragged
        int x = evt.getXOnScreen() - pressedX;
        int y = evt.getYOnScreen() - pressedY;
        setLocation(x, y);
    }//GEN-LAST:event_jPanel1MouseDragged

    public static void main(String args[]) {
   
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new A_AddPlanPopup().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel accountName;
    private javax.swing.JLabel accountName1;
    private javax.swing.JLabel accountName2;
    private javax.swing.JLabel accountName3;
    private javax.swing.JLabel accountName4;
    private javax.swing.JLabel accountNumber;
    private javax.swing.JLabel accountNumber1;
    private javax.swing.JLabel accountNumber2;
    private javax.swing.JLabel accountNumber3;
    private javax.swing.JLabel accountNumber4;
    private javax.swing.JButton addPlanNowBtn;
    private javax.swing.JLabel amountLabel;
    private javax.swing.JTextField bdoAccountNameInput;
    private javax.swing.JTextField bdoAccountNumberInput;
    private javax.swing.JLabel bdoLabel;
    private javax.swing.JLabel bdoLabel1;
    private javax.swing.JLabel bdoLabel2;
    private javax.swing.JLabel bdoLabel3;
    private javax.swing.JLabel bdoLabel4;
    private javax.swing.JTextField bpiAccountNameInput1;
    private javax.swing.JTextField bpiAccountNumberInput1;
    private javax.swing.JLabel close1;
    private javax.swing.JLabel contributionDetailsLabel;
    private javax.swing.JLabel contributionLabel;
    private javax.swing.JLabel contributionSchedBySlots;
    private com.toedter.calendar.JDateChooser contributionSchedule1;
    private com.toedter.calendar.JDateChooser contributionSchedule10;
    private com.toedter.calendar.JDateChooser contributionSchedule11;
    private com.toedter.calendar.JDateChooser contributionSchedule12;
    private com.toedter.calendar.JDateChooser contributionSchedule2;
    private com.toedter.calendar.JDateChooser contributionSchedule3;
    private com.toedter.calendar.JDateChooser contributionSchedule4;
    private com.toedter.calendar.JDateChooser contributionSchedule5;
    private com.toedter.calendar.JDateChooser contributionSchedule6;
    private com.toedter.calendar.JDateChooser contributionSchedule7;
    private com.toedter.calendar.JDateChooser contributionSchedule8;
    private com.toedter.calendar.JDateChooser contributionSchedule9;
    private javax.swing.JTextField contributionamountField;
    private javax.swing.JComboBox<String> contributionfrequencyField;
    private javax.swing.JLabel frequencyLabel;
    private javax.swing.JTextField gcashAccountNameInput3;
    private javax.swing.JTextField gcashAccountNumberInput3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTextField landbankAccountNameInput2;
    private javax.swing.JTextField landbankAccountNumberInput2;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JTextField mayaAccountNameInput4;
    private javax.swing.JTextField mayaAccountNumberInput4;
    private javax.swing.JTextArea messageField;
    private javax.swing.JLabel messageLabel;
    private javax.swing.JComboBox<String> numberSlotField;
    private javax.swing.JLabel numberSlotsLabel;
    private javax.swing.JTextField payoutAmountField;
    private javax.swing.JLabel payoutAmountLabel;
    private javax.swing.JLabel payoutDetailsLabel;
    private com.toedter.calendar.JDateChooser payoutSlot1;
    private com.toedter.calendar.JDateChooser payoutSlot10;
    private com.toedter.calendar.JDateChooser payoutSlot11;
    private com.toedter.calendar.JDateChooser payoutSlot12;
    private com.toedter.calendar.JDateChooser payoutSlot2;
    private com.toedter.calendar.JDateChooser payoutSlot3;
    private com.toedter.calendar.JDateChooser payoutSlot4;
    private com.toedter.calendar.JDateChooser payoutSlot5;
    private com.toedter.calendar.JDateChooser payoutSlot6;
    private com.toedter.calendar.JDateChooser payoutSlot7;
    private com.toedter.calendar.JDateChooser payoutSlot8;
    private com.toedter.calendar.JDateChooser payoutSlot9;
    private javax.swing.JTextField planNameField;
    private javax.swing.JLabel planNameLabel;
    private javax.swing.JTextArea rulesField;
    private javax.swing.JLabel rulesLabel;
    private javax.swing.JLabel scheduleLabel;
    private javax.swing.JLabel schedulebySlotsLabel;
    private javax.swing.JLabel schedulebySlotsLabel1;
    private javax.swing.JLabel schedulebySlotsLabel10;
    private javax.swing.JLabel schedulebySlotsLabel11;
    private javax.swing.JLabel schedulebySlotsLabel12;
    private javax.swing.JLabel schedulebySlotsLabel13;
    private javax.swing.JLabel schedulebySlotsLabel14;
    private javax.swing.JLabel schedulebySlotsLabel15;
    private javax.swing.JLabel schedulebySlotsLabel16;
    private javax.swing.JLabel schedulebySlotsLabel17;
    private javax.swing.JLabel schedulebySlotsLabel18;
    private javax.swing.JLabel schedulebySlotsLabel19;
    private javax.swing.JLabel schedulebySlotsLabel2;
    private javax.swing.JLabel schedulebySlotsLabel20;
    private javax.swing.JLabel schedulebySlotsLabel21;
    private javax.swing.JLabel schedulebySlotsLabel22;
    private javax.swing.JLabel schedulebySlotsLabel24;
    private javax.swing.JLabel schedulebySlotsLabel25;
    private javax.swing.JLabel schedulebySlotsLabel3;
    private javax.swing.JLabel schedulebySlotsLabel4;
    private javax.swing.JLabel schedulebySlotsLabel5;
    private javax.swing.JLabel schedulebySlotsLabel6;
    private javax.swing.JLabel schedulebySlotsLabel7;
    private javax.swing.JLabel schedulebySlotsLabel8;
    private javax.swing.JLabel schedulebySlotsLabel9;
    private javax.swing.JLabel transactionLabel;
    // End of variables declaration//GEN-END:variables
}
