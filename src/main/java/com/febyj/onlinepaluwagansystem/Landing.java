package com.febyj.onlinepaluwagansystem;

import com.febyj.onlinepaluwagansystem.Client.C_Auth;
import com.febyj.onlinepaluwagansystem.Admin.A_Auth;
import java.awt.*;
import javax.swing.*;

public class Landing extends javax.swing.JFrame {

    public Landing() {
        initComponents();
        
        ImageIcon origLogo = new ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\logo.png");
        Image scaledLogo = origLogo.getImage().getScaledInstance(270, 60, Image.SCALE_SMOOTH);
        logo.setIcon(new ImageIcon(scaledLogo));
        
        ImageIcon origAdminImg = new ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\adminImg.png");
        Image scaledAdminImg = origAdminImg.getImage().getScaledInstance(130, 160, Image.SCALE_SMOOTH);
        adminImgContainer.setIcon(new ImageIcon(scaledAdminImg));
        
        ImageIcon origClientImg = new ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\clientImg1.png");
        Image scaledClientImg = origClientImg.getImage().getScaledInstance(130, 160, Image.SCALE_SMOOTH);
        clientImgContainer.setIcon(new ImageIcon(scaledClientImg));
        
        landingPanel.setVisible(true);
        termsPanel.setVisible(false);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        termsPanel = new javax.swing.JPanel();
        close1 = new javax.swing.JLabel();
        minimize1 = new javax.swing.JLabel();
        back1 = new javax.swing.JLabel();
        termsScroll = new javax.swing.JScrollPane();
        terms_conditions = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        landingPanel = new javax.swing.JPanel();
        logo = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        close = new javax.swing.JLabel();
        minimize = new javax.swing.JLabel();
        back = new javax.swing.JLabel();
        adminPanel = new javax.swing.JPanel();
        adminBtn = new javax.swing.JButton();
        adminImgContainer = new javax.swing.JLabel();
        clientPanel = new javax.swing.JPanel();
        clientBtn = new javax.swing.JButton();
        clientImgContainer = new javax.swing.JLabel();
        terms = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(900, 600));
        setUndecorated(true);
        setResizable(false);

        termsPanel.setBackground(new java.awt.Color(255, 255, 255));
        termsPanel.setMaximumSize(new java.awt.Dimension(850, 550));
        termsPanel.setMinimumSize(new java.awt.Dimension(850, 550));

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

        termsScroll.setBackground(new java.awt.Color(255, 255, 255));
        termsScroll.setBorder(null);
        termsScroll.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        termsScroll.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);
        termsScroll.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        terms_conditions.setBackground(new java.awt.Color(255, 255, 255));

        jLabel2.setFont(new java.awt.Font("Segoe UI Black", 0, 24)); // NOI18N
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Terms & Conditions");

        jLabel3.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel3.setText("<html>\n  <center>\n    <b><i>Effective Date: May 30, 2025</i></b><br><br>\n\n    Welcome to <b>PondoOne</b>, an online paluwagan platform designed to help Filipinos save money and reach financial goals through a secure, digital group-saving system.<br>\n    <i>Please read these Terms and Conditions carefully before using our service.</i><br><br>\n\n    <b>Acceptance of Terms</b><br>\n    By signing up for a PondoOne account or using our platform in any way, you agree to be bound by these Terms and Conditions, as well as our Privacy Policy. If you do not agree, you may not use our services.<br><br>\n\n    <b>Platform Overview</b><br>\n    PondoOne is an online paluwagan where only the Admin can create saving plans.<br>\n    Users may browse, join, and contribute to plans that match their savings goals.<br>\n    Contributions and payout schedules are clearly displayed within each plan.<br><br>\n\n    <b>Eligibility</b><br>\n    <i>To use PondoOne, you must:</i><br>\n    Be at least 18 years old<br>\n    Be a Filipino citizen or legally residing in the Philippines<br>\n    Own a valid mobile number and ID<br>\n    Have a verified payment method for deposits and withdrawals<br><br>\n\n    <b>User Responsibilities</b><br>\n    <i>As a member, you agree to:</i><br>\n    Provide accurate and complete registration information<br>\n    Make timely contributions to your chosen paluwagan plans<br>\n    Treat other users and the Admin with respect<br>\n    Use the platform lawfully and responsibly<br><br>\n\n    <b>Fees and Deductions</b><br>\n    PondoOne may charge a small platform fee for maintenance and transaction processing.<br>\n    All fees will be clearly shown before you join a plan.<br><br>\n\n    <b>Plan Cancellation and Refunds</b><br>\n    A plan may be canceled if not enough members join before the start date.<br>\n    Once a plan has started, contributions are non-refundable unless canceled by the Admin.<br><br>\n\n    <b>Account Suspension or Termination</b><br>\n    <i>We may suspend or terminate your account if:</i><br>\n    You violate these Terms and Conditions<br>\n    You miss payments or engage in fraudulent behavior<br>\n    You abuse or harass other users or the Admin<br><br>\n\n    <b>Limitation of Liability</b><br>\n    <i>PondoOne is not liable for:</i><br>\n    Any losses caused by user actions, such as missed contributions<br>\n    Payment failures caused by third-party services<br>\n    Unforeseen events (e.g., natural disasters, technical issues)<br><br>\n\n    <b>Privacy Policy</b><br>\n    All personal data is handled in accordance with our [Privacy Policy].<br>\n    We value your trust and are committed to protecting your information.<br><br>\n\n    <b>Changes to Terms</b><br>\n    PondoOne may update these Terms at any time.<br>\n    We will notify users of significant changes via email or app notification.<br><br>\n\n    <b>Contact Us</b><br>\n    <i>If you have questions, concerns, or complaints, please contact us at:</i><br>\n    pondoone_admin@gmail.com<br><br>\n\n    By continuing to use PondoOne, you agree to these Terms and Conditions.\n  </center>\n</html>\n");

        javax.swing.GroupLayout terms_conditionsLayout = new javax.swing.GroupLayout(terms_conditions);
        terms_conditions.setLayout(terms_conditionsLayout);
        terms_conditionsLayout.setHorizontalGroup(
            terms_conditionsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(terms_conditionsLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, 583, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(terms_conditionsLayout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 560, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        terms_conditionsLayout.setVerticalGroup(
            terms_conditionsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(terms_conditionsLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2)
                .addGap(18, 18, 18)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 1069, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        termsScroll.setViewportView(terms_conditions);

        javax.swing.GroupLayout termsPanelLayout = new javax.swing.GroupLayout(termsPanel);
        termsPanel.setLayout(termsPanelLayout);
        termsPanelLayout.setHorizontalGroup(
            termsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, termsPanelLayout.createSequentialGroup()
                .addContainerGap(149, Short.MAX_VALUE)
                .addComponent(termsScroll, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(73, 73, 73)
                .addComponent(back1, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(minimize1, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(close1, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        termsPanelLayout.setVerticalGroup(
            termsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(termsPanelLayout.createSequentialGroup()
                .addGroup(termsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(close1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(minimize1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addComponent(back1, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(549, Short.MAX_VALUE))
            .addComponent(termsScroll, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
        );

        landingPanel.setBackground(new java.awt.Color(244, 244, 244));

        logo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        jLabel1.setFont(new java.awt.Font("Sans Serif Collection", 2, 18)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Your Trusted Online Savings Partner");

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
        back.setForeground(new java.awt.Color(153, 153, 153));
        back.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        back.setText("<");
        back.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        back.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                backMouseClicked(evt);
            }
        });

        adminPanel.setBackground(new java.awt.Color(244, 244, 244));

        adminBtn.setBackground(new java.awt.Color(52, 152, 219));
        adminBtn.setFont(new java.awt.Font("Sans Serif Collection", 0, 12)); // NOI18N
        adminBtn.setText("ADMIN");
        adminBtn.setBorder(null);
        adminBtn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        adminBtn.setFocusPainted(false);
        adminBtn.setFocusable(false);
        adminBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                adminBtnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                adminBtnMouseExited(evt);
            }
        });
        adminBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                adminBtnActionPerformed(evt);
            }
        });

        adminImgContainer.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        adminImgContainer.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        adminImgContainer.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                adminImgContainerMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                adminImgContainerMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                adminImgContainerMouseExited(evt);
            }
        });

        javax.swing.GroupLayout adminPanelLayout = new javax.swing.GroupLayout(adminPanel);
        adminPanel.setLayout(adminPanelLayout);
        adminPanelLayout.setHorizontalGroup(
            adminPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(adminPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(adminImgContainer, javax.swing.GroupLayout.DEFAULT_SIZE, 163, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(adminPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(adminPanelLayout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(adminBtn, javax.swing.GroupLayout.DEFAULT_SIZE, 163, Short.MAX_VALUE)
                    .addContainerGap()))
        );
        adminPanelLayout.setVerticalGroup(
            adminPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(adminPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(adminImgContainer, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(44, Short.MAX_VALUE))
            .addGroup(adminPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, adminPanelLayout.createSequentialGroup()
                    .addContainerGap(161, Short.MAX_VALUE)
                    .addComponent(adminBtn)
                    .addContainerGap()))
        );

        clientPanel.setBackground(new java.awt.Color(244, 244, 244));

        clientBtn.setBackground(new java.awt.Color(118, 204, 118));
        clientBtn.setFont(new java.awt.Font("Sans Serif Collection", 0, 12)); // NOI18N
        clientBtn.setText("CLIENT");
        clientBtn.setBorder(null);
        clientBtn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        clientBtn.setFocusPainted(false);
        clientBtn.setFocusable(false);
        clientBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                clientBtnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                clientBtnMouseExited(evt);
            }
        });
        clientBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clientBtnActionPerformed(evt);
            }
        });

        clientImgContainer.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        clientImgContainer.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        clientImgContainer.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                clientImgContainerMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                clientImgContainerMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                clientImgContainerMouseExited(evt);
            }
        });
        clientImgContainer.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                clientImgContainerKeyPressed(evt);
            }
        });

        javax.swing.GroupLayout clientPanelLayout = new javax.swing.GroupLayout(clientPanel);
        clientPanel.setLayout(clientPanelLayout);
        clientPanelLayout.setHorizontalGroup(
            clientPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(clientPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(clientImgContainer, javax.swing.GroupLayout.DEFAULT_SIZE, 163, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(clientPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(clientPanelLayout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(clientBtn, javax.swing.GroupLayout.DEFAULT_SIZE, 163, Short.MAX_VALUE)
                    .addContainerGap()))
        );
        clientPanelLayout.setVerticalGroup(
            clientPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(clientPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(clientImgContainer, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(44, Short.MAX_VALUE))
            .addGroup(clientPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, clientPanelLayout.createSequentialGroup()
                    .addContainerGap(161, Short.MAX_VALUE)
                    .addComponent(clientBtn)
                    .addContainerGap()))
        );

        clientBtn.getAccessibleContext().setAccessibleName("ADMIN");

        terms.setFont(new java.awt.Font("Sans Serif Collection", 0, 12)); // NOI18N
        terms.setForeground(new java.awt.Color(102, 102, 255));
        terms.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        terms.setText("Read Terms & Conditions");
        terms.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        terms.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                termsMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                termsMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                termsMouseExited(evt);
            }
        });

        javax.swing.GroupLayout landingPanelLayout = new javax.swing.GroupLayout(landingPanel);
        landingPanel.setLayout(landingPanelLayout);
        landingPanelLayout.setHorizontalGroup(
            landingPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(landingPanelLayout.createSequentialGroup()
                .addGroup(landingPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, landingPanelLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(back, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(minimize, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(close, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, landingPanelLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(logo, javax.swing.GroupLayout.PREFERRED_SIZE, 270, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(312, 312, 312))
            .addGroup(landingPanelLayout.createSequentialGroup()
                .addGroup(landingPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(landingPanelLayout.createSequentialGroup()
                        .addGap(266, 266, 266)
                        .addComponent(adminPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(clientPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(landingPanelLayout.createSequentialGroup()
                        .addGap(362, 362, 362)
                        .addComponent(terms, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(0, 278, Short.MAX_VALUE))
        );
        landingPanelLayout.setVerticalGroup(
            landingPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(landingPanelLayout.createSequentialGroup()
                .addGroup(landingPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(minimize, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addComponent(close, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(back, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 82, Short.MAX_VALUE)
                .addComponent(logo, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addGroup(landingPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(clientPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(adminPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 106, Short.MAX_VALUE)
                .addComponent(terms, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(termsPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(landingPanel, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(termsPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(landingPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        setSize(new java.awt.Dimension(900, 600));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void adminBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_adminBtnActionPerformed
        A_Auth admin = new A_Auth();
        admin.setVisible(true);
        
        this.dispose();
    }//GEN-LAST:event_adminBtnActionPerformed

    private void closeMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_closeMouseClicked
        System.exit(0);
    }//GEN-LAST:event_closeMouseClicked

    private void minimizeMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_minimizeMouseClicked
        this.setState(JFrame.ICONIFIED);
    }//GEN-LAST:event_minimizeMouseClicked

    private void backMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_backMouseClicked
        
    }//GEN-LAST:event_backMouseClicked

    private void clientBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clientBtnActionPerformed
        C_Auth client = new C_Auth();
        client.setVisible(true);

        this.dispose();
    }//GEN-LAST:event_clientBtnActionPerformed

    private void adminImgContainerMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_adminImgContainerMouseClicked
        new A_Auth().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_adminImgContainerMouseClicked

    private void clientImgContainerKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_clientImgContainerKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_clientImgContainerKeyPressed

    private void clientImgContainerMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_clientImgContainerMouseClicked
        new C_Auth().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_clientImgContainerMouseClicked

    private void adminImgContainerMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_adminImgContainerMouseEntered
        ImageIcon origAdminImg = new ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\adminImg.png");
        Image scaledAdminImg = origAdminImg.getImage().getScaledInstance(135, 165, Image.SCALE_SMOOTH);
        adminImgContainer.setIcon(new ImageIcon(scaledAdminImg));
    }//GEN-LAST:event_adminImgContainerMouseEntered

    private void adminImgContainerMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_adminImgContainerMouseExited
        ImageIcon origAdminImg = new ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\adminImg.png");
        Image scaledAdminImg = origAdminImg.getImage().getScaledInstance(130, 160, Image.SCALE_SMOOTH);
        adminImgContainer.setIcon(new ImageIcon(scaledAdminImg));
    }//GEN-LAST:event_adminImgContainerMouseExited

    private void clientImgContainerMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_clientImgContainerMouseEntered
        ImageIcon origClientImg = new ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\clientImg1.png");
        Image scaledClientImg = origClientImg.getImage().getScaledInstance(135, 165, Image.SCALE_SMOOTH);
        clientImgContainer.setIcon(new ImageIcon(scaledClientImg));
    }//GEN-LAST:event_clientImgContainerMouseEntered

    private void clientImgContainerMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_clientImgContainerMouseExited
        ImageIcon origClientImg = new ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\clientImg1.png");
        Image scaledClientImg = origClientImg.getImage().getScaledInstance(130, 160, Image.SCALE_SMOOTH);
        clientImgContainer.setIcon(new ImageIcon(scaledClientImg));
    }//GEN-LAST:event_clientImgContainerMouseExited

    private void adminBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_adminBtnMouseEntered
        adminBtn.setBackground(new Color(32,132,199));
    }//GEN-LAST:event_adminBtnMouseEntered

    private void adminBtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_adminBtnMouseExited
        adminBtn.setBackground(new Color(52,152,219));
    }//GEN-LAST:event_adminBtnMouseExited

    private void clientBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_clientBtnMouseEntered
        clientBtn.setBackground(new Color(98,184,98));
    }//GEN-LAST:event_clientBtnMouseEntered

    private void clientBtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_clientBtnMouseExited
        clientBtn.setBackground(new Color(118,204,118));
    }//GEN-LAST:event_clientBtnMouseExited

    private void termsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_termsMouseClicked
        termsPanel.setVisible(true);
        landingPanel.setVisible(false);
    }//GEN-LAST:event_termsMouseClicked

    private void termsMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_termsMouseEntered
        terms.setText("<html><u>Read Terms & Conditions</u></html>");
    }//GEN-LAST:event_termsMouseEntered

    private void termsMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_termsMouseExited
        terms.setText("Read Terms & Conditions");
    }//GEN-LAST:event_termsMouseExited

    private void close1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_close1MouseClicked
        this.dispose();
    }//GEN-LAST:event_close1MouseClicked

    private void minimize1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_minimize1MouseClicked
        this.setState(JFrame.ICONIFIED);
    }//GEN-LAST:event_minimize1MouseClicked

    private void back1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_back1MouseClicked
        termsPanel.setVisible(false);
        landingPanel.setVisible(true);
    }//GEN-LAST:event_back1MouseClicked

    private void closeMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_closeMouseEntered
         close.setForeground(new Color(255,102,102));
    }//GEN-LAST:event_closeMouseEntered

    private void closeMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_closeMouseExited
        close.setForeground(new Color(0,0,0));
    }//GEN-LAST:event_closeMouseExited

    private void close1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_close1MouseEntered
        close1.setForeground(new Color(255,102,102));
    }//GEN-LAST:event_close1MouseEntered

    private void close1MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_close1MouseExited
       close1.setForeground(new Color(0,0,0));
    }//GEN-LAST:event_close1MouseExited

    private void minimizeMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_minimizeMouseEntered
        minimize.setForeground(new Color(200, 200, 200));
    }//GEN-LAST:event_minimizeMouseEntered

    private void minimizeMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_minimizeMouseExited
        minimize.setForeground(new Color(0, 0, 0));
    }//GEN-LAST:event_minimizeMouseExited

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
            java.util.logging.Logger.getLogger(Landing.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Landing.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Landing.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Landing.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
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
                new Landing().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton adminBtn;
    private javax.swing.JLabel adminImgContainer;
    private javax.swing.JPanel adminPanel;
    private javax.swing.JLabel back;
    private javax.swing.JLabel back1;
    private javax.swing.JButton clientBtn;
    private javax.swing.JLabel clientImgContainer;
    private javax.swing.JPanel clientPanel;
    private javax.swing.JLabel close;
    private javax.swing.JLabel close1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel landingPanel;
    private javax.swing.JLabel logo;
    private javax.swing.JLabel minimize;
    private javax.swing.JLabel minimize1;
    private javax.swing.JLabel terms;
    private javax.swing.JPanel termsPanel;
    private javax.swing.JScrollPane termsScroll;
    private javax.swing.JPanel terms_conditions;
    // End of variables declaration//GEN-END:variables
}
