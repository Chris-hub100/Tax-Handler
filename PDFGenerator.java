import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class PDFGenerator {
    
    // We'll create a simple HTML/Text file that can be printed to PDF
    // Since pure Java doesn't have built-in PDF, we'll create a formatted text file
    // that the user can "Print to PDF" from any viewer
    
    public static void generateTaxReport(Taxpayer tp, TaxCalculator.TaxBreakdown breakdown, String filename) {
        try {
            // Create a nicely formatted text file
            FileWriter writer = new FileWriter(filename + ".txt");
            
            writer.write("╔════════════════════════════════════════════════════════════╗\n");
            writer.write("║              GHANA REVENUE AUTHORITY                        ║\n");
            writer.write("║              TAX CALCULATION REPORT                         ║\n");
            writer.write("╚════════════════════════════════════════════════════════════╝\n\n");
            
            writer.write("Report Generated: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss")) + "\n\n");
            
            writer.write("═══════════════════════════════════════════════════════════════\n");
            writer.write("TAXPAYER INFORMATION\n");
            writer.write("═══════════════════════════════════════════════════════════════\n");
            writer.write(String.format("Name: %s\n", tp.getName()));
            writer.write(String.format("Tax ID: %s\n", tp.getTaxId()));
            writer.write(String.format("Marital Status: %s\n", tp.isMarried() ? "Married" : "Single"));
            writer.write(String.format("Number of Children: %d\n", tp.getNumberOfChildren()));
            writer.write(String.format("Number of Dependents: %d\n\n", tp.getNumberOfDependents()));
            
            writer.write(breakdown.getFormattedBreakdown());
            
            writer.write("\n\n═══════════════════════════════════════════════════════════════\n");
            writer.write("DISCLAIMER: This is a computer-generated tax estimate.\n");
            writer.write("For official tax filing, please consult Ghana Revenue Authority.\n");
            writer.write("═══════════════════════════════════════════════════════════════\n");
            
            writer.close();
            
        } catch (IOException e) {
            System.err.println("Error generating report: " + e.getMessage());
        }
    }
    
    // Generate HTML version (can be opened in browser and printed to PDF)
    public static void generateHTMLReport(Taxpayer tp, TaxCalculator.TaxBreakdown breakdown, String filename) {
        try {
            FileWriter writer = new FileWriter(filename + ".html");
            
            writer.write("<!DOCTYPE html>\n");
            writer.write("<html>\n<head>\n");
            writer.write("<title>Ghana Tax Report - " + tp.getName() + "</title>\n");
            writer.write("<style>\n");
            writer.write("body { font-family: Arial, sans-serif; margin: 40px; }\n");
            writer.write(".header { background-color: #006633; color: white; padding: 20px; text-align: center; }\n");
            writer.write(".section { border: 1px solid #ddd; margin: 20px 0; padding: 15px; }\n");
            writer.write(".section-title { background-color: #f4f4f4; padding: 10px; font-weight: bold; }\n");
            writer.write(".amount { font-weight: bold; color: #006633; }\n");
            writer.write("</style>\n");
            writer.write("</head>\n<body>\n");
            
            writer.write("<div class='header'>\n");
            writer.write("<h1>Ghana Revenue Authority</h1>\n");
            writer.write("<h2>Tax Calculation Report</h2>\n");
            writer.write("</div>\n");
            
            writer.write("<div class='section'>\n");
            writer.write("<div class='section-title'>TAXPAYER INFORMATION</div>\n");
            writer.write(String.format("<p><strong>Name:</strong> %s</p>\n", tp.getName()));
            writer.write(String.format("<p><strong>Tax ID:</strong> %s</p>\n", tp.getTaxId()));
            writer.write(String.format("<p><strong>Status:</strong> %s</p>\n", tp.isMarried() ? "Married" : "Single"));
            writer.write(String.format("<p><strong>Children:</strong> %d</p>\n", tp.getNumberOfChildren()));
            writer.write(String.format("<p><strong>Dependents:</strong> %d</p>\n", tp.getNumberOfDependents()));
            writer.write("</div>\n");
            
            writer.write("<div class='section'>\n");
            writer.write("<div class='section-title'>TAX CALCULATION</div>\n");
            writer.write(String.format("<p><strong>Monthly Income:</strong> <span class='amount'>GHS %,.2f</span></p>\n", breakdown.monthlyIncome));
            writer.write(String.format("<p><strong>Total Relief:</strong> <span class='amount'>GHS %,.2f</span></p>\n", breakdown.totalRelief));
            writer.write(String.format("<p><strong>Taxable Income:</strong> <span class='amount'>GHS %,.2f</span></p>\n", breakdown.taxableIncome));
            writer.write(String.format("<p><strong>Monthly Tax:</strong> <span class='amount'>GHS %,.2f</span></p>\n", breakdown.monthlyTax));
            writer.write(String.format("<p><strong>Annual Tax:</strong> <span class='amount'>GHS %,.2f</span></p>\n", breakdown.annualTax));
            writer.write(String.format("<p><strong>Net Monthly Income:</strong> <span class='amount'>GHS %,.2f</span></p>\n", breakdown.netMonthly));
            writer.write(String.format("<p><strong>Net Annual Income:</strong> <span class='amount'>GHS %,.2f</span></p>\n", breakdown.netAnnual));
            writer.write("</div>\n");
            
            writer.write("<p style='font-size: 12px; color: gray;'>Generated on: " + 
                        LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss")) + "</p>\n");
            
            writer.write("</body>\n</html>\n");
            writer.close();
            
        } catch (IOException e) {
            System.err.println("Error generating HTML report: " + e.getMessage());
        }
    }
}