import java.util.ArrayList;

public class TestViewCategories {

    public static void main(String[] args) {

        CategoryDAO cdao = new CategoryDAO();

        ArrayList<Category> list = cdao.getAllCategories();

        for (Category cat : list) {

            System.out.println("Category ID: " + cat.getCategoryID());
            System.out.println("Name: " + cat.getCategoryName());
            System.out.println("Type: " + cat.getCategoryType());

            System.out.println("--------------------");
        }
    }
}
