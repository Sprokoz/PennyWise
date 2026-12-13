public class TestDeleteBudget {

    public static void main(String[] args) {

        BudgetDAO bdao = new BudgetDAO();

        if (bdao.deleteBudget(1)) {
            System.out.println("Budget deleted!");
        } else {
            System.out.println("Budget not found.");
        }
    }
}
