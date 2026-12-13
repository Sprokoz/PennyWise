
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class EditBudgetFrame extends JFrame {

    private BudgetFrame parent;
    private Budget budget;

    private JComboBox<Category> categoryBox;
    private JTextField limitField;
    private JTextField monthField;
    private JTextField yearField;

    public EditBudgetFrame(BudgetFrame parent, Budget budget) {

        this.parent = parent;
        this.budget = budget;

        setTitle("Edit Budget");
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

                if (cat.getCategoryID() == budget.getCategoryID()) {
                    categoryBox.setSelectedItem(cat);
                }
            }
        }

        panel.add(categoryBox);

        // MONTHLY LIMIT
        panel.add(new JLabel("Monthly Limit:"));
        limitField = new JTextField(
            String.valueOf(budget.getMonthlyLimit())
        );
        panel.add(limitField);

        // MONTH
        panel.add(new JLabel("Month (1-12):"));
        monthField = new JTextField(
            String.valueOf(budget.getBudgetMonth())
        );
        panel.add(monthField);

        // YEAR
        panel.add(new JLabel("Year:"));
        yearField = new JTextField(
            String.valueOf(budget.getBudgetYear())
        );
        panel.add(yearField);

        JButton saveButton = new JButton("Save Changes");
        panel.add(saveButton);

        saveButton.addActionListener(e -> saveChanges());

        add(panel);
        setVisible(true);
    }

    private void saveChanges() {

        try {

            Category selectedCategory =
                (Category) categoryBox.getSelectedItem();

            if (selectedCategory == null) {
                JOptionPane.showMessageDialog(
                    this, "Please select an expense category."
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

            Budget updatedBudget = new Budget(
                budget.getBudgetID(),
                selectedCategory.getCategoryID(),
                limit,
                month,
                year
            );

            BudgetDAO bdao = new BudgetDAO();

            if (bdao.updateBudget(updatedBudget)) {

                JOptionPane.showMessageDialog(
                    this, "Budget updated successfully!"
                );

                parent.refreshTable();
                dispose();

            } else {

                JOptionPane.showMessageDialog(
                    this, "Failed to update budget. Check for duplicate budgets."
                );
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                this, "Please enter valid numbers."
            );
        }
    }
}
