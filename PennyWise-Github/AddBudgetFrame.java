
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class AddBudgetFrame extends JFrame {

    private BudgetFrame parent;

    private JComboBox<Category> categoryBox;
    private JTextField limitField;
    private JTextField monthField;
    private JTextField yearField;

    public AddBudgetFrame(BudgetFrame parent) {

        this.parent = parent;

        setTitle("Add Budget");
        setSize(400, 350);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));

        // CATEGORY
        panel.add(new JLabel("Category:"));

        categoryBox = new JComboBox<>();

        CategoryDAO cdao = new CategoryDAO();
        ArrayList<Category> categories = cdao.getAllCategories();

        for (Category cat : categories) {
            if (cat.getCategoryType().equalsIgnoreCase("Expense")) {
                categoryBox.addItem(cat);
            }
        }

        panel.add(categoryBox);

        // MONTHLY LIMIT
        panel.add(new JLabel("Monthly Limit:"));
        limitField = new JTextField();
        panel.add(limitField);

        // MONTH
        panel.add(new JLabel("Month (1-12):"));
        monthField = new JTextField();
        panel.add(monthField);

        // YEAR
        panel.add(new JLabel("Year:"));
        yearField = new JTextField();
        panel.add(yearField);

        JButton saveButton = new JButton("Save Budget");
        panel.add(saveButton);

        saveButton.addActionListener(e -> saveBudget());

        add(panel);
        setVisible(true);
    }

    private void saveBudget() {

        try {

            Category selectedCategory =
                (Category) categoryBox.getSelectedItem();

            if (selectedCategory == null) {
                JOptionPane.showMessageDialog(
                    this, "Please add an expense category first."
                );
                return;
            }

            double limit = Double.parseDouble(limitField.getText());
            int month = Integer.parseInt(monthField.getText());
            int year = Integer.parseInt(yearField.getText());

            if (limit <= 0) {
                JOptionPane.showMessageDialog(
                    this, "Budget must be greater than zero."
                );
                return;
            }

            if (month < 1 || month > 12) {
                JOptionPane.showMessageDialog(
                    this, "Month must be between 1 and 12."
                );
                return;
            }

            if (year < 2000) {
                JOptionPane.showMessageDialog(
                    this, "Please enter a valid year."
                );
                return;
            }

            Budget budget = new Budget(
                selectedCategory.getCategoryID(),
                limit,
                month,
                year
            );

            BudgetDAO bdao = new BudgetDAO();

            if (bdao.addBudget(budget)) {

                JOptionPane.showMessageDialog(
                    this, "Budget added successfully!"
                );

                parent.refreshTable();
                dispose();

            } else {

                JOptionPane.showMessageDialog(
                    this, "Failed to add budget. It may already exist."
                );
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                this, "Please enter valid numbers."
            );
        }
    }
}
