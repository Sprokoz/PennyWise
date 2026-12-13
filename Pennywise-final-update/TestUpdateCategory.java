public class TestUpdateCategory {

    public static void main(String[] args) {

        CategoryDAO cdao = new CategoryDAO();

        Category cat = new Category(
            1,
            "Food and Groceries",
            "Expense"
        );

        if (cdao.updateCategory(cat)) {
            System.out.println("Category updated!");
        } else {
            System.out.println("Category not found.");
        }
    }
}