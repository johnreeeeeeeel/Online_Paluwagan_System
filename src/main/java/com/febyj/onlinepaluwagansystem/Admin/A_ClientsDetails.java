package com.febyj.onlinepaluwagansystem.Admin;

import java.awt.Color;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class A_ClientsDetails extends javax.swing.JFrame {
    
    private int clientId;
    
    public A_ClientsDetails(int clientId) {
        initComponents();
        this.clientId = clientId;
    }

    public A_ClientsDetails() {
        initComponents();
    }
    
    public int getClientId() {
        return clientId;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainPanel = new javax.swing.JPanel();
        back2 = new javax.swing.JLabel();
        close2 = new javax.swing.JLabel();
        minimize2 = new javax.swing.JLabel();
        sidePanel1 = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        clientListBtn1 = new javax.swing.JButton();
        paluwaganPlansBtn1 = new javax.swing.JButton();
        releasePayoutBtn1 = new javax.swing.JButton();
        addPlanBtn1 = new javax.swing.JButton();
        signOut1 = new javax.swing.JLabel();
        dashboardBtn = new javax.swing.JButton();
        clientDetailsScroll = new javax.swing.JScrollPane();
        detailsPanel = new javax.swing.JPanel();
        personalInfoLAbel = new javax.swing.JLabel();
        lastnameLabel = new javax.swing.JLabel();
        firstnameLabel = new javax.swing.JLabel();
        middlenameLabel = new javax.swing.JLabel();
        sexLabel = new javax.swing.JLabel();
        birthdateLabel = new javax.swing.JLabel();
        contactInfoLabel = new javax.swing.JLabel();
        phonenumberLabel = new javax.swing.JLabel();
        emailaddressLabel = new javax.swing.JLabel();
        addressInfoLabel = new javax.swing.JLabel();
        countryLabel = new javax.swing.JLabel();
        regionLabel = new javax.swing.JLabel();
        provinceLabel = new javax.swing.JLabel();
        cityLabel = new javax.swing.JLabel();
        barangayLabel = new javax.swing.JLabel();
        accountInfoLabel = new javax.swing.JLabel();
        idLabel = new javax.swing.JLabel();
        statusLabel = new javax.swing.JLabel();
        usernameLabel = new javax.swing.JLabel();
        gcashnumberLabel = new javax.swing.JLabel();
        lastnameDisplay = new javax.swing.JLabel();
        firstnameDisplay = new javax.swing.JLabel();
        middlenameDisplay = new javax.swing.JLabel();
        sexDisplay = new javax.swing.JLabel();
        birthdateDisplay = new javax.swing.JLabel();
        phonenumberDisplay = new javax.swing.JLabel();
        gcashnumberDisplay = new javax.swing.JLabel();
        emailaddressDisplay = new javax.swing.JLabel();
        countryDisplay = new javax.swing.JLabel();
        regionDisplay = new javax.swing.JLabel();
        provinceDisplay = new javax.swing.JLabel();
        cityDisplay = new javax.swing.JLabel();
        barangayDisplay = new javax.swing.JLabel();
        idDisplay = new javax.swing.JLabel();
        usernameDisplay = new javax.swing.JLabel();
        statusDisplay = new javax.swing.JLabel();
        jLabel58 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(900, 601));
        setUndecorated(true);
        setResizable(false);

        mainPanel.setBackground(new java.awt.Color(255, 255, 255));

        back2.setBackground(new java.awt.Color(0, 0, 0));
        back2.setFont(new java.awt.Font("Sans Serif Collection", 1, 24)); // NOI18N
        back2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        back2.setText("<");
        back2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        back2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                back2MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                back2MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                back2MouseExited(evt);
            }
        });

        close2.setFont(new java.awt.Font("Sans Serif Collection", 1, 18)); // NOI18N
        close2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        close2.setText("X");
        close2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        close2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                close2MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                close2MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                close2MouseExited(evt);
            }
        });

        minimize2.setFont(new java.awt.Font("Sans Serif Collection", 1, 36)); // NOI18N
        minimize2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        minimize2.setText("-");
        minimize2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        minimize2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                minimize2MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                minimize2MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                minimize2MouseExited(evt);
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
        clientListBtn1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(118, 204, 118), 3));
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
        releasePayoutBtn1.setBorder(null);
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

        clientDetailsScroll.setBorder(null);
        clientDetailsScroll.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        clientDetailsScroll.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);
        clientDetailsScroll.setMaximumSize(new java.awt.Dimension(700, 1120));
        clientDetailsScroll.setMinimumSize(new java.awt.Dimension(700, 450));

        detailsPanel.setBackground(new java.awt.Color(255, 255, 255));
        detailsPanel.setMaximumSize(new java.awt.Dimension(700, 450));
        detailsPanel.setMinimumSize(new java.awt.Dimension(700, 450));

        personalInfoLAbel.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        personalInfoLAbel.setText("Personal Information");

        lastnameLabel.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        lastnameLabel.setText("Last Name");

        firstnameLabel.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        firstnameLabel.setText("First Name");

        middlenameLabel.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        middlenameLabel.setText("Middle Name");

        sexLabel.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        sexLabel.setText("Sex");

        birthdateLabel.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        birthdateLabel.setText("Birth Date");

        contactInfoLabel.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        contactInfoLabel.setText("Contact Information");

        phonenumberLabel.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        phonenumberLabel.setText("Phone Number");

        emailaddressLabel.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        emailaddressLabel.setText("Email Address");

        addressInfoLabel.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        addressInfoLabel.setText("Address Information");

        countryLabel.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        countryLabel.setText("Country");

        regionLabel.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        regionLabel.setText("Region");

        provinceLabel.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        provinceLabel.setText("Province");

        cityLabel.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        cityLabel.setText("City");

        barangayLabel.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        barangayLabel.setText("Barangay");

        accountInfoLabel.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        accountInfoLabel.setText("Account Information");

        idLabel.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        idLabel.setText("ID");

        statusLabel.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        statusLabel.setText("Status");

        usernameLabel.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        usernameLabel.setText("Username");

        gcashnumberLabel.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        gcashnumberLabel.setText("GCash Number");

        lastnameDisplay.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N

        firstnameDisplay.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N

        middlenameDisplay.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N

        sexDisplay.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N

        birthdateDisplay.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N

        phonenumberDisplay.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N

        gcashnumberDisplay.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N

        emailaddressDisplay.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N

        countryDisplay.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N

        regionDisplay.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N

        provinceDisplay.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N

        cityDisplay.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N

        barangayDisplay.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N

        idDisplay.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N

        usernameDisplay.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N

        statusDisplay.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N

        javax.swing.GroupLayout detailsPanelLayout = new javax.swing.GroupLayout(detailsPanel);
        detailsPanel.setLayout(detailsPanelLayout);
        detailsPanelLayout.setHorizontalGroup(
            detailsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(detailsPanelLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(detailsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(detailsPanelLayout.createSequentialGroup()
                        .addComponent(regionLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(regionDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(detailsPanelLayout.createSequentialGroup()
                        .addGroup(detailsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(contactInfoLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(personalInfoLAbel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(addressInfoLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(detailsPanelLayout.createSequentialGroup()
                                .addGroup(detailsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(detailsPanelLayout.createSequentialGroup()
                                        .addComponent(cityLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(cityDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(detailsPanelLayout.createSequentialGroup()
                                        .addComponent(provinceLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(provinceDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(detailsPanelLayout.createSequentialGroup()
                                        .addComponent(barangayLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(barangayDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(44, 44, 44))
                            .addComponent(accountInfoLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(detailsPanelLayout.createSequentialGroup()
                                .addGroup(detailsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(detailsPanelLayout.createSequentialGroup()
                                        .addComponent(phonenumberLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(phonenumberDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(detailsPanelLayout.createSequentialGroup()
                                        .addComponent(emailaddressLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(emailaddressDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(detailsPanelLayout.createSequentialGroup()
                                        .addComponent(countryLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(countryDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(detailsPanelLayout.createSequentialGroup()
                                        .addComponent(statusLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(statusDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(detailsPanelLayout.createSequentialGroup()
                                        .addComponent(gcashnumberLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(gcashnumberDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(detailsPanelLayout.createSequentialGroup()
                                        .addComponent(middlenameLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(middlenameDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(detailsPanelLayout.createSequentialGroup()
                                        .addComponent(lastnameLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(lastnameDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(detailsPanelLayout.createSequentialGroup()
                                        .addComponent(birthdateLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(birthdateDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(detailsPanelLayout.createSequentialGroup()
                                        .addComponent(sexLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(sexDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(detailsPanelLayout.createSequentialGroup()
                                        .addComponent(firstnameLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(firstnameDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addContainerGap(275, Short.MAX_VALUE))
                    .addGroup(detailsPanelLayout.createSequentialGroup()
                        .addGroup(detailsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(detailsPanelLayout.createSequentialGroup()
                                .addComponent(usernameLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(usernameDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(detailsPanelLayout.createSequentialGroup()
                                .addComponent(idLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(idDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        detailsPanelLayout.setVerticalGroup(
            detailsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(detailsPanelLayout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(personalInfoLAbel, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(detailsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lastnameLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lastnameDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(detailsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(firstnameLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(firstnameDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(detailsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(middlenameLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(middlenameDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(detailsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(birthdateLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(birthdateDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(detailsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(sexLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(sexDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(contactInfoLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(detailsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(phonenumberLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(phonenumberDisplay, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(detailsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(gcashnumberDisplay, javax.swing.GroupLayout.DEFAULT_SIZE, 20, Short.MAX_VALUE)
                    .addComponent(gcashnumberLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 20, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(detailsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(emailaddressLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(emailaddressDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(addressInfoLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(detailsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(countryLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(countryDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(detailsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(regionLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(regionDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(detailsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(provinceLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(provinceDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(detailsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(cityLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cityDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(detailsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(barangayLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(barangayDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(accountInfoLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(detailsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(idLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(idDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(detailsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(usernameLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(usernameDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(detailsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(statusLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(statusDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30))
        );

        clientDetailsScroll.setViewportView(detailsPanel);

        jLabel58.setFont(new java.awt.Font("Segoe UI Black", 0, 36)); // NOI18N
        jLabel58.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel58.setText("Client Profile");

        javax.swing.GroupLayout mainPanelLayout = new javax.swing.GroupLayout(mainPanel);
        mainPanel.setLayout(mainPanelLayout);
        mainPanelLayout.setHorizontalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, mainPanelLayout.createSequentialGroup()
                .addComponent(sidePanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addComponent(jLabel58)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(back2, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(minimize2, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(close2, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(clientDetailsScroll, javax.swing.GroupLayout.PREFERRED_SIZE, 622, Short.MAX_VALUE))
                .addGap(22, 22, 22))
        );
        mainPanelLayout.setVerticalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(minimize2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                                .addComponent(close2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(back2, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                            .addComponent(jLabel58, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addComponent(clientDetailsScroll, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                    .addComponent(sidePanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(mainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(mainPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        setSize(new java.awt.Dimension(900, 601));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void close2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_close2MouseClicked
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
    }//GEN-LAST:event_close2MouseClicked

    private void minimize2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_minimize2MouseClicked
        this.setState(JFrame.ICONIFIED);
    }//GEN-LAST:event_minimize2MouseClicked

    private void back2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_back2MouseClicked
        A_ClientLists clientLists = new A_ClientLists();
        clientLists.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_back2MouseClicked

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

        int choice = (int) optionPane.getValue();
        if (choice == JOptionPane.YES_OPTION) {
            new A_Auth().setVisible(true);
            this.dispose();
        }
        else {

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

    private void close2MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_close2MouseEntered
        close2.setForeground(new Color(255,102,102));
    }//GEN-LAST:event_close2MouseEntered

    private void close2MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_close2MouseExited
        close2.setForeground(new Color(0,0,0));
    }//GEN-LAST:event_close2MouseExited

    private void minimize2MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_minimize2MouseEntered
        minimize2.setForeground(new Color(200, 200, 200));
    }//GEN-LAST:event_minimize2MouseEntered

    private void minimize2MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_minimize2MouseExited
        minimize2.setForeground(new Color(0, 0, 0));
    }//GEN-LAST:event_minimize2MouseExited

    private void back2MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_back2MouseEntered
        back2.setForeground(new Color(200, 200, 200));
    }//GEN-LAST:event_back2MouseEntered

    private void back2MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_back2MouseExited
        back2.setForeground(new Color(0, 0, 0));
    }//GEN-LAST:event_back2MouseExited

    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new A_ClientsDetails().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel accountInfoLabel;
    private javax.swing.JButton addPlanBtn1;
    private javax.swing.JLabel addressInfoLabel;
    private javax.swing.JLabel back2;
    public javax.swing.JLabel barangayDisplay;
    private javax.swing.JLabel barangayLabel;
    public javax.swing.JLabel birthdateDisplay;
    private javax.swing.JLabel birthdateLabel;
    public javax.swing.JLabel cityDisplay;
    private javax.swing.JLabel cityLabel;
    private javax.swing.JScrollPane clientDetailsScroll;
    private javax.swing.JButton clientListBtn1;
    private javax.swing.JLabel close2;
    private javax.swing.JLabel contactInfoLabel;
    public javax.swing.JLabel countryDisplay;
    private javax.swing.JLabel countryLabel;
    private javax.swing.JButton dashboardBtn;
    private javax.swing.JPanel detailsPanel;
    public javax.swing.JLabel emailaddressDisplay;
    private javax.swing.JLabel emailaddressLabel;
    public javax.swing.JLabel firstnameDisplay;
    private javax.swing.JLabel firstnameLabel;
    public javax.swing.JLabel gcashnumberDisplay;
    private javax.swing.JLabel gcashnumberLabel;
    public javax.swing.JLabel idDisplay;
    private javax.swing.JLabel idLabel;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel58;
    private javax.swing.JLabel jLabel9;
    public javax.swing.JLabel lastnameDisplay;
    private javax.swing.JLabel lastnameLabel;
    private javax.swing.JPanel mainPanel;
    public javax.swing.JLabel middlenameDisplay;
    private javax.swing.JLabel middlenameLabel;
    private javax.swing.JLabel minimize2;
    private javax.swing.JButton paluwaganPlansBtn1;
    private javax.swing.JLabel personalInfoLAbel;
    public javax.swing.JLabel phonenumberDisplay;
    private javax.swing.JLabel phonenumberLabel;
    public javax.swing.JLabel provinceDisplay;
    private javax.swing.JLabel provinceLabel;
    public javax.swing.JLabel regionDisplay;
    private javax.swing.JLabel regionLabel;
    private javax.swing.JButton releasePayoutBtn1;
    public javax.swing.JLabel sexDisplay;
    private javax.swing.JLabel sexLabel;
    private javax.swing.JPanel sidePanel1;
    private javax.swing.JLabel signOut1;
    public javax.swing.JLabel statusDisplay;
    private javax.swing.JLabel statusLabel;
    public javax.swing.JLabel usernameDisplay;
    private javax.swing.JLabel usernameLabel;
    // End of variables declaration//GEN-END:variables
}
