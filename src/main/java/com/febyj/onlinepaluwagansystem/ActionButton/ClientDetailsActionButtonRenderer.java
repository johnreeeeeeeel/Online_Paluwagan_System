package com.febyj.onlinepaluwagansystem.ActionButton;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.*;
import javax.swing.plaf.*;

public class ClientDetailsActionButtonRenderer extends JPanel implements TableCellRenderer {
    private JButton viewBtn, approveBtn, disapproveBtn, removeBtn;
    private final Font buttonFont = new Font("Segoe UI", Font.PLAIN, 12);
    private final Font dataFont = new Font("Arial", Font.BOLD, 12); // Font for ID, Username, Status
    private final Font headerFont = new Font("Arial", Font.BOLD, 14);

    public ClientDetailsActionButtonRenderer() {
        setLayout(new GridBagLayout());
        setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        gbc.insets.right = 5;

        viewBtn = createButton("View", new Color(0, 100, 255));
        add(viewBtn, gbc);

        gbc.gridx++;
        approveBtn = createButton("Approve", new Color(255, 102, 102));
        add(approveBtn, gbc);

        gbc.gridx++;
        disapproveBtn = createButton("Disapprove", new Color(0, 153, 0));
        add(disapproveBtn, gbc);

        gbc.gridx++;
        gbc.insets.right = 0;
        removeBtn = createButton("Remove", Color.RED); // Red
        add(removeBtn, gbc);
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

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value,
                                                     boolean isSelected, boolean hasFocus,
                                                     int row, int column) {
        setBackground(isSelected ? table.getSelectionBackground() : table.getBackground());

        JTableHeader tableHeader = table.getTableHeader();
        tableHeader.setFont(headerFont);

        if (column == 0 || column == 1 || column == 2) { 
            DefaultTableCellRenderer renderer = new DefaultTableCellRenderer();
            renderer.setFont(dataFont);
            renderer.setHorizontalAlignment(SwingConstants.CENTER);
            return renderer.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
        }
        return this;
    }
}

