import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.util.List;
import java.io.IOException;

public class TaxSystemGUI extends JFrame {
    private List<Taxpayer> taxpayers;
    private DefaultTableModel tableModel;
    private JTable table;
    private TaxCalculator calculator;
    
    public TaxSystemGUI() {
        // Initialize
        taxpayers = new ArrayList<>();
        calculator = new TaxCalculator();
        
        // Load existing data
        loadData();
        
        // Setup the window
        setTitle("Ghana Tax Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);
        
        // Create main panel
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Add title
        JLabel titleLabel = new JLabel("Ghana Revenue Authority - Tax Management System", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(new Color(0, 102, 51));
        mainPanel.add(titleLabel, BorderLayout.NORTH);
        
        // Create table
        mainPanel.add(createTablePanel(), BorderLayout.CENTER);
        
        // Create button panel
        mainPanel.add(createButtonPanel(), BorderLayout.SOUTH);
        
        add(mainPanel);
        refreshTable();
    }
    
    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        // Table columns
        String[] columns = {"Tax ID", "Name", "Status", "Children", "Dependents", 
                           "Monthly Income", "Relief", "Monthly Tax", "Net Income"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        table.setRowHeight(25);
        
        // Set column widths
        table.getColumnModel().getColumn(0).setPreferredWidth(80);
        table.getColumnModel().getColumn(1).setPreferredWidth(120);
        table.getColumnModel().getColumn(2).setPreferredWidth(60);
        table.getColumnModel().getColumn(3).setPreferredWidth(60);
        table.getColumnModel().getColumn(4).setPreferredWidth(80);
        table.getColumnModel().getColumn(5).setPreferredWidth(100);
        table.getColumnModel().getColumn(6).setPreferredWidth(80);
        table.getColumnModel().getColumn(7).setPreferredWidth(100);
        table.getColumnModel().getColumn(8).setPreferredWidth(100);
        
        JScrollPane scrollPane = new JScrollPane(table);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new GridLayout(2, 5, 10, 10));
        
        // Create simple buttons with good contrast
        JButton addButton = new JButton("Add Taxpayer");
        JButton calculateButton = new JButton("Calculate Tax");
        JButton searchButton = new JButton("Search");
        JButton reportButton = new JButton("Generate Report");
        JButton deleteButton = new JButton("Delete");
        JButton saveButton = new JButton("Save Data");
        JButton refreshButton = new JButton("Refresh");
        JButton helpButton = new JButton("Help");
        JButton exitButton = new JButton("Exit");
        
        // Style all buttons for maximum readability
        JButton[] buttons = {addButton, calculateButton, searchButton, reportButton, 
                             deleteButton, saveButton, refreshButton, helpButton, exitButton};
        
        for (JButton btn : buttons) {
            btn.setFont(new Font("Arial", Font.BOLD, 12));
            btn.setBackground(new Color(240, 240, 240));  // Light gray
            btn.setForeground(Color.BLACK);  // Black text - maximum contrast
            btn.setFocusPainted(false);
            btn.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        }
        
        // Add action listeners
        addButton.addActionListener(e -> addTaxpayer());
        calculateButton.addActionListener(e -> calculateSelectedTax());
        searchButton.addActionListener(e -> searchTaxpayer());
        reportButton.addActionListener(e -> generateReport());
        deleteButton.addActionListener(e -> deleteSelectedTaxpayer());
        saveButton.addActionListener(e -> saveData());
        refreshButton.addActionListener(e -> refreshTable());
        helpButton.addActionListener(e -> showHelp());
        exitButton.addActionListener(e -> exitApplication());
        
        panel.add(addButton);
        panel.add(calculateButton);
        panel.add(searchButton);
        panel.add(reportButton);
        panel.add(deleteButton);
        panel.add(saveButton);
        panel.add(refreshButton);
        panel.add(helpButton);
        panel.add(exitButton);
        
        return panel;
    }
    
    private void addTaxpayer() {
        // Create input panel
        JPanel panel = new JPanel(new GridLayout(0, 2, 10, 10));
        
        JTextField nameField = new JTextField(20);
        JTextField taxIdField = new JTextField(20);
        JTextField incomeField = new JTextField(20);
        JCheckBox marriedCheck = new JCheckBox();
        JTextField childrenField = new JTextField(20);
        JTextField dependentsField = new JTextField(20);
        
        panel.add(new JLabel("Full Name:"));
        panel.add(nameField);
        panel.add(new JLabel("Tax ID (e.g., GRA-001):"));
        panel.add(taxIdField);
        panel.add(new JLabel("Monthly Income (GHS):"));
        panel.add(incomeField);
        panel.add(new JLabel("Married:"));
        panel.add(marriedCheck);
        panel.add(new JLabel("Number of Children (max 3 for relief):"));
        panel.add(childrenField);
        panel.add(new JLabel("Number of Other Dependents:"));
        panel.add(dependentsField);
        
        int result = JOptionPane.showConfirmDialog(this, panel, "Add New Taxpayer", 
                                                   JOptionPane.OK_CANCEL_OPTION);
        
        if (result == JOptionPane.OK_OPTION) {
            try {
                String name = nameField.getText().trim();
                String taxId = taxIdField.getText().trim();
                double income = Double.parseDouble(incomeField.getText().trim());
                boolean isMarried = marriedCheck.isSelected();
                int children = Integer.parseInt(childrenField.getText().trim());
                int dependents = Integer.parseInt(dependentsField.getText().trim());
                
                // Validation
                if (name.isEmpty() || taxId.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Name and Tax ID cannot be empty!");
                    return;
                }
                
                if (income < 0) {
                    JOptionPane.showMessageDialog(this, "Income cannot be negative!");
                    return;
                }
                
                if (children < 0 || dependents < 0) {
                    JOptionPane.showMessageDialog(this, "Children and dependents cannot be negative!");
                    return;
                }
                
                // Check for duplicate Tax ID
                for (Taxpayer tp : taxpayers) {
                    if (tp.getTaxId().equalsIgnoreCase(taxId)) {
                        JOptionPane.showMessageDialog(this, "Tax ID already exists!");
                        return;
                    }
                }
                
                Taxpayer tp = new Taxpayer(name, taxId, income, isMarried, children, dependents);
                taxpayers.add(tp);
                refreshTable();
                
                JOptionPane.showMessageDialog(this, "Taxpayer added successfully!");
                
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid input! Please enter numbers correctly.");
            }
        }
    }
    
    private void calculateSelectedTax() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a taxpayer first!");
            return;
        }
        
        Taxpayer tp = taxpayers.get(selectedRow);
        TaxCalculator.TaxBreakdown breakdown = calculator.getTaxBreakdown(tp);
        
        // Show detailed calculation in a scrollable text area
        JTextArea textArea = new JTextArea(breakdown.getFormattedBreakdown());
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        textArea.setEditable(false);
        
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(500, 400));
        
        JOptionPane.showMessageDialog(this, scrollPane, "Tax Calculation for " + tp.getName(), 
                                      JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void searchTaxpayer() {
        String searchId = JOptionPane.showInputDialog(this, "Enter Tax ID to search:");
        if (searchId != null && !searchId.trim().isEmpty()) {
            for (Taxpayer tp : taxpayers) {
                if (tp.getTaxId().equalsIgnoreCase(searchId.trim())) {
                    TaxCalculator.TaxBreakdown breakdown = calculator.getTaxBreakdown(tp);
                    JOptionPane.showMessageDialog(this, breakdown.getFormattedBreakdown(), 
                                                  "Taxpayer Found", JOptionPane.INFORMATION_MESSAGE);
                    return;
                }
            }
            JOptionPane.showMessageDialog(this, "Taxpayer not found!");
        }
    }
    
    private void generateReport() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a taxpayer to generate report!");
            return;
        }
        
        Taxpayer tp = taxpayers.get(selectedRow);
        TaxCalculator.TaxBreakdown breakdown = calculator.getTaxBreakdown(tp);
        
        // Ask for file name
        String fileName = JOptionPane.showInputDialog(this, "Enter report filename (without extension):", 
                                                      tp.getTaxId() + "_report");
        
        if (fileName != null && !fileName.trim().isEmpty()) {
            // Generate both text and HTML reports
    
            PDFGenerator.generateHTMLReport(tp, breakdown, fileName);
            
            JOptionPane.showMessageDialog(this, 
                "Reports generated!\n\n" +
                "Files created:\n" +
    
                "• " + fileName + ".html (Open in browser → Print to PDF)\n\n" +
                "Location: " + System.getProperty("user.dir"),
                "Report Generated", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void deleteSelectedTaxpayer() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a taxpayer to delete!");
            return;
        }
        
        Taxpayer tp = taxpayers.get(selectedRow);
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to delete " + tp.getName() + "?", 
            "Confirm Delete", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            taxpayers.remove(selectedRow);
            refreshTable();
            JOptionPane.showMessageDialog(this, "Taxpayer deleted!");
        }
    }
    
    private void refreshTable() {
        tableModel.setRowCount(0);  // Clear table
        
        for (Taxpayer tp : taxpayers) {
            TaxCalculator.TaxBreakdown breakdown = calculator.getTaxBreakdown(tp);
            
            Object[] row = {
                tp.getTaxId(),
                tp.getName(),
                tp.isMarried() ? "Married" : "Single",
                tp.getNumberOfChildren(),
                tp.getNumberOfDependents(),
                String.format("GHS %,.2f", tp.getMonthlyIncome()),
                String.format("GHS %,.2f", tp.getTotalRelief()),
                String.format("GHS %,.2f", breakdown.monthlyTax),
                String.format("GHS %,.2f", breakdown.netMonthly)
            };
            tableModel.addRow(row);
        }
        
        // Update title with count
        setTitle("Ghana Tax Management System - Total Taxpayers: " + taxpayers.size());
    }
    
    private void saveData() {
        try {
            FileManager.saveTaxpayers(taxpayers);
            JOptionPane.showMessageDialog(this, "Data saved successfully!\n\nLocation: " + 
                                          FileManager.getFilePath());
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error saving data: " + ex.getMessage());
        }
    }
    
    private void loadData() {
        taxpayers = FileManager.loadTaxpayers();
    }
    
    private void showHelp() {
        String helpText = """
            GHANA TAX MANAGEMENT SYSTEM - HELP GUIDE
            
            HOW TO USE:
            
            1. ADD TAXPAYER:
               - Click 'Add Taxpayer' button
               - Enter personal details and monthly income
               - Check 'Married' if applicable
               - Enter number of children (max 3 for relief)
               - Enter number of other dependents
            
            2. CALCULATE TAX:
               - Select a taxpayer from the table
               - Click 'Calculate Tax' to see detailed breakdown
            
            3. GENERATE REPORT:
               - Select a taxpayer
               - Click 'Generate Report' to create text and HTML reports
            
            4. SEARCH:
               - Click 'Search' and enter Tax ID to find a taxpayer
            
            5. SAVE DATA:
               - Always save your data before exiting!
            
            TAX RELIEFS (Monthly):
            • Married Person: GHS 200
            • Child Relief: GHS 100 per child (max 3)
            • Dependent Relief: GHS 50 per dependent
            
            TAX BRACKETS (Monthly):
            • First GHS 402: 0%
            • Next GHS 110: 5%
            • Next GHS 130: 10%
            • Next GHS 3,000: 17.5%
            • Next GHS 16,395: 25%
            • Above GHS 20,000: 30%
            
            For more information, visit: gra.gov.gh
            """;
        
        JTextArea textArea = new JTextArea(helpText);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        textArea.setEditable(false);
        
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(600, 500));
        
        JOptionPane.showMessageDialog(this, scrollPane, "Help Guide", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void exitApplication() {
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Save data before exiting?", "Exit", JOptionPane.YES_NO_CANCEL_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            saveData();
            System.exit(0);
        } else if (confirm == JOptionPane.NO_OPTION) {
            System.exit(0);
        }
    }
    
    public static void main(String[] args) {
        // Set look and feel to match OS
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Start the application
        SwingUtilities.invokeLater(() -> {
            new TaxSystemGUI().setVisible(true);
        });
    }
}