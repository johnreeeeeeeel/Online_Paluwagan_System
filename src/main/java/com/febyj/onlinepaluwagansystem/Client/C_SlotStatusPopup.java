package com.febyj.onlinepaluwagansystem.Client;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;

public final class C_SlotStatusPopup extends JDialog {

    private C_BrowsePaluwagan parentFrame;
    private int pressedX, pressedY;
    private JComponent glassPane;

    public C_SlotStatusPopup() {
        initComponents();
        CustomizeFields();
    }
    
    public C_SlotStatusPopup(C_BrowsePaluwagan parentFrame, String[] slotStatus, int planId, int numberOfSlots) {
        super(parentFrame, true); 
        this.parentFrame = parentFrame;

        initComponents();
        CustomizeFields();
        setUndecorated(true);
        setSize(new Dimension(350, 520));
        setLocationRelativeTo(parentFrame);

        // SET STATUS TO LABEL 
        JLabel[] slotLabels = {
            slotStatus1, slotStatus2, slotStatus3, slotStatus4,
            slotStatus5, slotStatus6, slotStatus7, slotStatus8,
            slotStatus9, slotStatus10, slotStatus11, slotStatus12
        };

        for (int i = 0; i < slotLabels.length; i++) {
            if (i < numberOfSlots && i < slotStatus.length && slotStatus[i] != null && !slotStatus[i].isEmpty()) {
                slotLabels[i].setText(slotStatus[i]);
            } else {
                slotLabels[i].setText("Not Set");
            }
        }

        // UPDATE TITLE
        planIdLabel.setText("Slot Status (Plan ID: " + planId + ")");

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
        customizeComponent(slotStatus1);
        customizeComponent(slotStatus2);
        customizeComponent(slotStatus3);
        customizeComponent(slotStatus4);
        customizeComponent(slotStatus5);
        customizeComponent(slotStatus6);
        customizeComponent(slotStatus7);
        customizeComponent(slotStatus8);
        customizeComponent(slotStatus9);
        customizeComponent(slotStatus10);
        customizeComponent(slotStatus11);
        customizeComponent(slotStatus12);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainPanel = new javax.swing.JPanel();
        headerPanel = new javax.swing.JPanel();
        close1 = new javax.swing.JLabel();
        planIdLabel = new javax.swing.JLabel();
        slotLabel = new javax.swing.JLabel();
        statusLabel = new javax.swing.JLabel();
        slotStatusLabel1 = new javax.swing.JLabel();
        slotStatus1 = new javax.swing.JLabel();
        slotStatusLabel2 = new javax.swing.JLabel();
        slotStatus2 = new javax.swing.JLabel();
        slotStatusLabel3 = new javax.swing.JLabel();
        slotStatus3 = new javax.swing.JLabel();
        slotStatus4 = new javax.swing.JLabel();
        slotStatusLabel4 = new javax.swing.JLabel();
        slotStatus5 = new javax.swing.JLabel();
        slotStatusLabel5 = new javax.swing.JLabel();
        slotStatus6 = new javax.swing.JLabel();
        slotStatusLabel6 = new javax.swing.JLabel();
        slotStatus7 = new javax.swing.JLabel();
        slotStatusLabel7 = new javax.swing.JLabel();
        slotStatusLabel8 = new javax.swing.JLabel();
        slotStatus8 = new javax.swing.JLabel();
        slotStatus9 = new javax.swing.JLabel();
        slotStatusLabel9 = new javax.swing.JLabel();
        slotStatus10 = new javax.swing.JLabel();
        slotStatusLabel10 = new javax.swing.JLabel();
        slotStatus11 = new javax.swing.JLabel();
        slotStatusLabel11 = new javax.swing.JLabel();
        slotStatus12 = new javax.swing.JLabel();
        slotStatusLabel12 = new javax.swing.JLabel();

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

        slotLabel.setFont(new java.awt.Font("Segoe UI Black", 0, 24)); // NOI18N
        slotLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        slotLabel.setText("S L O T");

        statusLabel.setFont(new java.awt.Font("Segoe UI Black", 0, 36)); // NOI18N
        statusLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        statusLabel.setText("STATUS");

        slotStatusLabel1.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        slotStatusLabel1.setText("1st Slot");

        slotStatus1.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        slotStatus1.setText("null");
        slotStatus1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        slotStatusLabel2.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        slotStatusLabel2.setText("2nd Slot ");

        slotStatus2.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        slotStatus2.setText("null");
        slotStatus2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        slotStatusLabel3.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        slotStatusLabel3.setText("3rd Slot");

        slotStatus3.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        slotStatus3.setText("null");
        slotStatus3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        slotStatus4.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        slotStatus4.setText("null");
        slotStatus4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        slotStatusLabel4.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        slotStatusLabel4.setText("4th Slot ");

        slotStatus5.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        slotStatus5.setText("null");
        slotStatus5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        slotStatusLabel5.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        slotStatusLabel5.setText("5th Slot ");

        slotStatus6.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        slotStatus6.setText("null");
        slotStatus6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        slotStatusLabel6.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        slotStatusLabel6.setText("6th Slot ");

        slotStatus7.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        slotStatus7.setText("null");
        slotStatus7.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        slotStatusLabel7.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        slotStatusLabel7.setText("7th Slot ");

        slotStatusLabel8.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        slotStatusLabel8.setText("8th Slot ");

        slotStatus8.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        slotStatus8.setText("null");
        slotStatus8.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        slotStatus9.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        slotStatus9.setText("null");
        slotStatus9.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        slotStatusLabel9.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        slotStatusLabel9.setText("9th Slot ");

        slotStatus10.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        slotStatus10.setText("null");
        slotStatus10.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        slotStatusLabel10.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        slotStatusLabel10.setText("10th Slot ");

        slotStatus11.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        slotStatus11.setText("null");
        slotStatus11.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        slotStatusLabel11.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        slotStatusLabel11.setText("11th Slot ");

        slotStatus12.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        slotStatus12.setText("null");
        slotStatus12.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        slotStatusLabel12.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        slotStatusLabel12.setText("12th Slot ");

        javax.swing.GroupLayout mainPanelLayout = new javax.swing.GroupLayout(mainPanel);
        mainPanel.setLayout(mainPanelLayout);
        mainPanelLayout.setHorizontalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(headerPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(slotLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(statusLabel, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(slotStatus1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(slotStatusLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(slotStatusLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE)
                            .addComponent(slotStatus3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(slotStatusLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE)
                                .addComponent(slotStatus2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(slotStatus4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(slotStatusLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE))))
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(slotStatus5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(slotStatusLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(slotStatus6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(slotStatusLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE)))
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(slotStatus7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(slotStatusLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(slotStatusLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE)
                            .addComponent(slotStatus8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(slotStatus9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(slotStatusLabel9, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(slotStatus10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(slotStatusLabel10, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE)))
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(slotStatus11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(slotStatusLabel11, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(slotStatus12, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(slotStatusLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap())
        );
        mainPanelLayout.setVerticalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, mainPanelLayout.createSequentialGroup()
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addComponent(headerPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(slotLabel)
                        .addGap(0, 0, 0)
                        .addComponent(statusLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(34, 34, 34)
                        .addComponent(slotStatusLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(slotStatus1, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addComponent(slotStatusLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(slotStatus2, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addComponent(slotStatusLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(slotStatus3, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(slotStatusLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(slotStatus5, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(slotStatusLabel7)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(slotStatus7, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(slotStatusLabel9)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(slotStatus9, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addComponent(slotStatusLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(slotStatus4, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(slotStatusLabel6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(slotStatus6, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(slotStatusLabel8)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(slotStatus8, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(slotStatusLabel10)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(slotStatus10, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addComponent(slotStatusLabel11)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(slotStatus11, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addComponent(slotStatusLabel12)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(slotStatus12, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)))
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
                new C_SlotStatusPopup().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel close1;
    private javax.swing.JPanel headerPanel;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JLabel planIdLabel;
    private javax.swing.JLabel slotLabel;
    private javax.swing.JLabel slotStatus1;
    private javax.swing.JLabel slotStatus10;
    private javax.swing.JLabel slotStatus11;
    private javax.swing.JLabel slotStatus12;
    private javax.swing.JLabel slotStatus2;
    private javax.swing.JLabel slotStatus3;
    private javax.swing.JLabel slotStatus4;
    private javax.swing.JLabel slotStatus5;
    private javax.swing.JLabel slotStatus6;
    private javax.swing.JLabel slotStatus7;
    private javax.swing.JLabel slotStatus8;
    private javax.swing.JLabel slotStatus9;
    private javax.swing.JLabel slotStatusLabel1;
    private javax.swing.JLabel slotStatusLabel10;
    private javax.swing.JLabel slotStatusLabel11;
    private javax.swing.JLabel slotStatusLabel12;
    private javax.swing.JLabel slotStatusLabel2;
    private javax.swing.JLabel slotStatusLabel3;
    private javax.swing.JLabel slotStatusLabel4;
    private javax.swing.JLabel slotStatusLabel5;
    private javax.swing.JLabel slotStatusLabel6;
    private javax.swing.JLabel slotStatusLabel7;
    private javax.swing.JLabel slotStatusLabel8;
    private javax.swing.JLabel slotStatusLabel9;
    private javax.swing.JLabel statusLabel;
    // End of variables declaration//GEN-END:variables
}
