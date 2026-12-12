import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

public class CoffeePosFrame extends JFrame {
    private static class MenuPreset {
        final String id;
        final String name;
        final double basePrice;
        final boolean isBeverage;

        MenuPreset(String id, String name, double basePrice, boolean isBeverage) {
            this.id = id;
            this.name = name;
            this.basePrice = basePrice;
            this.isBeverage = isBeverage;
        }

        @Override
        public String toString() {
            String typeTag = isBeverage ? "Beverage" : "Bakery";
            return String.format("[%s] %s - %.2f THB (%s)", id, name, basePrice, typeTag);
        }
    }

    private static class OrderEntry {
        final MenuItem item;
        final double discountPercent;

        OrderEntry(MenuItem item, double discountPercent) {
            this.item = item;
            this.discountPercent = discountPercent;
        }

        double getSubtotal() {
            return item.calculateSubtotal();
        }

        double getDiscountedSubtotal() {
            return item.applyDiscount(discountPercent);
        }
    }

    private final List<OrderEntry> cart = new ArrayList<>();
    private final ReceiptFileManager fileManager = new ReceiptFileManager();

    private final JComboBox<MenuPreset> menuComboBox;
    private final JComboBox<String> sizeComboBox;
    private final JCheckBox icedCheckBox;
    private final JCheckBox warmUpCheckBox;
    private final JTextField quantityField;
    private final JTextField discountField;

    private final DefaultTableModel tableModel;
    private final JTable orderTable;

    private final JLabel subtotalValueLabel;
    private final JLabel netTotalValueLabel;

    public CoffeePosFrame() {
        super("Coffee POS System - OOP Capstone (Lab 05)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(850, 560);
        setMinimumSize(new Dimension(800, 520));
        setLocationRelativeTo(null);

        JPanel rootPanel = new JPanel(new BorderLayout(10, 10));
        rootPanel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        setContentPane(rootPanel);

        // --- Top Input Panel ---
        JPanel inputPanel = new JPanel(new GridBagLayout());
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add Menu Item to Order"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 6, 5, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        MenuPreset[] presets = {
            new MenuPreset("B001", "Espresso", 55.00, true),
            new MenuPreset("B002", "Americano", 65.00, true),
            new MenuPreset("B003", "Caramel Latte", 75.00, true),
            new MenuPreset("B004", "Matcha Latte", 80.00, true),
            new MenuPreset("K001", "Butter Croissant", 55.00, false),
            new MenuPreset("K002", "Chocolate Brownie", 70.00, false),
            new MenuPreset("K003", "Blueberry Cheesecake", 95.00, false)
        };

        menuComboBox = new JComboBox<>(presets);
        sizeComboBox = new JComboBox<>(new String[] { "S", "M", "L" });
        sizeComboBox.setSelectedItem("M");
        icedCheckBox = new JCheckBox("Iced (+5 THB)");
        warmUpCheckBox = new JCheckBox("Warm Up");
        quantityField = new JTextField("1", 5);
        discountField = new JTextField("0", 5);
        JButton addButton = new JButton("Add to Order");
        addButton.setFont(addButton.getFont().deriveFont(Font.BOLD));

        // Row 0: Menu selection + Size + Beverage/Bakery options
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0;
        inputPanel.add(new JLabel("Menu Item:"), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 3;
        gbc.weightx = 1.0;
        inputPanel.add(menuComboBox, gbc);

        gbc.gridwidth = 1;
        gbc.gridx = 4;
        gbc.weightx = 0;
        inputPanel.add(new JLabel("Size:"), gbc);

        gbc.gridx = 5;
        inputPanel.add(sizeComboBox, gbc);

        gbc.gridx = 6;
        inputPanel.add(icedCheckBox, gbc);

        gbc.gridx = 7;
        inputPanel.add(warmUpCheckBox, gbc);

        // Row 1: Quantity, Discount %, Add button
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0;
        inputPanel.add(new JLabel("Quantity:"), gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.2;
        inputPanel.add(quantityField, gbc);

        gbc.gridx = 2;
        gbc.weightx = 0;
        inputPanel.add(new JLabel("Discount (%):"), gbc);

        gbc.gridx = 3;
        gbc.weightx = 0.2;
        inputPanel.add(discountField, gbc);

        gbc.gridx = 4;
        gbc.gridwidth = 4;
        gbc.weightx = 0.6;
        inputPanel.add(addButton, gbc);

        rootPanel.add(inputPanel, BorderLayout.NORTH);

        // --- Center Order Table ---
        String[] columns = {
            "ID", "Item Name", "Details", "Prep Note", "Qty", "Subtotal", "After Discount"
        };
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        orderTable = new JTable(tableModel);
        orderTable.setRowHeight(24);
        orderTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        orderTable.getTableHeader().setReorderingAllowed(false);

        int[] columnWidths = { 55, 130, 110, 235, 45, 85, 100 };
        for (int i = 0; i < columnWidths.length; i++) {
            orderTable.getColumnModel().getColumn(i).setPreferredWidth(columnWidths[i]);
        }

        DefaultTableCellRenderer rightRenderer = new DefaultTableCellRenderer();
        rightRenderer.setHorizontalAlignment(SwingConstants.RIGHT);
        orderTable.getColumnModel().getColumn(4).setCellRenderer(rightRenderer);
        orderTable.getColumnModel().getColumn(5).setCellRenderer(rightRenderer);
        orderTable.getColumnModel().getColumn(6).setCellRenderer(rightRenderer);

        JScrollPane tableScrollPane = new JScrollPane(orderTable);
        tableScrollPane.setBorder(BorderFactory.createTitledBorder("Current Order Items"));
        rootPanel.add(tableScrollPane, BorderLayout.CENTER);

        // --- Bottom Summary & Action Panel ---
        JPanel bottomPanel = new JPanel(new BorderLayout(10, 8));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(4, 0, 0, 0));

        JPanel summaryPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 18, 6));
        subtotalValueLabel = new JLabel("Subtotal: 0.00 THB");
        subtotalValueLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));

        netTotalValueLabel = new JLabel("Net Total (After Discount): 0.00 THB");
        netTotalValueLabel.setFont(new Font("SansSerif", Font.BOLD, 15));
        netTotalValueLabel.setForeground(new Color(0, 110, 60));

        summaryPanel.add(subtotalValueLabel);
        summaryPanel.add(netTotalValueLabel);

        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 4));
        JButton removeButton = new JButton("Remove Selected");
        JButton historyButton = new JButton("View Sales History");
        JButton checkoutButton = new JButton("Checkout & Save CSV");
        checkoutButton.setFont(checkoutButton.getFont().deriveFont(Font.BOLD));

        actionPanel.add(removeButton);
        actionPanel.add(historyButton);
        actionPanel.add(checkoutButton);

        bottomPanel.add(summaryPanel, BorderLayout.NORTH);
        bottomPanel.add(actionPanel, BorderLayout.SOUTH);
        rootPanel.add(bottomPanel, BorderLayout.SOUTH);

        // --- Event Listeners ---
        menuComboBox.addActionListener(e -> updateOptionControls());
        addButton.addActionListener(e -> handleAddItem());
        removeButton.addActionListener(e -> handleRemoveSelected());
        checkoutButton.addActionListener(e -> handleCheckout());
        historyButton.addActionListener(e -> handleViewSalesHistory());

        updateOptionControls();
    }

    private void updateOptionControls() {
        MenuPreset selected = (MenuPreset) menuComboBox.getSelectedItem();
        if (selected == null) {
            return;
        }
        sizeComboBox.setEnabled(selected.isBeverage);
        icedCheckBox.setEnabled(selected.isBeverage);
        warmUpCheckBox.setEnabled(!selected.isBeverage);
        if (selected.isBeverage) {
            warmUpCheckBox.setSelected(false);
        } else {
            icedCheckBox.setSelected(false);
        }
    }

    private void handleAddItem() {
        try {
            MenuPreset preset = (MenuPreset) menuComboBox.getSelectedItem();
            if (preset == null) {
                throw new InvalidOrderException("Please select a menu item.");
            }

            int quantity = parseQuantity(quantityField.getText());
            double discountPercent = parseDiscount(discountField.getText());

            MenuItem menuItem;
            if (preset.isBeverage) {
                String size = (String) sizeComboBox.getSelectedItem();
                boolean isIced = icedCheckBox.isSelected();
                menuItem = new Beverage(preset.id, preset.name, preset.basePrice, quantity, size, isIced);
            } else {
                boolean isWarmedUp = warmUpCheckBox.isSelected();
                menuItem = new Bakery(preset.id, preset.name, preset.basePrice, quantity, isWarmedUp);
            }

            OrderEntry entry = new OrderEntry(menuItem, discountPercent);
            cart.add(entry);
            tableModel.addRow(new Object[] {
                menuItem.getItemId(),
                menuItem.getName(),
                menuItem.getDetails(),
                menuItem.getPreparationNote(),
                menuItem.getQuantity(),
                String.format("%.2f", entry.getSubtotal()),
                String.format("%.2f", entry.getDiscountedSubtotal())
            });

            updateSummaryLabels();
            quantityField.setText("1");
        } catch (InvalidOrderException | IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Invalid Order Input",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private int parseQuantity(String rawText) throws InvalidOrderException {
        if (rawText == null || rawText.isBlank()) {
            throw new InvalidOrderException("Quantity is required.");
        }
        try {
            int qty = Integer.parseInt(rawText.trim());
            if (qty <= 0) {
                throw new InvalidOrderException("Quantity must be a positive integer greater than 0.");
            }
            return qty;
        } catch (NumberFormatException e) {
            throw new InvalidOrderException("Quantity must be a valid whole number.", e);
        }
    }

    private double parseDiscount(String rawText) throws InvalidOrderException {
        if (rawText == null || rawText.isBlank()) {
            return 0.0;
        }
        try {
            double discount = Double.parseDouble(rawText.trim());
            if (discount < 0 || discount > 100) {
                throw new InvalidOrderException("Discount must be between 0 and 100%.");
            }
            return discount;
        } catch (NumberFormatException e) {
            throw new InvalidOrderException("Discount must be a valid number.", e);
        }
    }

    private void handleRemoveSelected() {
        int selectedRow = orderTable.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select an item row in the table to remove.",
                    "No Item Selected",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        cart.remove(selectedRow);
        tableModel.removeRow(selectedRow);
        updateSummaryLabels();
    }

    private void handleCheckout() {
        try {
            if (cart.isEmpty()) {
                throw new InvalidOrderException("Cannot checkout: the order cart is empty.");
            }

            double subtotal = 0.0;
            double netTotal = 0.0;
            StringBuilder summaryBuilder = new StringBuilder();
            StringBuilder receiptBuilder = new StringBuilder();
            receiptBuilder.append("========= COFFEE POS RECEIPT =========\n");

            for (int i = 0; i < cart.size(); i++) {
                OrderEntry entry = cart.get(i);
                MenuItem item = entry.item;
                double itemSubtotal = entry.getSubtotal();
                double itemNet = entry.getDiscountedSubtotal();
                subtotal += itemSubtotal;
                netTotal += itemNet;

                if (i > 0) {
                    summaryBuilder.append(" | ");
                }
                summaryBuilder.append(item.getName())
                        .append(" (")
                        .append(item.getDetails())
                        .append(") x")
                        .append(item.getQuantity());

                receiptBuilder.append(String.format("%s x%d (%s) -> %.2f THB%n",
                        item.getName(), item.getQuantity(), item.getDetails(), itemNet));
            }

            double effectiveDiscountPct = subtotal > 0
                    ? ((subtotal - netTotal) / subtotal) * 100.0
                    : 0.0;

            boolean saved = fileManager.saveTransaction(
                    summaryBuilder.toString(), effectiveDiscountPct, netTotal);

            receiptBuilder.append("--------------------------------------\n");
            receiptBuilder.append(String.format("Subtotal   : %.2f THB%n", subtotal));
            receiptBuilder.append(String.format("Net Total  : %.2f THB%n", netTotal));
            receiptBuilder.append(String.format("Saved CSV  : %s%n", saved ? "YES" : "FAILED"));
            receiptBuilder.append("======================================");

            JOptionPane.showMessageDialog(
                    this,
                    receiptBuilder.toString(),
                    "Checkout Completed",
                    JOptionPane.INFORMATION_MESSAGE);

            cart.clear();
            tableModel.setRowCount(0);
            updateSummaryLabels();
        } catch (InvalidOrderException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Checkout Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleViewSalesHistory() {
        List<String> records = fileManager.readSalesHistory();
        JTextArea textArea = new JTextArea(16, 68);
        textArea.setEditable(false);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));

        if (records.isEmpty()) {
            textArea.setText("No sales history found yet.\nFile path: " + fileManager.getFilePath());
        } else {
            StringBuilder content = new StringBuilder();
            for (String line : records) {
                content.append(line).append("\n");
            }
            textArea.setText(content.toString());
        }
        textArea.setCaretPosition(0);

        JScrollPane scrollPane = new JScrollPane(textArea);
        JOptionPane.showMessageDialog(
                this,
                scrollPane,
                "Sales History (data/sales_history.csv)",
                JOptionPane.PLAIN_MESSAGE);
    }

    private void updateSummaryLabels() {
        double subtotal = 0.0;
        double netTotal = 0.0;
        for (OrderEntry entry : cart) {
            subtotal += entry.getSubtotal();
            netTotal += entry.getDiscountedSubtotal();
        }
        subtotalValueLabel.setText(String.format("Subtotal: %.2f THB", subtotal));
        netTotalValueLabel.setText(String.format("Net Total (After Discount): %.2f THB", netTotal));
    }
}
