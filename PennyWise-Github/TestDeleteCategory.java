public class TestDeleteCategory {

    public static void main(String[] args) {

        CategoryDAO cdao = new CategoryDAO();

        if (cdao.deleteCategory(3)) {
            System.out.println("Category deleted!");
        } else {
            System.out.println("Category not found or cannot be deleted.");
        }
    }
}
