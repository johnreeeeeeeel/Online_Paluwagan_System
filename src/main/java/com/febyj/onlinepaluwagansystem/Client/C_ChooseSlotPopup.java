package com.febyj.onlinepaluwagansystem.Client;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public final class C_ChooseSlotPopup extends JDialog {

    private C_BrowsePaluwagan parentFrame;
    private JComponent glassPane;
    private int pressedX, pressedY;

    public C_ChooseSlotPopup() {
        initComponents();
        populateSlotComboBox(new String[]{});
    }

    public C_ChooseSlotPopup(C_BrowsePaluwagan parentFrame, String[] allSlotsDisplay, int planId, int numberOfSlots) {
        super(parentFrame, true); 
        this.parentFrame = parentFrame;
        initComponents(); 
        populateSlotComboBox(allSlotsDisplay); 
        setSize(350, 200);
        setUndecorated(true);
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        // UPDATE TITLE
        titleLabel.setText("Choose Slot (Plan ID: " + planId + ")");

        // GLASSAPNE
        glassPane = new JComponent() {
            @Override
            protected void paintComponent(Graphics g) {
                g.setColor(new Color(0, 0, 0, 150));
                g.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        glassPane.setOpaque(false);
        parentFrame.setGlassPane(glassPane);
        parentFrame.getGlassPane().setVisible(true);
        parentFrame.setEnabled(false);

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

        joinBtn.addActionListener(e -> {
            String selectedSlotString = (String) slotComboBox.getSelectedItem();
            if (selectedSlotString != null && !selectedSlotString.contains("[Occupied]")) {
                try {
                    int chosenSlot = Integer.parseInt(selectedSlotString.split(" ")[0]); // Extract the number
                    parentFrame.joinPaluwagan(planId, chosenSlot);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Invalid slot selected.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } else if (selectedSlotString != null && selectedSlotString.contains("[Occupied]")) {
                String message =
                    """
                    <html>
                        <div style='font-family: "Segoe UI", sans-serif;'>
                            <h2 style='color: orange; margin-top: -50px;'>Occupied Slot</h2>
                            <p style='font-weight: normal;'>
                                This slot is already occupied. Please choose another slot.
                            </p>
                        </div>
                    </html>
                    """;

                JOptionPane.showMessageDialog(
                    this,
                    message,
                    "Occupied Slot",
                    JOptionPane.WARNING_MESSAGE
                );

            }
            dispose();
        });

        cancelBtn.addActionListener(e -> dispose());

        setLocationRelativeTo(parentFrame);
        setVisible(true);
    }

    private void populateSlotComboBox(String[] allSlotsDisplay) {
        slotLabel.setText("Choose an available slot:");
        DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();
        for (String slotDisplay : allSlotsDisplay) {
            model.addElement(slotDisplay);
        }
        slotComboBox.setModel(model);
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainPanel = new javax.swing.JPanel();
        slotLabel = new javax.swing.JLabel();
        slotComboBox = new javax.swing.JComboBox<>();
        cancelBtn = new javax.swing.JButton();
        joinBtn = new javax.swing.JButton();
        headerPanel = new javax.swing.JPanel();
        close1 = new javax.swing.JLabel();
        titleLabel = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(350, 200));
        setUndecorated(true);

        slotLabel.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        slotLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        slotLabel.setText("Select Slot");

        slotComboBox.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        slotComboBox.setMaximumRowCount(12);
        slotComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-Select Item-" }));
        slotComboBox.setBorder(null);
        slotComboBox.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        slotComboBox.setFocusable(false);

        cancelBtn.setBackground(new java.awt.Color(255, 102, 102));
        cancelBtn.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        cancelBtn.setText("Cancel");
        cancelBtn.setBorder(null);
        cancelBtn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        cancelBtn.setFocusable(false);
        cancelBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                cancelBtnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                cancelBtnMouseExited(evt);
            }
        });

        joinBtn.setBackground(new java.awt.Color(102, 102, 255));
        joinBtn.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        joinBtn.setText("Join");
        joinBtn.setBorder(null);
        joinBtn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        joinBtn.setFocusable(false);
        joinBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                joinBtnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                joinBtnMouseExited(evt);
            }
        });

        javax.swing.GroupLayout mainPanelLayout = new javax.swing.GroupLayout(mainPanel);
        mainPanel.setLayout(mainPanelLayout);
        mainPanelLayout.setHorizontalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(slotLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addGap(108, 108, 108)
                        .addComponent(slotComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addGap(75, 75, 75)
                .addComponent(cancelBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(48, 48, 48)
                .addComponent(joinBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(77, Short.MAX_VALUE))
        );
        mainPanelLayout.setVerticalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addComponent(slotLabel)
                .addGap(24, 24, 24)
                .addComponent(slotComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 34, Short.MAX_VALUE)
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cancelBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(joinBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(32, 32, 32))
        );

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

        titleLabel.setFont(new java.awt.Font("Segoe UI Historic", 0, 12)); // NOI18N
        titleLabel.setText("null");

        javax.swing.GroupLayout headerPanelLayout = new javax.swing.GroupLayout(headerPanel);
        headerPanel.setLayout(headerPanelLayout);
        headerPanelLayout.setHorizontalGroup(
            headerPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, headerPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(titleLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(close1, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        headerPanelLayout.setVerticalGroup(
            headerPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(headerPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(headerPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(titleLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 13, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(close1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(mainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(headerPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(headerPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(11, 11, 11)
                .addComponent(mainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void cancelBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_cancelBtnMouseEntered
        cancelBtn.setBackground(new Color(225, 72, 72));
    }//GEN-LAST:event_cancelBtnMouseEntered

    private void cancelBtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_cancelBtnMouseExited
        cancelBtn.setBackground(new Color(255,102,102));
    }//GEN-LAST:event_cancelBtnMouseExited

    private void joinBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_joinBtnMouseEntered
        joinBtn.setBackground(new Color(72, 72, 225));
    }//GEN-LAST:event_joinBtnMouseEntered

    private void joinBtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_joinBtnMouseExited
        joinBtn.setBackground(new Color(102,102,255));
    }//GEN-LAST:event_joinBtnMouseExited

    private void close1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_close1MouseClicked
        this.dispose();
    }//GEN-LAST:event_close1MouseClicked

    private void close1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_close1MouseEntered
        close1.setForeground(new Color(255,102,102));
    }//GEN-LAST:event_close1MouseEntered

    private void close1MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_close1MouseExited
        close1.setForeground(new Color(0,0,0));
    }//GEN-LAST:event_close1MouseExited

    private void headerPanelMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_headerPanelMousePressed
        pressedX = evt.getX();
        pressedY = evt.getY();
    }//GEN-LAST:event_headerPanelMousePressed

    private void headerPanelMouseDragged(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_headerPanelMouseDragged
        int x = evt.getXOnScreen() - pressedX;
        int y = evt.getYOnScreen() - pressedY;
        setLocation(x, y);
    }//GEN-LAST:event_headerPanelMouseDragged

    /**
     * @param args the command line arguments
     */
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
            java.util.logging.Logger.getLogger(C_ChooseSlotPopup.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(C_ChooseSlotPopup.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(C_ChooseSlotPopup.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(C_ChooseSlotPopup.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new C_ChooseSlotPopup().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton cancelBtn;
    private javax.swing.JLabel close1;
    private javax.swing.JPanel headerPanel;
    private javax.swing.JButton joinBtn;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JComboBox<String> slotComboBox;
    private javax.swing.JLabel slotLabel;
    private javax.swing.JLabel titleLabel;
    // End of variables declaration//GEN-END:variables
}
