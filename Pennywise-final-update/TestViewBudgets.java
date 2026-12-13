import java.util.ArrayList;

public class TestViewBudgets {

    public static void main(String[] args) {

        BudgetDAO bdao = new BudgetDAO();

        ArrayList<Budget> list = bdao.getAllBudgets();

        for (Budget budget : list) {

            System.out.println("Budget ID: " + budget.getBudgetID());
            System.out.println("Category ID: " + budget.getCategoryID());
            System.out.println("Monthly Limit: " + budget.getMonthlyLimit());
            System.out.println("Month: " + budget.getBudgetMonth());
            System.out.println("Year: " + budget.getBudgetYear());

            System.out.println("--------------------");
        }
    }
}
