package com.febyj.onlinepaluwagansystem.Client;

import java.awt.*;
import java.sql.*;
import javax.swing.*;

public class C_MyProfile extends javax.swing.JFrame {
    
    private Connection connection;
    private int loggedInClientId;

    public C_MyProfile() {
        initComponents();
        Connect();
        
        ImageIcon origLogo = new ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\profileIcon1.png");
        Image scaledLogo = origLogo.getImage().getScaledInstance(140, 140, Image.SCALE_SMOOTH);
        profileCont.setIcon(new ImageIcon(scaledLogo));
    }
    
    public C_MyProfile(int clientId) {
        initComponents();
        this.loggedInClientId = clientId;
        Connect();
        displayClientDetails(this.loggedInClientId);
        
        ImageIcon origLogo = new ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\profileIcon1.png");
        Image scaledLogo = origLogo.getImage().getScaledInstance(140, 140, Image.SCALE_SMOOTH);
        profileCont.setIcon(new ImageIcon(scaledLogo));
    }

    public int getClientId() {
        return loggedInClientId;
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

    public void displayClientDetails(int clientId) {
        if (connection != null) {
            String selectQuery = "SELECT * FROM clients WHERE id = ?";
            try (PreparedStatement pstmt = connection.prepareStatement(selectQuery)) {
                pstmt.setInt(1, clientId);
                ResultSet rs = pstmt.executeQuery();
               if (rs.next()) {
                    idDisplay.setText(rs.getString("id"));
                    usernameDisplay.setText(rs.getString("username"));
                    statusDisplay.setText(rs.getString("status"));
                    firstnameDisplay.setText(rs.getString("first_name"));
                    middlenameDisplay.setText(rs.getString("middle_name"));
                    lastnameDisplay.setText(rs.getString("last_name"));
                    sexDisplay.setText(rs.getString("sex"));
                    birthdateDisplay.setText(rs.getString("birth_date"));
                    phonenumberDisplay.setText(rs.getString("phone_number"));
                    gcashnumberDisplay.setText(rs.getString("gcash_number"));
                    emailaddressDisplay.setText(rs.getString("email_address"));
                    countryDisplay.setText(rs.getString("country"));
                    regionDisplay.setText(rs.getString("region"));
                    provinceDisplay.setText(rs.getString("province"));
                    cityDisplay.setText(rs.getString("city"));
                    barangayDisplay.setText(rs.getString("barangay"));
                } else {
                    showError("No details found for client ID: " + clientId);
                }
            } catch (SQLException ex) {
                showError("Error retrieving client details: " + ex.getMessage());
            }
        } else {
            showError("Database connection is not established.");
        }
    }


    private void showError(String message) {
        JOptionPane.showMessageDialog(null, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainPanel = new javax.swing.JPanel();
        sidePanel = new javax.swing.JPanel();
        myProfileBtn = new javax.swing.JButton();
        signOut1 = new javax.swing.JLabel();
        profileCont = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        changePasswordBtn = new javax.swing.JLabel();
        editProfileBtn = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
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
        back = new javax.swing.JLabel();
        close = new javax.swing.JLabel();
        minimize = new javax.swing.JLabel();
        jLabel58 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(900, 601));
        setUndecorated(true);
        setResizable(false);

        mainPanel.setBackground(new java.awt.Color(255, 255, 255));

        sidePanel.setBackground(new java.awt.Color(51, 51, 51));
        sidePanel.setMaximumSize(new java.awt.Dimension(255, 601));
        sidePanel.setMinimumSize(new java.awt.Dimension(255, 601));

        myProfileBtn.setBackground(new java.awt.Color(102, 102, 255));
        myProfileBtn.setFont(new java.awt.Font("Segoe UI Light", 1, 14)); // NOI18N
        myProfileBtn.setForeground(new java.awt.Color(255, 255, 255));
        myProfileBtn.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\profileIcon.png")); // NOI18N
        myProfileBtn.setText("My Profile");
        myProfileBtn.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(118, 204, 118), 3));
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

        profileCont.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        profileCont.setForeground(new java.awt.Color(255, 255, 255));
        profileCont.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\keyIcon.png")); // NOI18N
        jLabel1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        changePasswordBtn.setFont(new java.awt.Font("Segoe UI Semibold", 0, 13)); // NOI18N
        changePasswordBtn.setForeground(new java.awt.Color(255, 255, 255));
        changePasswordBtn.setText("Change Password");
        changePasswordBtn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        changePasswordBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                changePasswordBtnMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                changePasswordBtnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                changePasswordBtnMouseExited(evt);
            }
        });

        editProfileBtn.setFont(new java.awt.Font("Segoe UI Semibold", 0, 13)); // NOI18N
        editProfileBtn.setForeground(new java.awt.Color(255, 255, 255));
        editProfileBtn.setText("Edit Profile");
        editProfileBtn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        editProfileBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                editProfileBtnMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                editProfileBtnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                editProfileBtnMouseExited(evt);
            }
        });

        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setIcon(new javax.swing.ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\editIcon.png")); // NOI18N
        jLabel3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        javax.swing.GroupLayout sidePanelLayout = new javax.swing.GroupLayout(sidePanel);
        sidePanel.setLayout(sidePanelLayout);
        sidePanelLayout.setHorizontalGroup(
            sidePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(sidePanelLayout.createSequentialGroup()
                .addGroup(sidePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(sidePanelLayout.createSequentialGroup()
                        .addGap(51, 51, 51)
                        .addComponent(profileCont, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(sidePanelLayout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addGroup(sidePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(sidePanelLayout.createSequentialGroup()
                                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(editProfileBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(sidePanelLayout.createSequentialGroup()
                                .addGroup(sidePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addGroup(sidePanelLayout.createSequentialGroup()
                                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(changePasswordBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                    .addComponent(myProfileBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(signOut1, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(0, 0, Short.MAX_VALUE)))))
                .addContainerGap(31, Short.MAX_VALUE))
        );
        sidePanelLayout.setVerticalGroup(
            sidePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(sidePanelLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(profileCont, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(46, 46, 46)
                .addGroup(sidePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(editProfileBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(sidePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(changePasswordBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(myProfileBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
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
                .addGap(260, 260, 260))
        );

        clientDetailsScroll.setViewportView(detailsPanel);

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

        jLabel58.setFont(new java.awt.Font("Segoe UI Black", 0, 36)); // NOI18N
        jLabel58.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel58.setText("My Profile");

        javax.swing.GroupLayout mainPanelLayout = new javax.swing.GroupLayout(mainPanel);
        mainPanel.setLayout(mainPanelLayout);
        mainPanelLayout.setHorizontalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(sidePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(clientDetailsScroll, javax.swing.GroupLayout.PREFERRED_SIZE, 568, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 65, Short.MAX_VALUE))
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addGap(31, 31, 31)
                        .addComponent(jLabel58)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(back, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(minimize, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(close, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        mainPanelLayout.setVerticalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(minimize, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(back, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel58, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(close, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addComponent(clientDetailsScroll, javax.swing.GroupLayout.PREFERRED_SIZE, 534, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(sidePanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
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
            .addComponent(mainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        setSize(new java.awt.Dimension(900, 601));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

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
        new C_MyProfile(loggedInClientId).setVisible(true);
        this.dispose();
    }//GEN-LAST:event_myProfileBtnActionPerformed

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

    private void editProfileBtnMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_editProfileBtnMouseClicked
        C_EditProfile updateProfile = new C_EditProfile(loggedInClientId);
        updateProfile.setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_editProfileBtnMouseClicked

    private void changePasswordBtnMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_changePasswordBtnMouseClicked
        C_ChangePassword changePass = new C_ChangePassword(loggedInClientId);
        changePass.setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_changePasswordBtnMouseClicked

    private void editProfileBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_editProfileBtnMouseEntered
        editProfileBtn.setForeground(new Color(102,102,255));
    }//GEN-LAST:event_editProfileBtnMouseEntered

    private void editProfileBtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_editProfileBtnMouseExited
        editProfileBtn.setForeground(new Color(255,255,255));
    }//GEN-LAST:event_editProfileBtnMouseExited

    private void changePasswordBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_changePasswordBtnMouseEntered
        changePasswordBtn.setForeground(new Color(102,102,255));
    }//GEN-LAST:event_changePasswordBtnMouseEntered

    private void changePasswordBtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_changePasswordBtnMouseExited
        changePasswordBtn.setForeground(new Color(255,255,255));
    }//GEN-LAST:event_changePasswordBtnMouseExited

    private void closeMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_closeMouseEntered
        close.setForeground(new Color(255,102,102));
    }//GEN-LAST:event_closeMouseEntered

    private void closeMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_closeMouseExited
        close.setForeground(new Color(0,0,0));
    }//GEN-LAST:event_closeMouseExited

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

    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new C_MyProfile().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel accountInfoLabel;
    private javax.swing.JLabel addressInfoLabel;
    private javax.swing.JLabel back;
    public javax.swing.JLabel barangayDisplay;
    private javax.swing.JLabel barangayLabel;
    public javax.swing.JLabel birthdateDisplay;
    private javax.swing.JLabel birthdateLabel;
    private javax.swing.JLabel changePasswordBtn;
    public javax.swing.JLabel cityDisplay;
    private javax.swing.JLabel cityLabel;
    private javax.swing.JScrollPane clientDetailsScroll;
    private javax.swing.JLabel close;
    private javax.swing.JLabel contactInfoLabel;
    public javax.swing.JLabel countryDisplay;
    private javax.swing.JLabel countryLabel;
    private javax.swing.JPanel detailsPanel;
    private javax.swing.JLabel editProfileBtn;
    public javax.swing.JLabel emailaddressDisplay;
    private javax.swing.JLabel emailaddressLabel;
    public javax.swing.JLabel firstnameDisplay;
    private javax.swing.JLabel firstnameLabel;
    public javax.swing.JLabel gcashnumberDisplay;
    private javax.swing.JLabel gcashnumberLabel;
    public javax.swing.JLabel idDisplay;
    private javax.swing.JLabel idLabel;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel58;
    public javax.swing.JLabel lastnameDisplay;
    private javax.swing.JLabel lastnameLabel;
    private javax.swing.JPanel mainPanel;
    public javax.swing.JLabel middlenameDisplay;
    private javax.swing.JLabel middlenameLabel;
    private javax.swing.JLabel minimize;
    private javax.swing.JButton myProfileBtn;
    private javax.swing.JLabel personalInfoLAbel;
    public javax.swing.JLabel phonenumberDisplay;
    private javax.swing.JLabel phonenumberLabel;
    private javax.swing.JLabel profileCont;
    public javax.swing.JLabel provinceDisplay;
    private javax.swing.JLabel provinceLabel;
    public javax.swing.JLabel regionDisplay;
    private javax.swing.JLabel regionLabel;
    public javax.swing.JLabel sexDisplay;
    private javax.swing.JLabel sexLabel;
    private javax.swing.JPanel sidePanel;
    private javax.swing.JLabel signOut1;
    public javax.swing.JLabel statusDisplay;
    private javax.swing.JLabel statusLabel;
    public javax.swing.JLabel usernameDisplay;
    private javax.swing.JLabel usernameLabel;
    // End of variables declaration//GEN-END:variables
}
