public class Budget {

    private int budgetID;
    private int categoryID;
    private double monthlyLimit;
    private int budgetMonth;
    private int budgetYear;

    // Constructor for NEW budgets
    public Budget(int categoryID, double monthlyLimit,
                  int budgetMonth, int budgetYear) {

        this.categoryID = categoryID;
        this.monthlyLimit = monthlyLimit;
        this.budgetMonth = budgetMonth;
        this.budgetYear = budgetYear;
    }

    // Constructor for EXISTING budgets
    public Budget(int budgetID, int categoryID,
                  double monthlyLimit, int budgetMonth,
                  int budgetYear) {

        this.budgetID = budgetID;
        this.categoryID = categoryID;
        this.monthlyLimit = monthlyLimit;
        this.budgetMonth = budgetMonth;
        this.budgetYear = budgetYear;
    }

    // Getters
    public int getBudgetID() {
        return budgetID;
    }

    public int getCategoryID() {
        return categoryID;
    }

    public double getMonthlyLimit() {
        return monthlyLimit;
    }

    public int getBudgetMonth() {
        return budgetMonth;
    }

    public int getBudgetYear() {
        return budgetYear;
    }
}
