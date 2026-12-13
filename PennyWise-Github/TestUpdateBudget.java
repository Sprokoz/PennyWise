public class TestUpdateBudget {

    public static void main(String[] args) {

        BudgetDAO bdao = new BudgetDAO();

        Budget budget = new Budget(
            1,       // Budget ID
            1,       // Category ID
            5000.00, // New monthly limit
            12,      // December
            2026     // Year
        );

        if (bdao.updateBudget(budget)) {
            System.out.println("Budget updated!");
        } else {
            System.out.println("Budget not found.");
        }
    }
}
