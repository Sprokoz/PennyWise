public class TestCategory {

    public static void main(String[] args) {

        CategoryDAO cdao = new CategoryDAO();

        Category cat = new Category(
            "Transportation",
            "Expense"
        );

        if (cdao.addCategory(cat)) {
            System.out.println("Category added successfully!");
        } else {
            System.out.println("Failed to add category.");
        }
    }
}
