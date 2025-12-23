package com.febyj.onlinepaluwagansystem.ActionButton;

import com.febyj.onlinepaluwagansystem.Admin.A_ClientsDetails;
import com.febyj.onlinepaluwagansystem.Admin.A_ClientLists;
import java.awt.*;
import java.sql.*;
import java.util.logging.*;
import javax.swing.*;
import javax.swing.table.*;
import javax.swing.plaf.*;


public final class ClientDetailsActionButtonEditor extends DefaultCellEditor {
    private final JPanel panel;
    private final JButton viewBtn;
    private final JButton approveBtn;
    private final JButton disapproveBtn;
    private final JButton removeBtn;
    private JTable table;
    private Connection connection;
    private final Font buttonFont = new Font("Segoe UI", Font.PLAIN, 12);
    private final Font dataFont = new Font("Arial", Font.BOLD, 12); 
    private final Font headerFont = new Font("Arial", Font.BOLD, 14);

    public ClientDetailsActionButtonEditor(JCheckBox checkBox) {
        super(checkBox);
        panel = new JPanel(new GridBagLayout());
        panel.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        gbc.insets.right = 5;

        viewBtn = createButton("View", new Color(0, 100, 255));
        panel.add(viewBtn, gbc);

        gbc.gridx++;
        approveBtn = createButton("Approve", new Color(0, 153, 0));
        panel.add(approveBtn, gbc);

        gbc.gridx++;
        disapproveBtn = createButton("Disapprove", new Color(255, 102, 102));
        panel.add(disapproveBtn, gbc);

        gbc.gridx++;
        gbc.insets.right = 0;
        removeBtn = createButton("Remove", Color.RED);
        panel.add(removeBtn, gbc);

        Connect();

        viewBtn.addActionListener(e -> handleAction("View"));
        approveBtn.addActionListener(e -> handleAction("Approve"));
        disapproveBtn.addActionListener(e -> handleAction("Disapprove"));
        removeBtn.addActionListener(e -> handleAction("Remove"));
    }

    public void Connect() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/e-paluwagan_database", "root", "");
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(ClientDetailsActionButtonEditor.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(null, "Error loading database driver.", "Database Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException ex) {
            Logger.getLogger(ClientDetailsActionButtonEditor.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(null, "Error connecting to the database: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private JButton createButton(String text, Color backgroundColor) {
        JButton button = new JButton(text);
        button.setFont(buttonFont);
        button.setHorizontalAlignment(SwingConstants.CENTER);
        button.setVerticalAlignment(SwingConstants.CENTER);
        button.setOpaque(true);
        button.setBorderPainted(false);
        button.setPreferredSize(new DimensionUIResource(80, 25));
        if (backgroundColor != null) {
            button.setBackground(backgroundColor);
            button.setForeground(Color.WHITE);
        }
        return button;
    }

    private void handleAction(String actionType) {
        int row = table.getEditingRow();
        if (row != -1) {
            int id = (int) table.getValueAt(row, 0);
            DefaultTableModel model = (DefaultTableModel) table.getModel();

            switch (actionType) {
                case "View" -> {
                    A_ClientLists clientLists = new A_ClientLists();
                    clientLists.dispose();
                    displayClientDetails(id);
                }
                case "Approve" -> {
                    if (updateClientStatus(id, "approved")) {
                        model.setValueAt("approved", row, 2);
                    }
                }
                case "Disapprove" -> {
                    if (updateClientStatus(id, "disapproved")) {
                        model.setValueAt("disapproved", row, 2);
                    }
                }
                case "Remove" -> {
                    int choice = JOptionPane.showConfirmDialog(
                            null,
                            "Are you sure you want to remove client ID " + id + "?",
                            "Confirm Removal",
                            JOptionPane.YES_NO_OPTION);
                    if (choice == JOptionPane.YES_OPTION) {
                        if (removeClientFromDatabase(id)) {
                            model.removeRow(row);
                        }
                    }
                }
            }
            fireEditingStopped();
        }
    }

    private void displayClientDetails(int clientId) {
        if (connection != null) {
            String selectQuery = "SELECT * FROM clients WHERE id = ?";
            try (PreparedStatement pstmt = connection.prepareStatement(selectQuery)) {
                pstmt.setInt(1, clientId);
                ResultSet rs = pstmt.executeQuery();
                if (rs.next()) {
                    A_ClientsDetails detailsForm = new A_ClientsDetails();
                    Font segoeFont = new Font("Segoe UI", Font.PLAIN, 12);

                    detailsForm.usernameDisplay.setFont(segoeFont);
                    detailsForm.idDisplay.setFont(segoeFont);
                    detailsForm.statusDisplay.setFont(segoeFont);
                    detailsForm.firstnameDisplay.setFont(segoeFont);
                    detailsForm.middlenameDisplay.setFont(segoeFont);
                    detailsForm.lastnameDisplay.setFont(segoeFont);
                    detailsForm.sexDisplay.setFont(segoeFont);
                    detailsForm.birthdateDisplay.setFont(segoeFont);
                    detailsForm.phonenumberDisplay.setFont(segoeFont);
                    detailsForm.gcashnumberDisplay.setFont(segoeFont);
                    detailsForm.emailaddressDisplay.setFont(segoeFont);
                    detailsForm.countryDisplay.setFont(segoeFont);
                    detailsForm.regionDisplay.setFont(segoeFont);
                    detailsForm.provinceDisplay.setFont(segoeFont);
                    detailsForm.cityDisplay.setFont(segoeFont);
                    detailsForm.barangayDisplay.setFont(segoeFont);

                    detailsForm.usernameDisplay.setText(rs.getString("username"));
                    detailsForm.idDisplay.setText(rs.getString("id"));
                    detailsForm.statusDisplay.setText(rs.getString("status"));
                    detailsForm.firstnameDisplay.setText(rs.getString("first_name"));
                    detailsForm.middlenameDisplay.setText(rs.getString("middle_name"));
                    detailsForm.lastnameDisplay.setText(rs.getString("last_name"));
                    detailsForm.sexDisplay.setText(rs.getString("sex"));
                    detailsForm.birthdateDisplay.setText(rs.getString("birth_date"));
                    detailsForm.phonenumberDisplay.setText(rs.getString("phone_number"));
                    detailsForm.gcashnumberDisplay.setText(rs.getString("gcash_number"));
                    detailsForm.emailaddressDisplay.setText(rs.getString("email_address"));
                    detailsForm.countryDisplay.setText(rs.getString("country"));
                    detailsForm.regionDisplay.setText(rs.getString("region"));
                    detailsForm.provinceDisplay.setText(rs.getString("province"));
                    detailsForm.cityDisplay.setText(rs.getString("city"));
                    detailsForm.barangayDisplay.setText(rs.getString("barangay"));

                    detailsForm.setVisible(true);

                } else {
                    showError("No details found for client ID: " + clientId);
                }
            } catch (SQLException ex) {
                Logger.getLogger(ClientDetailsActionButtonEditor.class.getName()).log(Level.SEVERE, null, ex);
                showError("Error retrieving client details: " + ex.getMessage());
            }
        } else {
            showError("Database connection is not established.");
        }
    }

    private boolean updateClientStatus(int clientId, String newStatus) {
        if (connection != null) {
            String updateQuery = "UPDATE clients SET status = ? WHERE id = ?";
            try (PreparedStatement pstmt = connection.prepareStatement(updateQuery)) {
                pstmt.setString(1, newStatus);
                pstmt.setInt(2, clientId);
                int affectedRows = pstmt.executeUpdate();
                if (affectedRows > 0) {
                    return true;
                } else {
                    JOptionPane.showMessageDialog(null, "Failed to update status for client ID " + clientId + ".", "Database Error", JOptionPane.ERROR_MESSAGE);
                    return false;
                }
            } catch (SQLException ex) {
                Logger.getLogger(ClientDetailsActionButtonEditor.class.getName()).log(Level.SEVERE, null, ex);
                JOptionPane.showMessageDialog(null, "Error updating client status: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
                return false;
            }
        } else {
            JOptionPane.showMessageDialog(null, "Database connection is not established.", "Database Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    private boolean removeClientFromDatabase(int clientId) {
        if (connection != null) {
            String deleteQuery = "DELETE FROM clients WHERE id = ?";
            try (PreparedStatement pstmt = connection.prepareStatement(deleteQuery)) {
                pstmt.setInt(1, clientId);
                int affectedRows = pstmt.executeUpdate();
                if (affectedRows > 0) {
                    return true;
                } else {
                    JOptionPane.showMessageDialog(null, "Failed to remove client ID " + clientId + ".", "Database Error", JOptionPane.ERROR_MESSAGE);
                    return false;
                }
            } catch (SQLException ex) {
                Logger.getLogger(ClientDetailsActionButtonEditor.class.getName()).log(Level.SEVERE, null, ex);
                JOptionPane.showMessageDialog(null, "Error removing client: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
                return false;
            }
        } else {
            JOptionPane.showMessageDialog(null, "Database connection is not established.", "Database Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    @Override
    public Component getTableCellEditorComponent(JTable table, Object value,
                                                 boolean isSelected, int row, int column) {
        this.table = table;
        panel.setBackground(isSelected ? table.getSelectionBackground() : table.getBackground());

        JTableHeader tableHeader = table.getTableHeader();
        tableHeader.setFont(headerFont);

        if (column == table.getColumnCount() - 1) {
            return panel;
        } else {
            return null;
        }
    }

    @Override
    public Object getCellEditorValue() {
        return null;
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(null, message, "Error", JOptionPane.ERROR_MESSAGE);
    }
}

