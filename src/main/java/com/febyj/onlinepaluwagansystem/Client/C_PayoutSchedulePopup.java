package com.febyj.onlinepaluwagansystem.Client;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;

public final class C_PayoutSchedulePopup extends JDialog {

    private C_BrowsePaluwagan parentFrame;
    private int pressedX, pressedY;
    private JComponent glassPane;
    
    public C_PayoutSchedulePopup (){
        initComponents();
        CustomizeFields();
    }

    public C_PayoutSchedulePopup(C_BrowsePaluwagan parentFrame, String[] payoutSchedule, int planId) {
        super(parentFrame, true); 
        this.parentFrame = parentFrame;

        initComponents();
        CustomizeFields();
        setUndecorated(true);
        setSize(new Dimension(350, 520));
        setLocationRelativeTo(parentFrame);

        // SET PAYOUT SCHEDULE TO LABEL 
        JLabel[] payoutLabels = {
            payoutSchedule1, payoutSchedule2, payoutSchedule3, payoutSchedule4,
            payoutSchedule5, payoutSchedule6, payoutSchedule7, payoutSchedule8,
            payoutSchedule9, payoutSchedule10, payoutSchedule11, payoutSchedule12
        };

        for (int i = 0; i < payoutLabels.length && i < payoutSchedule.length; i++) {
            if (payoutSchedule[i] != null && !payoutSchedule[i].isEmpty()) {
                payoutLabels[i].setText(payoutSchedule[i]);
            } else {
                payoutLabels[i].setText("Not Set");
            }
        }

        // UPDATE TITLE
        planIdLabel.setText("Payout Schedule (Plan ID: " + planId + ")");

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
        setLocationRelativeTo(parentFrame);
    }
    
    private void customizeComponent(JComponent component) {
        Border line = BorderFactory.createLineBorder(Color.BLACK, 1);
        Border padding = BorderFactory.createEmptyBorder(5, 10, 5, 10);
        
        component.setBorder(BorderFactory.createCompoundBorder(line, padding));
        component.setOpaque(true);
    }

    public void CustomizeFields() {
        customizeComponent(payoutSchedule1);
        customizeComponent(payoutSchedule2);
        customizeComponent(payoutSchedule3);
        customizeComponent(payoutSchedule4);
        customizeComponent(payoutSchedule5);
        customizeComponent(payoutSchedule6);
        customizeComponent(payoutSchedule7);
        customizeComponent(payoutSchedule8);
        customizeComponent(payoutSchedule9);
        customizeComponent(payoutSchedule10);
        customizeComponent(payoutSchedule11);
        customizeComponent(payoutSchedule12);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainPanel = new javax.swing.JPanel();
        headerPanel = new javax.swing.JPanel();
        close1 = new javax.swing.JLabel();
        planIdLabel = new javax.swing.JLabel();
        payoutLabel = new javax.swing.JLabel();
        scheduleLabel = new javax.swing.JLabel();
        payoutScheduleLabel1 = new javax.swing.JLabel();
        payoutSchedule1 = new javax.swing.JLabel();
        payoutScheduleLabel2 = new javax.swing.JLabel();
        payoutSchedule2 = new javax.swing.JLabel();
        payoutScheduleLabel3 = new javax.swing.JLabel();
        payoutSchedule3 = new javax.swing.JLabel();
        payoutSchedule4 = new javax.swing.JLabel();
        payoutScheduleLabel4 = new javax.swing.JLabel();
        payoutSchedule5 = new javax.swing.JLabel();
        payoutScheduleLabel5 = new javax.swing.JLabel();
        payoutSchedule6 = new javax.swing.JLabel();
        payoutScheduleLabel6 = new javax.swing.JLabel();
        payoutSchedule7 = new javax.swing.JLabel();
        payoutScheduleLabel7 = new javax.swing.JLabel();
        payoutScheduleLabel8 = new javax.swing.JLabel();
        payoutSchedule8 = new javax.swing.JLabel();
        payoutSchedule9 = new javax.swing.JLabel();
        payoutScheduleLabel9 = new javax.swing.JLabel();
        payoutSchedule10 = new javax.swing.JLabel();
        payoutScheduleLabel10 = new javax.swing.JLabel();
        payoutSchedule11 = new javax.swing.JLabel();
        payoutScheduleLabel11 = new javax.swing.JLabel();
        payoutSchedule12 = new javax.swing.JLabel();
        payoutScheduleLabel12 = new javax.swing.JLabel();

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

        headerPanel.setBackground(new java.awt.Color(255, 255, 255));
        headerPanel.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseDragged(java.awt.event.MouseEvent evt) {
                headerPanelMouseDragged(evt);
            }
        });
        headerPanel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                headerPanelMousePressed(evt);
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

        planIdLabel.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        planIdLabel.setText("null");

        javax.swing.GroupLayout headerPanelLayout = new javax.swing.GroupLayout(headerPanel);
        headerPanel.setLayout(headerPanelLayout);
        headerPanelLayout.setHorizontalGroup(
            headerPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, headerPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(planIdLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 275, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 43, Short.MAX_VALUE)
                .addComponent(close1, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        headerPanelLayout.setVerticalGroup(
            headerPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(headerPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(headerPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(planIdLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 13, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(close1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        payoutLabel.setFont(new java.awt.Font("Segoe UI Black", 0, 24)); // NOI18N
        payoutLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        payoutLabel.setText("P A Y O U T");

        scheduleLabel.setFont(new java.awt.Font("Segoe UI Black", 0, 36)); // NOI18N
        scheduleLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        scheduleLabel.setText("SCHEDULE");

        payoutScheduleLabel1.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        payoutScheduleLabel1.setText("1st Slot Payout");

        payoutSchedule1.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        payoutSchedule1.setText("null");
        payoutSchedule1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        payoutScheduleLabel2.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        payoutScheduleLabel2.setText("2nd Slot Payout");

        payoutSchedule2.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        payoutSchedule2.setText("null");
        payoutSchedule2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        payoutScheduleLabel3.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        payoutScheduleLabel3.setText("3rd Slot Payout");

        payoutSchedule3.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        payoutSchedule3.setText("null");
        payoutSchedule3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        payoutSchedule4.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        payoutSchedule4.setText("null");
        payoutSchedule4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        payoutScheduleLabel4.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        payoutScheduleLabel4.setText("4th Slot Payout");

        payoutSchedule5.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        payoutSchedule5.setText("null");
        payoutSchedule5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        payoutScheduleLabel5.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        payoutScheduleLabel5.setText("5th Slot Payout");

        payoutSchedule6.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        payoutSchedule6.setText("null");
        payoutSchedule6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        payoutScheduleLabel6.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        payoutScheduleLabel6.setText("6th Slot Payout");

        payoutSchedule7.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        payoutSchedule7.setText("null");
        payoutSchedule7.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        payoutScheduleLabel7.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        payoutScheduleLabel7.setText("7th Slot Payout");

        payoutScheduleLabel8.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        payoutScheduleLabel8.setText("8th Slot Payout");

        payoutSchedule8.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        payoutSchedule8.setText("null");
        payoutSchedule8.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        payoutSchedule9.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        payoutSchedule9.setText("null");
        payoutSchedule9.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        payoutScheduleLabel9.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        payoutScheduleLabel9.setText("9th Slot Payout");

        payoutSchedule10.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        payoutSchedule10.setText("null");
        payoutSchedule10.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        payoutScheduleLabel10.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        payoutScheduleLabel10.setText("10th Slot Payout");

        payoutSchedule11.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        payoutSchedule11.setText("null");
        payoutSchedule11.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        payoutScheduleLabel11.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        payoutScheduleLabel11.setText("11th Slot Payout");

        payoutSchedule12.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        payoutSchedule12.setText("null");
        payoutSchedule12.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        payoutScheduleLabel12.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        payoutScheduleLabel12.setText("12th Slot Payout");

        javax.swing.GroupLayout mainPanelLayout = new javax.swing.GroupLayout(mainPanel);
        mainPanel.setLayout(mainPanelLayout);
        mainPanelLayout.setHorizontalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(headerPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(payoutLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(scheduleLabel, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(payoutSchedule1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(payoutScheduleLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(payoutScheduleLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE)
                            .addComponent(payoutSchedule3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(payoutScheduleLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE)
                                .addComponent(payoutSchedule2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(payoutSchedule4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(payoutScheduleLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE))))
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(payoutSchedule5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(payoutScheduleLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(payoutSchedule6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(payoutScheduleLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE)))
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(payoutSchedule7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(payoutScheduleLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(payoutScheduleLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE)
                            .addComponent(payoutSchedule8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(payoutSchedule9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(payoutScheduleLabel9, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(payoutSchedule10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(payoutScheduleLabel10, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE)))
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(payoutSchedule11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(payoutScheduleLabel11, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(payoutSchedule12, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(payoutScheduleLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap())
        );
        mainPanelLayout.setVerticalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, mainPanelLayout.createSequentialGroup()
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addComponent(headerPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(payoutLabel)
                        .addGap(0, 0, 0)
                        .addComponent(scheduleLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(34, 34, 34)
                        .addComponent(payoutScheduleLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(payoutSchedule1, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addComponent(payoutScheduleLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(payoutSchedule2, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addComponent(payoutScheduleLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(payoutSchedule3, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(payoutScheduleLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(payoutSchedule5, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(payoutScheduleLabel7)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(payoutSchedule7, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(payoutScheduleLabel9)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(payoutSchedule9, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addComponent(payoutScheduleLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(payoutSchedule4, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(payoutScheduleLabel6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(payoutSchedule6, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(payoutScheduleLabel8)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(payoutSchedule8, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(payoutScheduleLabel10)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(payoutSchedule10, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addComponent(payoutScheduleLabel11)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(payoutSchedule11, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addComponent(payoutScheduleLabel12)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(payoutSchedule12, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(38, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(mainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(mainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        setSize(new java.awt.Dimension(366, 529));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void formMouseDragged(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_formMouseDragged
        
    }//GEN-LAST:event_formMouseDragged

    private void formMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_formMouseClicked
       
    }//GEN-LAST:event_formMouseClicked

    private void formMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_formMousePressed
        
    }//GEN-LAST:event_formMousePressed

    private void close1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_close1MouseClicked
        this.dispose();
    }//GEN-LAST:event_close1MouseClicked

    private void close1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_close1MouseEntered
        close1.setForeground(new Color(255,102,102));
    }//GEN-LAST:event_close1MouseEntered

    private void close1MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_close1MouseExited
        close1.setForeground(new Color(0,0,0));
    }//GEN-LAST:event_close1MouseExited

    private void headerPanelMouseDragged(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_headerPanelMouseDragged
        int x = evt.getXOnScreen() - pressedX;
        int y = evt.getYOnScreen() - pressedY;
        setLocation(x, y);
    }//GEN-LAST:event_headerPanelMouseDragged

    private void headerPanelMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_headerPanelMousePressed
        pressedX = evt.getX();
        pressedY = evt.getY();
    }//GEN-LAST:event_headerPanelMousePressed

    public static void main(String args[]) {
   
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new C_PayoutSchedulePopup().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel close1;
    private javax.swing.JPanel headerPanel;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JLabel payoutLabel;
    private javax.swing.JLabel payoutSchedule1;
    private javax.swing.JLabel payoutSchedule10;
    private javax.swing.JLabel payoutSchedule11;
    private javax.swing.JLabel payoutSchedule12;
    private javax.swing.JLabel payoutSchedule2;
    private javax.swing.JLabel payoutSchedule3;
    private javax.swing.JLabel payoutSchedule4;
    private javax.swing.JLabel payoutSchedule5;
    private javax.swing.JLabel payoutSchedule6;
    private javax.swing.JLabel payoutSchedule7;
    private javax.swing.JLabel payoutSchedule8;
    private javax.swing.JLabel payoutSchedule9;
    private javax.swing.JLabel payoutScheduleLabel1;
    private javax.swing.JLabel payoutScheduleLabel10;
    private javax.swing.JLabel payoutScheduleLabel11;
    private javax.swing.JLabel payoutScheduleLabel12;
    private javax.swing.JLabel payoutScheduleLabel2;
    private javax.swing.JLabel payoutScheduleLabel3;
    private javax.swing.JLabel payoutScheduleLabel4;
    private javax.swing.JLabel payoutScheduleLabel5;
    private javax.swing.JLabel payoutScheduleLabel6;
    private javax.swing.JLabel payoutScheduleLabel7;
    private javax.swing.JLabel payoutScheduleLabel8;
    private javax.swing.JLabel payoutScheduleLabel9;
    private javax.swing.JLabel planIdLabel;
    private javax.swing.JLabel scheduleLabel;
    // End of variables declaration//GEN-END:variables
}
