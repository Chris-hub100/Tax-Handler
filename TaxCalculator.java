public class TaxCalculator {
    
    // Ghana tax brackets (monthly)
    public double calculateTax(double monthlyIncome, double relief) {
        // First apply relief
        double taxableIncome = monthlyIncome - relief;
        if (taxableIncome <= 0) {
            return 0;
        }
        
        double tax = 0;
        
        // Ghana tax brackets
        if (taxableIncome <= 402) {
            tax = 0;
        }
        else if (taxableIncome <= 512) { // 402 + 110
            tax = (taxableIncome - 402) * 0.05;
        }
        else if (taxableIncome <= 642) { // 512 + 130
            tax = (110 * 0.05) + (taxableIncome - 512) * 0.10;
        }
        else if (taxableIncome <= 3642) { // 642 + 3000
            tax = (110 * 0.05) + (130 * 0.10) + (taxableIncome - 642) * 0.175;
        }
        else if (taxableIncome <= 20037) { // 3642 + 16395
            tax = (110 * 0.05) + (130 * 0.10) + (3000 * 0.175) + (taxableIncome - 3642) * 0.25;
        }
        else {
            tax = (110 * 0.05) + (130 * 0.10) + (3000 * 0.175) + (16395 * 0.25) + (taxableIncome - 20037) * 0.30;
        }
        
        return tax;
    }
    
    // Calculate annual tax
    public double calculateAnnualTax(double monthlyIncome, double relief) {
        return calculateTax(monthlyIncome, relief) * 12;
    }
    
    // Get detailed breakdown
    public TaxBreakdown getTaxBreakdown(Taxpayer tp) {
        double monthlyIncome = tp.getMonthlyIncome();
        double relief = tp.getTotalRelief();
        double taxableIncome = Math.max(0, monthlyIncome - relief);
        double monthlyTax = calculateTax(monthlyIncome, relief);
        double annualTax = monthlyTax * 12;
        double netMonthly = monthlyIncome - monthlyTax;
        double netAnnual = netMonthly * 12;
        
        return new TaxBreakdown(monthlyIncome, relief, taxableIncome, 
                                monthlyTax, annualTax, netMonthly, netAnnual);
    }
    
    // Helper class for tax breakdown
    public static class TaxBreakdown {
        public double monthlyIncome;
        public double totalRelief;
        public double taxableIncome;
        public double monthlyTax;
        public double annualTax;
        public double netMonthly;
        public double netAnnual;
        
        public TaxBreakdown(double monthlyIncome, double totalRelief, double taxableIncome,
                           double monthlyTax, double annualTax, double netMonthly, double netAnnual) {
            this.monthlyIncome = monthlyIncome;
            this.totalRelief = totalRelief;
            this.taxableIncome = taxableIncome;
            this.monthlyTax = monthlyTax;
            this.annualTax = annualTax;
            this.netMonthly = netMonthly;
            this.netAnnual = netAnnual;
        }
        
        public String getFormattedBreakdown() {
            return String.format("""
                ═══════════════════════════════════════════
                📊 TAX CALCULATION BREAKDOWN
                ═══════════════════════════════════════════
                
                Monthly Income:        GHS %,.2f
                
                TAX RELIEFS:
                • Married Relief:      GHS %.2f
                • Child Relief:        GHS %.2f  
                • Dependent Relief:    GHS %.2f
                ───────────────────────────────────────────
                Total Relief:          GHS %,.2f
                
                Taxable Income:        GHS %,.2f
                
                TAX CALCULATION:
                Monthly Tax:           GHS %,.2f
                Annual Tax:            GHS %,.2f
                
                AFTER TAX:
                Net Monthly Income:    GHS %,.2f
                Net Annual Income:     GHS %,.2f
                ═══════════════════════════════════════════
                """,
                monthlyIncome,
                getMarriedRelief(),
                getChildRelief(),
                getDependentRelief(),
                totalRelief,
                taxableIncome,
                monthlyTax,
                annualTax,
                netMonthly,
                netAnnual
            );
        }
        
        private double getMarriedRelief() { return 200; }
        private double getChildRelief() { return 100; }
        private double getDependentRelief() { return 50; }
    }
}