package com.febyj.onlinepaluwagansystem.Client;

import com.febyj.onlinepaluwagansystem.Landing;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;

public final class C_Auth extends javax.swing.JFrame {
    
    private Connection connection; 
    private PreparedStatement prepStatement;

    public C_Auth() {
        initComponents();
        Connect();
        CustomizeFields();
     
        ImageIcon origLogo = new ImageIcon("C:\\Users\\febyj\\Documents\\NetBeansProjects\\OnlinePaluwaganSystem\\src\\imgs\\clientImg1.png");
        Image scaledLogo = origLogo.getImage().getScaledInstance(340, 420, Image.SCALE_SMOOTH);
        clientImgContainer.setIcon(new ImageIcon(scaledLogo));
        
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
   
    public void CustomizeFields(){
        usernameField.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10)); 
        passwordField.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10)); 
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainPanel = new javax.swing.JPanel();
        formPanel = new javax.swing.JPanel();
        usernameField = new javax.swing.JTextField();
        passwordLabel = new javax.swing.JLabel();
        passwordField = new javax.swing.JPasswordField();
        signinBtn = new javax.swing.JButton();
        showPassword = new javax.swing.JCheckBox();
        clientLostPass = new javax.swing.JLabel();
        usernameLabel = new javax.swing.JLabel();
        donthaveaccountLabel = new javax.swing.JLabel();
        signupLabel = new javax.swing.JLabel();
        warningLabel = new javax.swing.JLabel();
        clientSigninLabel = new javax.swing.JLabel();
        recoverPasswordLabel = new javax.swing.JLabel();
        clientImgContainer = new javax.swing.JLabel();
        back = new javax.swing.JLabel();
        minimize = new javax.swing.JLabel();
        close = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(800, 500));
        setUndecorated(true);
        setResizable(false);

        mainPanel.setBackground(new java.awt.Color(244, 244, 244));

        formPanel.setBackground(new java.awt.Color(255, 255, 255));
        formPanel.setMaximumSize(new java.awt.Dimension(340, 440));
        formPanel.setMinimumSize(new java.awt.Dimension(340, 440));
        formPanel.setPreferredSize(new java.awt.Dimension(340, 440));

        usernameField.setBackground(new java.awt.Color(244, 244, 244));
        usernameField.setBorder(null);

        passwordLabel.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        passwordLabel.setText("Password");

        passwordField.setBackground(new java.awt.Color(244, 244, 244));
        passwordField.setBorder(null);
        passwordField.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                passwordFieldKeyPressed(evt);
            }
        });

        signinBtn.setBackground(new java.awt.Color(118, 204, 118));
        signinBtn.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        signinBtn.setText("SIGN IN");
        signinBtn.setBorder(null);
        signinBtn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        signinBtn.setFocusPainted(false);
        signinBtn.setFocusable(false);
        signinBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                signinBtnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                signinBtnMouseExited(evt);
            }
        });
        signinBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                signinBtnActionPerformed(evt);
            }
        });

        showPassword.setBackground(new java.awt.Color(255, 255, 255));
        showPassword.setFont(new java.awt.Font("Segoe UI Semilight", 0, 12)); // NOI18N
        showPassword.setText("Show Password");
        showPassword.setBorder(null);
        showPassword.setFocusPainted(false);
        showPassword.setFocusable(false);
        showPassword.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                showPasswordActionPerformed(evt);
            }
        });

        clientLostPass.setBackground(new java.awt.Color(204, 204, 204));
        clientLostPass.setFont(new java.awt.Font("Segoe UI Semilight", 0, 12)); // NOI18N
        clientLostPass.setForeground(new java.awt.Color(0, 105, 217));
        clientLostPass.setText("Lost Password?");
        clientLostPass.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        clientLostPass.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                clientLostPassMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                clientLostPassMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                clientLostPassMouseExited(evt);
            }
        });

        usernameLabel.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        usernameLabel.setText("Username");

        donthaveaccountLabel.setBackground(new java.awt.Color(204, 204, 204));
        donthaveaccountLabel.setFont(new java.awt.Font("Segoe UI Semilight", 0, 12)); // NOI18N
        donthaveaccountLabel.setText("Don't have account?");
        donthaveaccountLabel.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        donthaveaccountLabel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                donthaveaccountLabelMouseClicked(evt);
            }
        });

        signupLabel.setBackground(new java.awt.Color(255, 255, 255));
        signupLabel.setFont(new java.awt.Font("Segoe UI Semilight", 0, 12)); // NOI18N
        signupLabel.setForeground(new java.awt.Color(0, 105, 217));
        signupLabel.setText("Signup here.");
        signupLabel.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        signupLabel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                signupLabelMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                signupLabelMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                signupLabelMouseExited(evt);
            }
        });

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

        clientSigninLabel.setFont(new java.awt.Font("Segoe UI Black", 1, 36)); // NOI18N
        clientSigninLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        clientSigninLabel.setText("CLIENT SIGN IN");

        recoverPasswordLabel.setBackground(new java.awt.Color(204, 204, 204));
        recoverPasswordLabel.setFont(new java.awt.Font("Segoe UI Semilight", 0, 11)); // NOI18N
        recoverPasswordLabel.setForeground(new java.awt.Color(0, 105, 217));
        recoverPasswordLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        recoverPasswordLabel.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        recoverPasswordLabel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                recoverPasswordLabelMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout formPanelLayout = new javax.swing.GroupLayout(formPanel);
        formPanel.setLayout(formPanelLayout);
        formPanelLayout.setHorizontalGroup(
            formPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(formPanelLayout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(formPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(formPanelLayout.createSequentialGroup()
                        .addComponent(showPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 71, Short.MAX_VALUE)
                        .addComponent(clientLostPass))
                    .addComponent(signinBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(usernameLabel)
                    .addComponent(passwordLabel)
                    .addComponent(passwordField)
                    .addGroup(formPanelLayout.createSequentialGroup()
                        .addGap(47, 47, 47)
                        .addComponent(donthaveaccountLabel)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(signupLabel))
                    .addComponent(warningLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(usernameField)
                    .addComponent(recoverPasswordLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(formPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(clientSigninLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 328, Short.MAX_VALUE)
                .addContainerGap())
        );
        formPanelLayout.setVerticalGroup(
            formPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, formPanelLayout.createSequentialGroup()
                .addContainerGap(69, Short.MAX_VALUE)
                .addComponent(clientSigninLabel)
                .addGap(18, 18, 18)
                .addComponent(usernameLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(usernameField, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(passwordLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(passwordField, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(formPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(showPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(clientLostPass, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(signinBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(warningLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(formPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(signupLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(donthaveaccountLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(recoverPasswordLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(21, 21, 21))
        );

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

        javax.swing.GroupLayout mainPanelLayout = new javax.swing.GroupLayout(mainPanel);
        mainPanel.setLayout(mainPanelLayout);
        mainPanelLayout.setHorizontalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addGap(49, 49, 49)
                .addComponent(formPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 72, Short.MAX_VALUE)
                .addComponent(clientImgContainer, javax.swing.GroupLayout.PREFERRED_SIZE, 366, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(73, 73, 73))
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(back, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(minimize, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(close, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        mainPanelLayout.setVerticalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, mainPanelLayout.createSequentialGroup()
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(minimize, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addComponent(close, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(back, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addGap(51, 51, 51)
                        .addComponent(clientImgContainer, javax.swing.GroupLayout.PREFERRED_SIZE, 420, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(80, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, mainPanelLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(formPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(72, 72, 72))))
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

        setSize(new java.awt.Dimension(900, 600));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void donthaveaccountLabelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_donthaveaccountLabelMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_donthaveaccountLabelMouseClicked

    private void signupLabelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_signupLabelMouseClicked
        this.dispose();
        new C_Signup().setVisible(true);
    }//GEN-LAST:event_signupLabelMouseClicked

    private void signinBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_signinBtnActionPerformed
        String username = usernameField.getText();
        String password = String.valueOf(passwordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            warningLabel.setText("Please fill in all fields.");
            return;
        }

        try {
            prepStatement = connection.prepareStatement("SELECT * FROM clients WHERE username = ? AND password = ? AND status = ?");
            prepStatement.setString(1, username);
            prepStatement.setString(2, password);
            prepStatement.setString(3, "approved");

            ResultSet rs = prepStatement.executeQuery();

            if (rs.next()) {
                int clientId = rs.getInt("id"); 

                new C_Home(clientId).setVisible(true); 
                dispose(); 

            } else {
                warningLabel.setText("Invalid credentials or not approved yet. Try again!");
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage());
        }
    }//GEN-LAST:event_signinBtnActionPerformed

    private void showPasswordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_showPasswordActionPerformed
        if (showPassword.isSelected()) {
            passwordField.setEchoChar((char) 0); 
        } else {
            passwordField.setEchoChar('•'); 
        }
    }//GEN-LAST:event_showPasswordActionPerformed

    private void warningLabelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_warningLabelMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_warningLabelMouseClicked

    private void passwordFieldKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_passwordFieldKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
        signinBtn.doClick();
        }
    }//GEN-LAST:event_passwordFieldKeyPressed

    private void backMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_backMouseClicked
        new Landing().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_backMouseClicked

    private void minimizeMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_minimizeMouseClicked
        this.setState(JFrame.ICONIFIED);
    }//GEN-LAST:event_minimizeMouseClicked

    private void closeMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_closeMouseClicked
        System.exit(0);
    }//GEN-LAST:event_closeMouseClicked

    private void signinBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_signinBtnMouseEntered
        signinBtn.setBackground(new Color(88, 174, 88));
    }//GEN-LAST:event_signinBtnMouseEntered

    private void signinBtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_signinBtnMouseExited
        signinBtn.setBackground(new Color(118,204,118));
    }//GEN-LAST:event_signinBtnMouseExited

    private void signupLabelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_signupLabelMouseEntered
        signupLabel.setBackground(new Color(0,105,217));
        signupLabel.setText("<html><u>Signup here</u></html>");
    }//GEN-LAST:event_signupLabelMouseEntered

    private void signupLabelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_signupLabelMouseExited
        signupLabel.setBackground(new Color(0, 85, 175));
        signupLabel.setText("Signup here");
    }//GEN-LAST:event_signupLabelMouseExited

    private void clientLostPassMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_clientLostPassMouseExited
        clientLostPass.setBackground(new Color(0, 85, 175));
        clientLostPass.setText("Lost Password?");
    }//GEN-LAST:event_clientLostPassMouseExited

    private void clientLostPassMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_clientLostPassMouseEntered
        clientLostPass.setBackground(new Color(0,105,217));
        clientLostPass.setText("<html><u>Lost Password?</u></html>");
    }//GEN-LAST:event_clientLostPassMouseEntered

    private void clientLostPassMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_clientLostPassMouseClicked
        recoverPasswordLabel.setText("Contact pondoone_admin@gmail.com to recover password.");
    }//GEN-LAST:event_clientLostPassMouseClicked

    private void recoverPasswordLabelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_recoverPasswordLabelMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_recoverPasswordLabelMouseClicked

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
                new C_Auth().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel back;
    private javax.swing.JLabel clientImgContainer;
    private javax.swing.JLabel clientLostPass;
    private javax.swing.JLabel clientSigninLabel;
    private javax.swing.JLabel close;
    private javax.swing.JLabel donthaveaccountLabel;
    private javax.swing.JPanel formPanel;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JLabel minimize;
    private javax.swing.JPasswordField passwordField;
    private javax.swing.JLabel passwordLabel;
    private javax.swing.JLabel recoverPasswordLabel;
    private javax.swing.JCheckBox showPassword;
    private javax.swing.JButton signinBtn;
    private javax.swing.JLabel signupLabel;
    private javax.swing.JTextField usernameField;
    private javax.swing.JLabel usernameLabel;
    private javax.swing.JLabel warningLabel;
    // End of variables declaration//GEN-END:variables
}
