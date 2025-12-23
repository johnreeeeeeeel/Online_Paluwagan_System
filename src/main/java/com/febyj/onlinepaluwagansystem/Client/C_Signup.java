package com.febyj.onlinepaluwagansystem.Client;

import java.awt.Color;
import java.awt.Image;
import java.sql.*;
import java.util.Enumeration;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.*;
import javax.swing.border.Border;

public class C_Signup extends javax.swing.JFrame {

    public C_Signup() {
        initComponents();
        Connect();
        CustomizeFields();
        
        ImageIcon origLogo = new ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\clientImg.png");
        Image scaledLogo = origLogo.getImage().getScaledInstance(340, 420, Image.SCALE_SMOOTH);
        clientImgContainer.setIcon(new ImageIcon(scaledLogo));
        
    }
    
    Connection connection;
    PreparedStatement prepStatement;
    ResultSet result;
    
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
        Border padding = BorderFactory.createEmptyBorder(5, 10, 5, 10);
        component.setBorder(padding);
        component.setOpaque(true);
    }
    
    public void CustomizeFields(){
        customizeComponent(lastnameField);
        customizeComponent(firstnameField);
        customizeComponent(middlenameField);
        customizeComponent(pnumField);
        customizeComponent(gcashnumField);
        customizeComponent(emailaddField);
        customizeComponent(barangayField);
        customizeComponent(usernameField);
        customizeComponent(passwordField); 
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        sexGroup = new javax.swing.ButtonGroup();
        mainPanel = new javax.swing.JPanel();
        signinScroll = new javax.swing.JScrollPane();
        signinForm = new javax.swing.JPanel();
        clientSignupLabel = new javax.swing.JLabel();
        lastnameLabel = new javax.swing.JLabel();
        firstnameLabel = new javax.swing.JLabel();
        middlenameLabel = new javax.swing.JLabel();
        sexLabel = new javax.swing.JLabel();
        male = new javax.swing.JRadioButton();
        male1 = new javax.swing.JRadioButton();
        male2 = new javax.swing.JRadioButton();
        birthdateLabel = new javax.swing.JLabel();
        birthDateField = new com.toedter.calendar.JDateChooser();
        usernameLabel3 = new javax.swing.JLabel();
        pnumLabel = new javax.swing.JLabel();
        countryLabel = new javax.swing.JLabel();
        regionLabel = new javax.swing.JLabel();
        regionField = new javax.swing.JComboBox<>();
        provinceField = new javax.swing.JComboBox<>();
        cityField = new javax.swing.JComboBox<>();
        provinceLabel1 = new javax.swing.JLabel();
        cityLabel = new javax.swing.JLabel();
        barangayLabel = new javax.swing.JLabel();
        usernameLabel1 = new javax.swing.JLabel();
        passwordLabel = new javax.swing.JLabel();
        signupBtn = new javax.swing.JButton();
        signinLabel = new javax.swing.JLabel();
        alreadyhaveaccountLabel = new javax.swing.JLabel();
        pnumLabel1 = new javax.swing.JLabel();
        countryField = new javax.swing.JComboBox<>();
        lastnameField = new javax.swing.JTextField();
        middlenameField = new javax.swing.JTextField();
        firstnameField = new javax.swing.JTextField();
        pnumField = new javax.swing.JTextField();
        gcashnumField = new javax.swing.JTextField();
        emailaddField = new javax.swing.JTextField();
        barangayField = new javax.swing.JTextField();
        usernameField = new javax.swing.JTextField();
        passwordField = new javax.swing.JTextField();
        warningLabel = new javax.swing.JLabel();
        close = new javax.swing.JLabel();
        minimize = new javax.swing.JLabel();
        back = new javax.swing.JLabel();
        clientImgContainer = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(850, 550));
        setUndecorated(true);
        setResizable(false);

        mainPanel.setBackground(new java.awt.Color(244, 244, 244));
        mainPanel.setPreferredSize(new java.awt.Dimension(850, 500));

        signinScroll.setBackground(new java.awt.Color(255, 255, 255));
        signinScroll.setBorder(null);
        signinScroll.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        signinScroll.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);
        signinScroll.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        signinScroll.setMaximumSize(new java.awt.Dimension(340, 440));
        signinScroll.setMinimumSize(new java.awt.Dimension(340, 440));
        signinScroll.setPreferredSize(new java.awt.Dimension(340, 440));

        signinForm.setBackground(new java.awt.Color(255, 255, 255));

        clientSignupLabel.setFont(new java.awt.Font("Segoe UI Black", 1, 36)); // NOI18N
        clientSignupLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        clientSignupLabel.setText("CLIENT SIGN UP");

        lastnameLabel.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        lastnameLabel.setText("Last Name");

        firstnameLabel.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        firstnameLabel.setText("First Name");

        middlenameLabel.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        middlenameLabel.setText("Middle Name (N/A if not applicable)");

        sexLabel.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        sexLabel.setText("Sex");

        male.setBackground(new java.awt.Color(255, 255, 255));
        sexGroup.add(male);
        male.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        male.setText("Male");
        male.setFocusPainted(false);
        male.setFocusable(false);

        male1.setBackground(new java.awt.Color(255, 255, 255));
        sexGroup.add(male1);
        male1.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        male1.setText("Female");
        male1.setFocusPainted(false);
        male1.setFocusable(false);

        male2.setBackground(new java.awt.Color(255, 255, 255));
        sexGroup.add(male2);
        male2.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        male2.setText("Prefer not to say");
        male2.setFocusPainted(false);
        male2.setFocusable(false);

        birthdateLabel.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        birthdateLabel.setText("Birthdate");

        usernameLabel3.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        usernameLabel3.setText("Email Address");

        pnumLabel.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        pnumLabel.setText("Phone Number");

        countryLabel.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        countryLabel.setText("Country");

        regionLabel.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        regionLabel.setText("Region");

        regionField.setBackground(new java.awt.Color(244, 244, 244));
        regionField.setFont(new java.awt.Font("Sans Serif Collection", 0, 12)); // NOI18N
        regionField.setMaximumRowCount(8);
        regionField.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-Select Item-", "Davao Region" }));
        regionField.setBorder(null);
        regionField.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        regionField.setFocusable(false);

        provinceField.setBackground(new java.awt.Color(244, 244, 244));
        provinceField.setFont(new java.awt.Font("Sans Serif Collection", 0, 12)); // NOI18N
        provinceField.setMaximumRowCount(8);
        provinceField.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-Select Item-", "Davao del Norte", "Davao del Sur", "Davao Oriental", "Davao de Oro", "Davao Occidental" }));
        provinceField.setBorder(null);
        provinceField.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        provinceField.setFocusable(false);

        cityField.setBackground(new java.awt.Color(244, 244, 244));
        cityField.setFont(new java.awt.Font("Sans Serif Collection", 0, 12)); // NOI18N
        cityField.setMaximumRowCount(8);
        cityField.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-Select Item-", "[Davao del Norte]", "Asuncion", "Braulio E. Dujali", "Carmen", "Kapalong", "New Corella", "Panabo", "Samal", "San Isidro", "Santo Tomas", "Tagum", "Talaingod", "[Davao del Sur]", "Bansalan", "Digos", "Hagonoy", "Kiblawan", "Magsaysay", "Malalag", "Matanao", "Padada", "Santa Cruz", "Sulop", "[Davao de Oro]", "Compostela", "Laak", "Mabini", "Maco", "Maragusan", "Mawab", "Monkayo", "Montevista", "Nabunturan", "New Bataan", "Pantukan", "[Davao Oriental]", "Baganga", "Banaybanay", "Boston", "Caraga", "Cateel", "Governor Generoso", "Lupon", "Manay", "Mati", "San Isidro", "Tarragona", "[Davao Occidental]", "Don Marcelino", "Jose Abad Santos", "Malita", "Santa Maria", "Sarangani" }));
        cityField.setBorder(null);
        cityField.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        cityField.setFocusable(false);

        provinceLabel1.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        provinceLabel1.setText("Province");

        cityLabel.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        cityLabel.setText("City/Municipality");

        barangayLabel.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        barangayLabel.setText("Barangay");

        usernameLabel1.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        usernameLabel1.setText("Username");

        passwordLabel.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        passwordLabel.setText("Password");

        signupBtn.setBackground(new java.awt.Color(118, 204, 118));
        signupBtn.setFont(new java.awt.Font("Sans Serif Collection", 0, 14)); // NOI18N
        signupBtn.setText("SIGN UP");
        signupBtn.setBorder(null);
        signupBtn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        signupBtn.setFocusPainted(false);
        signupBtn.setFocusable(false);
        signupBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                signupBtnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                signupBtnMouseExited(evt);
            }
        });
        signupBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                signupBtnActionPerformed(evt);
            }
        });

        signinLabel.setBackground(new java.awt.Color(255, 255, 255));
        signinLabel.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        signinLabel.setForeground(new java.awt.Color(0, 105, 217));
        signinLabel.setText("Signin here.");
        signinLabel.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        signinLabel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                signinLabelMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                signinLabelMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                signinLabelMouseExited(evt);
            }
        });

        alreadyhaveaccountLabel.setBackground(new java.awt.Color(204, 204, 204));
        alreadyhaveaccountLabel.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        alreadyhaveaccountLabel.setText("Already have account?");
        alreadyhaveaccountLabel.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        alreadyhaveaccountLabel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                alreadyhaveaccountLabelMouseClicked(evt);
            }
        });

        pnumLabel1.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        pnumLabel1.setText("GCash Number");

        countryField.setBackground(new java.awt.Color(244, 244, 244));
        countryField.setFont(new java.awt.Font("Sans Serif Collection", 0, 12)); // NOI18N
        countryField.setMaximumRowCount(8);
        countryField.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-Select Item-", "Philippines" }));
        countryField.setBorder(null);
        countryField.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        countryField.setFocusable(false);

        lastnameField.setBackground(new java.awt.Color(244, 244, 244));
        lastnameField.setFont(new java.awt.Font("Sans Serif Collection", 0, 12)); // NOI18N
        lastnameField.setBorder(null);
        lastnameField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                lastnameFieldActionPerformed(evt);
            }
        });

        middlenameField.setBackground(new java.awt.Color(244, 244, 244));
        middlenameField.setFont(new java.awt.Font("Sans Serif Collection", 0, 12)); // NOI18N
        middlenameField.setBorder(null);
        middlenameField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                middlenameFieldActionPerformed(evt);
            }
        });

        firstnameField.setBackground(new java.awt.Color(244, 244, 244));
        firstnameField.setFont(new java.awt.Font("Sans Serif Collection", 0, 12)); // NOI18N
        firstnameField.setBorder(null);
        firstnameField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                firstnameFieldActionPerformed(evt);
            }
        });

        pnumField.setBackground(new java.awt.Color(244, 244, 244));
        pnumField.setFont(new java.awt.Font("Sans Serif Collection", 0, 12)); // NOI18N
        pnumField.setBorder(null);
        pnumField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pnumFieldActionPerformed(evt);
            }
        });
        pnumField.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                pnumFieldKeyTyped(evt);
            }
        });

        gcashnumField.setBackground(new java.awt.Color(244, 244, 244));
        gcashnumField.setFont(new java.awt.Font("Sans Serif Collection", 0, 12)); // NOI18N
        gcashnumField.setBorder(null);
        gcashnumField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                gcashnumFieldActionPerformed(evt);
            }
        });
        gcashnumField.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                gcashnumFieldKeyTyped(evt);
            }
        });

        emailaddField.setBackground(new java.awt.Color(244, 244, 244));
        emailaddField.setFont(new java.awt.Font("Sans Serif Collection", 0, 12)); // NOI18N
        emailaddField.setBorder(null);
        emailaddField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                emailaddFieldActionPerformed(evt);
            }
        });
        emailaddField.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                emailaddFieldKeyTyped(evt);
            }
        });

        barangayField.setBackground(new java.awt.Color(244, 244, 244));
        barangayField.setFont(new java.awt.Font("Sans Serif Collection", 0, 12)); // NOI18N
        barangayField.setBorder(null);

        usernameField.setBackground(new java.awt.Color(244, 244, 244));
        usernameField.setFont(new java.awt.Font("Sans Serif Collection", 0, 12)); // NOI18N
        usernameField.setBorder(null);

        passwordField.setBackground(new java.awt.Color(244, 244, 244));
        passwordField.setFont(new java.awt.Font("Sans Serif Collection", 0, 12)); // NOI18N
        passwordField.setBorder(null);

        warningLabel.setBackground(new java.awt.Color(204, 204, 204));
        warningLabel.setFont(new java.awt.Font("Segoe UI Semilight", 0, 12)); // NOI18N
        warningLabel.setForeground(new java.awt.Color(255, 0, 0));
        warningLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        warningLabel.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        warningLabel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                warningLabelMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout signinFormLayout = new javax.swing.GroupLayout(signinForm);
        signinForm.setLayout(signinFormLayout);
        signinFormLayout.setHorizontalGroup(
            signinFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(signinFormLayout.createSequentialGroup()
                .addGroup(signinFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(signinFormLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(clientSignupLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 329, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(signinFormLayout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(signinFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(usernameLabel1)
                            .addComponent(cityField, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(provinceField, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(regionField, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(countryField, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(birthDateField, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(countryLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(usernameLabel3)
                            .addComponent(pnumLabel1)
                            .addComponent(pnumLabel)
                            .addComponent(birthdateLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(firstnameLabel)
                            .addComponent(regionLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(provinceLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(barangayLabel)
                            .addComponent(cityLabel)
                            .addComponent(signupBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(middlenameLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
                            .addComponent(passwordLabel)
                            .addComponent(lastnameLabel)
                            .addComponent(lastnameField)
                            .addComponent(middlenameField)
                            .addComponent(firstnameField)
                            .addGroup(signinFormLayout.createSequentialGroup()
                                .addComponent(sexLabel)
                                .addGap(18, 18, 18)
                                .addComponent(male)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(male1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(male2))
                            .addComponent(pnumField)
                            .addComponent(gcashnumField)
                            .addComponent(emailaddField)
                            .addComponent(barangayField)
                            .addComponent(usernameField)
                            .addComponent(passwordField)
                            .addComponent(warningLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(signinFormLayout.createSequentialGroup()
                        .addGap(75, 75, 75)
                        .addComponent(alreadyhaveaccountLabel)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(signinLabel)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        signinFormLayout.setVerticalGroup(
            signinFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(signinFormLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(clientSignupLabel)
                .addGap(18, 18, 18)
                .addComponent(lastnameLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lastnameField, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(firstnameLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(firstnameField, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(middlenameLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(middlenameField, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(signinFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(sexLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(male, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(male1, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(male2, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(birthdateLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(birthDateField, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(pnumLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnumField, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(pnumLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(gcashnumField, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(usernameLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(emailaddField, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(countryLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(countryField, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(regionLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(regionField, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(provinceLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(provinceField, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(cityLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cityField, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(barangayLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(barangayField, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(usernameLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(usernameField, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(passwordLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(passwordField, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(signupBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(warningLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(signinFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(alreadyhaveaccountLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(signinLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        signinScroll.setViewportView(signinForm);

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
        back.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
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
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(back, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(minimize, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(close, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addGap(51, 51, 51)
                .addComponent(signinScroll, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 72, Short.MAX_VALUE)
                .addComponent(clientImgContainer, javax.swing.GroupLayout.PREFERRED_SIZE, 366, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(71, 71, 71))
        );
        mainPanelLayout.setVerticalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, mainPanelLayout.createSequentialGroup()
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(minimize, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addComponent(close, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(back, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 32, Short.MAX_VALUE)
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(signinScroll, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(clientImgContainer, javax.swing.GroupLayout.PREFERRED_SIZE, 420, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(79, 79, 79))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(mainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 900, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(mainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 600, Short.MAX_VALUE)
        );

        setSize(new java.awt.Dimension(900, 600));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void signinLabelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_signinLabelMouseClicked
        new C_Auth().setVisible(true);

        this.dispose();
    }//GEN-LAST:event_signinLabelMouseClicked

    private void alreadyhaveaccountLabelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_alreadyhaveaccountLabelMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_alreadyhaveaccountLabelMouseClicked

    private void signupBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_signupBtnActionPerformed
        int randomNumber = (int) (Math.random() * 9000) + 1000;
        String id = String.valueOf(randomNumber);

        // GET INPUTS
        String lastName = lastnameField.getText().trim();
        String firstName = firstnameField.getText().trim();
        String middleName = middlenameField.getText().trim();

        // VALIDATE NAMES
        String namePattern = "^[A-Z][a-zA-Z]*(?:[\\- ][A-Z][a-zA-Z]*)*$";
        String middleNamePattern = "^[A-Z][a-zA-Z]*(?:[\\-/ ][A-Z][a-zA-Z]*)*$";

        if (lastName.isEmpty()) {
            warningLabel.setText("Last name cannot be empty.");
            return;
        }
        if (!lastName.matches(namePattern)) {
            warningLabel.setText("Last name must start with a capital case.");
            return;
        }

        if (firstName.isEmpty()) {
            warningLabel.setText("First name cannot be empty.");
            return;
        }
        if (!firstName.matches(namePattern)) {
            warningLabel.setText("First name must start with a capital case.");
            return;
        }

        if (middleName.isEmpty()) {
            warningLabel.setText("Middle name cannot be empty.");
            return;
        }
        if (!middleName.matches(middleNamePattern)) {
            warningLabel.setText("Middle name must start with a capital case.");
            return;
        }

        // VALIDATE SEX
        ButtonModel selectedSexModel = sexGroup.getSelection();
        if (selectedSexModel == null) {
            warningLabel.setText("Please select sex.");
            return;
        }
        String sex = null;
        for (Enumeration<AbstractButton> buttons = sexGroup.getElements(); buttons.hasMoreElements();) {
            AbstractButton button = buttons.nextElement();
            if (button.getModel() == selectedSexModel) {
                sex = button.getText();
                break;
            }
        }

        // VALIDATE BIRTH DATE
        java.util.Date birthDate = birthDateField.getDate();
        if (birthDate == null) {
            warningLabel.setText("Please enter birth date.");
            return;
        }
        java.sql.Date sqlBirthDate = new java.sql.Date(birthDate.getTime());

        // VALIDATE PHONE NUMBER 
        String phoneNumber = pnumField.getText().trim();
        if (phoneNumber.isEmpty()) {
            warningLabel.setText("Phone number cannot be empty.");
            return;
        }
        if (!phoneNumber.matches("^09\\d{9}$")) {
            warningLabel.setText("Enter a valid 11-digit phone number.");
            return;
        }

        // VALIDATE GCASH NUMBER
        String gcashNumber = gcashnumField.getText().trim();
        if (gcashNumber.isEmpty()) {
            warningLabel.setText("GCash number cannot be empty.");
            return;
        }
        if (!gcashNumber.matches("^09\\d{9}$")) {
            warningLabel.setText("Enter a valid 11-digit GCash number.");
            return;
        }

        // VALIDATE EMAIL
        String emailAddress = emailaddField.getText().trim();
        if (emailAddress.isEmpty()) {
            warningLabel.setText("Email cannot be empty.");
            return;
        }
        if (!emailAddress.contains("@") || !emailAddress.contains(".")) {
            warningLabel.setText("Enter a valid email address.");
            return;
        }

        // VALIDATE COUNTRY
        String country = (String) countryField.getSelectedItem();
        if (country == null || country.trim().isEmpty() || country.equals("-Select Item-")) {
            warningLabel.setText("Please select a country.");
            return;
        }

        // VALIDATE REGION
        String region = (String) regionField.getSelectedItem();
        if (region == null || region.trim().isEmpty() || region.equals("-Select Item-")) {
            warningLabel.setText("Please select a region.");
            return;
        }

        // VALIDATE PROVINCE 
        String province = (String) provinceField.getSelectedItem();
        if (province == null || province.trim().isEmpty() || province.equals("-Select Item-")) {
            warningLabel.setText("Please select a province.");
            return;
        }

        // VALIDATE CITY
        String city = (String) cityField.getSelectedItem();
        if (city == null || city.trim().isEmpty() || city.equals("-Select Item-")) {
            warningLabel.setText("Please select a city.");
            return;
        }

        // VALIDATE BARANGAY
        String barangay = barangayField.getText().trim();
        if (barangay.isEmpty()) {
            warningLabel.setText("Barangay cannot be empty.");
            return;
        }

        // VALIDATE USERNAME
        String username = usernameField.getText().trim();
        if (username.isEmpty()) {
            warningLabel.setText("Username cannot be empty.");
            return;
        }
        // CHECK IF USERNAME EXIST
        String checkQuery = "SELECT COUNT(*) FROM clients WHERE username = ?";
        try (PreparedStatement checkStmt = connection.prepareStatement(checkQuery)) {
            checkStmt.setString(1, username);
            ResultSet rs = checkStmt.executeQuery();
            if (rs.next() && rs.getInt(1) > 0) {
                warningLabel.setText("Username is already taken.");
                return;
            }
        } catch (SQLException ex) {
            warningLabel.setText("Error checking username availability.");
            return;
        }

        // VALIDATE PASSWORD
        String password = passwordField.getText().trim();
        if (password.isEmpty()) {
            warningLabel.setText("Password cannot be empty.");
            return;
        }
        String passwordPattern = "^(?=.*\\d)(?=.*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>\\/?]).+$";
        if (!password.matches(passwordPattern)) {
            warningLabel.setText("Password requires a number and a symbol.");
            return;
        }

        // INSERT TO DATABASE
        try {
            prepStatement = connection.prepareStatement(
                "INSERT INTO clients (id, last_name, first_name, middle_name, sex, birth_date, phone_number, gcash_number, email_address, country, region, province, city, barangay, username, password, status) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)"
            );

            prepStatement.setString(1, id);
            prepStatement.setString(2, lastName);
            prepStatement.setString(3, firstName);
            prepStatement.setString(4, middleName);
            prepStatement.setString(5, sex);
            prepStatement.setDate(6, sqlBirthDate);
            prepStatement.setString(7, phoneNumber);
            prepStatement.setString(8, gcashNumber);
            prepStatement.setString(9, emailAddress);
            prepStatement.setString(10, country);
            prepStatement.setString(11, region);
            prepStatement.setString(12, province);
            prepStatement.setString(13, city);
            prepStatement.setString(14, barangay);
            prepStatement.setString(15, username);
            prepStatement.setString(16, password);
            prepStatement.setString(17, "pending");

            int k = prepStatement.executeUpdate();

            if (k == 1) {
                String message = """
                    <html>
                        <div style='font-family: "Segoe UI", sans-serif;'>
                            <h2 style='color: green; margin-top: -50px;'>Registration Successful!</h2>
                            <p style="font-weight: normal;">Your account is pending approval.</p>
                        </div>
                    </html>
                """;

                JOptionPane.showMessageDialog(this, message, "Info", JOptionPane.INFORMATION_MESSAGE);

                // RESET FIELDS
                lastnameField.setText("");
                firstnameField.setText("");
                middlenameField.setText("");
                sexGroup.clearSelection();
                birthDateField.setDate(null);
                pnumField.setText("");
                gcashnumField.setText("");
                emailaddField.setText("");
                countryField.setSelectedIndex(0);
                regionField.setSelectedIndex(0);
                provinceField.setSelectedIndex(0);
                cityField.setSelectedIndex(0);
                barangayField.setText("");
                usernameField.setText("");
                passwordField.setText("");
                warningLabel.setText("");
            } else {
                String message = """
                    <html>
                        <div style='font-family: "Segoe UI", sans-serif;'>
                            <h2 style='color: red; margin-top: -50px;'>Registration Failed!</h2>
                            <p style="font-weight: normal;">Please try again later.</p>
                        </div>
                    </html>
                """;
                JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (SQLException ex) {
            Logger.getLogger(C_Signup.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_signupBtnActionPerformed

    private void closeMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_closeMouseClicked
        System.exit(0);
    }//GEN-LAST:event_closeMouseClicked

    private void minimizeMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_minimizeMouseClicked
        this.setState(JFrame.ICONIFIED);
    }//GEN-LAST:event_minimizeMouseClicked

    private void backMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_backMouseClicked
        new C_Auth().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_backMouseClicked

    private void lastnameFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_lastnameFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_lastnameFieldActionPerformed

    private void firstnameFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_firstnameFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_firstnameFieldActionPerformed

    private void middlenameFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_middlenameFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_middlenameFieldActionPerformed

    private void pnumFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pnumFieldActionPerformed
        
    }//GEN-LAST:event_pnumFieldActionPerformed

    private void gcashnumFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_gcashnumFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_gcashnumFieldActionPerformed

    private void emailaddFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_emailaddFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_emailaddFieldActionPerformed

    private void signinLabelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_signinLabelMouseEntered
        signinLabel.setBackground(new Color(0,105,217));
        signinLabel.setText("<html><u>Signin here</u></html>");
    }//GEN-LAST:event_signinLabelMouseEntered

    private void signinLabelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_signinLabelMouseExited
        signinLabel.setBackground(new Color(0, 85, 175));
        signinLabel.setText("Signin here");
    }//GEN-LAST:event_signinLabelMouseExited

    private void signupBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_signupBtnMouseEntered
        signupBtn.setBackground(new Color(88, 174, 88));
    }//GEN-LAST:event_signupBtnMouseEntered

    private void signupBtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_signupBtnMouseExited
        signupBtn.setBackground(new Color(118,204,118));
    }//GEN-LAST:event_signupBtnMouseExited

    private void warningLabelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_warningLabelMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_warningLabelMouseClicked

    private void pnumFieldKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_pnumFieldKeyTyped
        char c = evt.getKeyChar();

        if (!Character.isDigit(c)) {
            evt.consume();
        }
    }//GEN-LAST:event_pnumFieldKeyTyped

    private void gcashnumFieldKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_gcashnumFieldKeyTyped
        char c = evt.getKeyChar();

        if (!Character.isDigit(c)) {
            evt.consume();
        }
    }//GEN-LAST:event_gcashnumFieldKeyTyped

    private void emailaddFieldKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_emailaddFieldKeyTyped
        char c = evt.getKeyChar();

        if (Character.isWhitespace(c)) {
            evt.consume();
        }
    }//GEN-LAST:event_emailaddFieldKeyTyped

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
                new C_Signup().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel alreadyhaveaccountLabel;
    private javax.swing.JLabel back;
    private javax.swing.JTextField barangayField;
    private javax.swing.JLabel barangayLabel;
    private com.toedter.calendar.JDateChooser birthDateField;
    private javax.swing.JLabel birthdateLabel;
    private javax.swing.JComboBox<String> cityField;
    private javax.swing.JLabel cityLabel;
    private javax.swing.JLabel clientImgContainer;
    private javax.swing.JLabel clientSignupLabel;
    private javax.swing.JLabel close;
    private javax.swing.JComboBox<String> countryField;
    private javax.swing.JLabel countryLabel;
    private javax.swing.JTextField emailaddField;
    private javax.swing.JTextField firstnameField;
    private javax.swing.JLabel firstnameLabel;
    private javax.swing.JTextField gcashnumField;
    private javax.swing.JTextField lastnameField;
    private javax.swing.JLabel lastnameLabel;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JRadioButton male;
    private javax.swing.JRadioButton male1;
    private javax.swing.JRadioButton male2;
    private javax.swing.JTextField middlenameField;
    private javax.swing.JLabel middlenameLabel;
    private javax.swing.JLabel minimize;
    private javax.swing.JTextField passwordField;
    private javax.swing.JLabel passwordLabel;
    private javax.swing.JTextField pnumField;
    private javax.swing.JLabel pnumLabel;
    private javax.swing.JLabel pnumLabel1;
    private javax.swing.JComboBox<String> provinceField;
    private javax.swing.JLabel provinceLabel1;
    private javax.swing.JComboBox<String> regionField;
    private javax.swing.JLabel regionLabel;
    private javax.swing.ButtonGroup sexGroup;
    private javax.swing.JLabel sexLabel;
    private javax.swing.JPanel signinForm;
    private javax.swing.JLabel signinLabel;
    private javax.swing.JScrollPane signinScroll;
    private javax.swing.JButton signupBtn;
    private javax.swing.JTextField usernameField;
    private javax.swing.JLabel usernameLabel1;
    private javax.swing.JLabel usernameLabel3;
    private javax.swing.JLabel warningLabel;
    // End of variables declaration//GEN-END:variables
}
