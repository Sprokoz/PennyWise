public class TestBudget {

    public static void main(String[] args) {

        BudgetDAO bdao = new BudgetDAO();

        Budget budget = new Budget(
            1,       // Category ID
            3000.00, // Monthly limit
            12,      // December
            2026     // Year
        );

        if (bdao.addBudget(budget)) {
            System.out.println("Budget added successfully!");
        } else {
            System.out.println("Failed to add budget.");
        }
    }
}
