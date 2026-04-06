import java.io.Serializable;

public class Taxpayer implements Serializable {
    private String name;
    private String taxId;
    private double monthlyIncome;
    private boolean isMarried;
    private int numberOfChildren;
    private int numberOfDependents;
    
    // Constructor
    public Taxpayer(String name, String taxId, double monthlyIncome, 
                    boolean isMarried, int numberOfChildren, int numberOfDependents) {
        this.name = name;
        this.taxId = taxId;
        this.monthlyIncome = monthlyIncome;
        this.isMarried = isMarried;
        this.numberOfChildren = numberOfChildren;
        this.numberOfDependents = numberOfDependents;
    }
    
    // Getters
    public String getName() { return name; }
    public String getTaxId() { return taxId; }
    public double getMonthlyIncome() { return monthlyIncome; }
    public boolean isMarried() { return isMarried; }
    public int getNumberOfChildren() { return numberOfChildren; }
    public int getNumberOfDependents() { return numberOfDependents; }
    
    // Setters
    public void setName(String name) { this.name = name; }
    public void setTaxId(String taxId) { this.taxId = taxId; }
    public void setMonthlyIncome(double monthlyIncome) { this.monthlyIncome = monthlyIncome; }
    public void setMarried(boolean isMarried) { this.isMarried = isMarried; }
    public void setNumberOfChildren(int numberOfChildren) { this.numberOfChildren = numberOfChildren; }
    public void setNumberOfDependents(int numberOfDependents) { this.numberOfDependents = numberOfDependents; }
    
    // Calculate total relief
    public double getTotalRelief() {
        double relief = 0;
        
        // Married person relief
        if (isMarried) {
            relief += 200;
        }
        
        // Child relief (max 3 children)
        int childrenForRelief = Math.min(numberOfChildren, 3);
        relief += childrenForRelief * 100;
        
        // Other dependents relief
        relief += numberOfDependents * 50;
        
        return relief;
    }
    
    @Override
    public String toString() {
        return String.format("ID: %s | Name: %s | Monthly: GHS %.2f | Relief: GHS %.2f", 
                            taxId, name, monthlyIncome, getTotalRelief());
    }
}