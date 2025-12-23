package com.febyj.onlinepaluwagansystem.Client;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Point;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.BorderFactory;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.border.Border;

public final class C_ContributionSchedulePopup extends JDialog {

    private C_BrowsePaluwagan parentFrame;
    private int pressedX, pressedY;
    private JComponent glassPane;

    public C_ContributionSchedulePopup() {
        initComponents();
        CustomizeFields();
    }

    public C_ContributionSchedulePopup(C_BrowsePaluwagan parentFrame, String[] contributionSchedule, int planId) {
        super(parentFrame, true); 
        this.parentFrame = parentFrame;

        initComponents();
        CustomizeFields();
        setUndecorated(true);
        setSize(new Dimension(350, 520));
        setLocationRelativeTo(parentFrame);

        // SET CONTRIBUTION SCHEDULE TO LABEL 
        JLabel[] contributionLabels = {
            contributionSchedule1, contributionSchedule2, contributionSchedule3, contributionSchedule4,
            contributionSchedule5, contributionSchedule6, contributionSchedule7, contributionSchedule8,
            contributionSchedule9, contributionSchedule10, contributionSchedule11, contributionSchedule12
        };

        for (int i = 0; i < contributionLabels.length && i < contributionSchedule.length; i++) {
            if (contributionSchedule[i] != null && !contributionSchedule[i].isEmpty()) {
                contributionLabels[i].setText(contributionSchedule[i]);
            } else {
                contributionLabels[i].setText("Not Set");
            }
        }

        // UPDATE TITLE
        planIdLabel.setText("Contribution Schedule (Plan ID: " + planId + ")");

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
            // Disable the parent frame (interaction-wise)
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
        customizeComponent(contributionSchedule1);
        customizeComponent(contributionSchedule2);
        customizeComponent(contributionSchedule3);
        customizeComponent(contributionSchedule4);
        customizeComponent(contributionSchedule5);
        customizeComponent(contributionSchedule6);
        customizeComponent(contributionSchedule7);
        customizeComponent(contributionSchedule8);
        customizeComponent(contributionSchedule9);
        customizeComponent(contributionSchedule10);
        customizeComponent(contributionSchedule11);
        customizeComponent(contributionSchedule12);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainPanel = new javax.swing.JPanel();
        headerPanel = new javax.swing.JPanel();
        close1 = new javax.swing.JLabel();
        planIdLabel = new javax.swing.JLabel();
        contributionLabel = new javax.swing.JLabel();
        scheduleLabel = new javax.swing.JLabel();
        contrinutionScheduleLabel1 = new javax.swing.JLabel();
        contributionSchedule1 = new javax.swing.JLabel();
        contrinutionScheduleLabell2 = new javax.swing.JLabel();
        contributionSchedule2 = new javax.swing.JLabel();
        contrinutionScheduleLabel3 = new javax.swing.JLabel();
        contributionSchedule3 = new javax.swing.JLabel();
        contributionSchedule4 = new javax.swing.JLabel();
        contrinutionScheduleLabel4 = new javax.swing.JLabel();
        contributionSchedule5 = new javax.swing.JLabel();
        contrinutionScheduleLabel5 = new javax.swing.JLabel();
        contributionSchedule6 = new javax.swing.JLabel();
        contrinutionScheduleLabel6 = new javax.swing.JLabel();
        contributionSchedule7 = new javax.swing.JLabel();
        contrinutionScheduleLabel7 = new javax.swing.JLabel();
        contrinutionScheduleLabel8 = new javax.swing.JLabel();
        contributionSchedule8 = new javax.swing.JLabel();
        contributionSchedule9 = new javax.swing.JLabel();
        contrinutionScheduleLabell9 = new javax.swing.JLabel();
        contributionSchedule10 = new javax.swing.JLabel();
        contrinutionScheduleLabel10 = new javax.swing.JLabel();
        contributionSchedule11 = new javax.swing.JLabel();
        contrinutionScheduleLabel11 = new javax.swing.JLabel();
        contributionSchedule12 = new javax.swing.JLabel();
        contrinutionScheduleLabel12 = new javax.swing.JLabel();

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

        contributionLabel.setFont(new java.awt.Font("Segoe UI Black", 0, 24)); // NOI18N
        contributionLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        contributionLabel.setText("C O N T R I B U T I O N");

        scheduleLabel.setFont(new java.awt.Font("Segoe UI Black", 0, 36)); // NOI18N
        scheduleLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        scheduleLabel.setText("SCHEDULE");

        contrinutionScheduleLabel1.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        contrinutionScheduleLabel1.setText("1st Contribution");

        contributionSchedule1.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        contributionSchedule1.setText("null");
        contributionSchedule1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        contrinutionScheduleLabell2.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        contrinutionScheduleLabell2.setText("2nd Contribution ");

        contributionSchedule2.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        contributionSchedule2.setText("null");
        contributionSchedule2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        contrinutionScheduleLabel3.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        contrinutionScheduleLabel3.setText("3rd Contribution ");

        contributionSchedule3.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        contributionSchedule3.setText("null");
        contributionSchedule3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        contributionSchedule4.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        contributionSchedule4.setText("null");
        contributionSchedule4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        contrinutionScheduleLabel4.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        contrinutionScheduleLabel4.setText("4th Contribution");

        contributionSchedule5.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        contributionSchedule5.setText("null");
        contributionSchedule5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        contrinutionScheduleLabel5.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        contrinutionScheduleLabel5.setText("5th Contribution");

        contributionSchedule6.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        contributionSchedule6.setText("null");
        contributionSchedule6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        contrinutionScheduleLabel6.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        contrinutionScheduleLabel6.setText("6th Contribution ");

        contributionSchedule7.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        contributionSchedule7.setText("null");
        contributionSchedule7.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        contrinutionScheduleLabel7.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        contrinutionScheduleLabel7.setText("7th Contribution");

        contrinutionScheduleLabel8.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        contrinutionScheduleLabel8.setText("8th Contribution");

        contributionSchedule8.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        contributionSchedule8.setText("null");
        contributionSchedule8.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        contributionSchedule9.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        contributionSchedule9.setText("null");
        contributionSchedule9.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        contrinutionScheduleLabell9.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        contrinutionScheduleLabell9.setText("9th Contribution");

        contributionSchedule10.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        contributionSchedule10.setText("null");
        contributionSchedule10.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        contrinutionScheduleLabel10.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        contrinutionScheduleLabel10.setText("10th Contribution");

        contributionSchedule11.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        contributionSchedule11.setText("null");
        contributionSchedule11.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        contrinutionScheduleLabel11.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        contrinutionScheduleLabel11.setText("11th Contribution");

        contributionSchedule12.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        contributionSchedule12.setText("null");
        contributionSchedule12.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        contrinutionScheduleLabel12.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        contrinutionScheduleLabel12.setText("12th Slot Payout");

        javax.swing.GroupLayout mainPanelLayout = new javax.swing.GroupLayout(mainPanel);
        mainPanel.setLayout(mainPanelLayout);
        mainPanelLayout.setHorizontalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(headerPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(contributionLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(scheduleLabel, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(contributionSchedule1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(contrinutionScheduleLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(contrinutionScheduleLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE)
                            .addComponent(contributionSchedule3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(contrinutionScheduleLabell2, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE)
                                .addComponent(contributionSchedule2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(contributionSchedule4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(contrinutionScheduleLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE))))
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(contributionSchedule5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(contrinutionScheduleLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(contributionSchedule6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(contrinutionScheduleLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE)))
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(contributionSchedule7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(contrinutionScheduleLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(contrinutionScheduleLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE)
                            .addComponent(contributionSchedule8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(contributionSchedule9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(contrinutionScheduleLabell9, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(contributionSchedule10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(contrinutionScheduleLabel10, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE)))
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(contributionSchedule11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(contrinutionScheduleLabel11, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(contributionSchedule12, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(contrinutionScheduleLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap())
        );
        mainPanelLayout.setVerticalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, mainPanelLayout.createSequentialGroup()
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addComponent(headerPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(contributionLabel)
                        .addGap(0, 0, 0)
                        .addComponent(scheduleLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(34, 34, 34)
                        .addComponent(contrinutionScheduleLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(contributionSchedule1, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addComponent(contrinutionScheduleLabell2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(contributionSchedule2, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addComponent(contrinutionScheduleLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(contributionSchedule3, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(contrinutionScheduleLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(contributionSchedule5, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(contrinutionScheduleLabel7)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(contributionSchedule7, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(contrinutionScheduleLabell9)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(contributionSchedule9, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addComponent(contrinutionScheduleLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(contributionSchedule4, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(contrinutionScheduleLabel6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(contributionSchedule6, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(contrinutionScheduleLabel8)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(contributionSchedule8, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(contrinutionScheduleLabel10)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(contributionSchedule10, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addComponent(contrinutionScheduleLabel11)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(contributionSchedule11, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addComponent(contrinutionScheduleLabel12)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(contributionSchedule12, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)))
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
                new C_ContributionSchedulePopup().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel close1;
    private javax.swing.JLabel contributionLabel;
    private javax.swing.JLabel contributionSchedule1;
    private javax.swing.JLabel contributionSchedule10;
    private javax.swing.JLabel contributionSchedule11;
    private javax.swing.JLabel contributionSchedule12;
    private javax.swing.JLabel contributionSchedule2;
    private javax.swing.JLabel contributionSchedule3;
    private javax.swing.JLabel contributionSchedule4;
    private javax.swing.JLabel contributionSchedule5;
    private javax.swing.JLabel contributionSchedule6;
    private javax.swing.JLabel contributionSchedule7;
    private javax.swing.JLabel contributionSchedule8;
    private javax.swing.JLabel contributionSchedule9;
    private javax.swing.JLabel contrinutionScheduleLabel1;
    private javax.swing.JLabel contrinutionScheduleLabel10;
    private javax.swing.JLabel contrinutionScheduleLabel11;
    private javax.swing.JLabel contrinutionScheduleLabel12;
    private javax.swing.JLabel contrinutionScheduleLabel3;
    private javax.swing.JLabel contrinutionScheduleLabel4;
    private javax.swing.JLabel contrinutionScheduleLabel5;
    private javax.swing.JLabel contrinutionScheduleLabel6;
    private javax.swing.JLabel contrinutionScheduleLabel7;
    private javax.swing.JLabel contrinutionScheduleLabel8;
    private javax.swing.JLabel contrinutionScheduleLabell2;
    private javax.swing.JLabel contrinutionScheduleLabell9;
    private javax.swing.JPanel headerPanel;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JLabel planIdLabel;
    private javax.swing.JLabel scheduleLabel;
    // End of variables declaration//GEN-END:variables
}
