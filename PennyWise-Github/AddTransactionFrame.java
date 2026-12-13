import javax.swing.*;
import java.awt.*;
import java.sql.Date;
import java.util.ArrayList;

public class AddTransactionFrame extends JFrame {

    private TransactionFrame parent;

    private JTextField amountField;
    private JTextField descriptionField;
    private JTextField dateField;

    private JComboBox<Category> categoryBox;
    private JComboBox<String> typeBox;

    public AddTransactionFrame(TransactionFrame parent) {

        this.parent = parent;

        setTitle("Add Transaction");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(parent);

        JPanel panel = new JPanel(new GridLayout(6, 2, 10, 10));

        // AMOUNT
        panel.add(new JLabel("Amount:"));
        amountField = new JTextField();
        panel.add(amountField);

        // CATEGORY DROPDOWN
        panel.add(new JLabel("Category:"));

        categoryBox = new JComboBox<>();

        CategoryDAO cdao = new CategoryDAO();

        ArrayList<Category> categories = cdao.getAllCategories();

        for (Category cat : categories) {
            categoryBox.addItem(cat);
        }

        panel.add(categoryBox);

        // TRANSACTION TYPE
        panel.add(new JLabel("Type:"));

        typeBox = new JComboBox<>(
            new String[]{"Income", "Expense"}
        );

        panel.add(typeBox);

        // DESCRIPTION
        panel.add(new JLabel("Description:"));

        descriptionField = new JTextField();
        panel.add(descriptionField);

        // DATE
        panel.add(new JLabel("Date (YYYY-MM-DD):"));

        dateField = new JTextField();
        panel.add(dateField);

        // SAVE BUTTON
        JButton saveButton = new JButton("Save Transaction");

        panel.add(saveButton);

        saveButton.addActionListener(e -> saveTransaction());

        add(panel);

        setVisible(true);
    }

    // SAVE TRANSACTION
    private void saveTransaction() {

        try {

            double amount = Double.parseDouble(
                amountField.getText()
            );

            Category selectedCategory =
                (Category) categoryBox.getSelectedItem();

            if (selectedCategory == null) {
                JOptionPane.showMessageDialog(
                    this, "Please add a category first."
                );
                return;
            }

            int categoryID = selectedCategory.getCategoryID();

            String type = typeBox.getSelectedItem().toString();

            String description = descriptionField.getText();

            Date date = Date.valueOf(dateField.getText());

            if (amount <= 0) {
                JOptionPane.showMessageDialog(
                    this, "Amount must be greater than zero."
                );
                return;
            }

            Transaction trans = new Transaction(
                categoryID,
                type,
                amount,
                description,
                date
            );

            TransactionDAO tdao = new TransactionDAO();

            if (tdao.addTransaction(trans)) {

                JOptionPane.showMessageDialog(
                    this, "Transaction added successfully!"
                );

                parent.refreshTable();

                dispose();

            } else {

                JOptionPane.showMessageDialog(
                    this, "Failed to add transaction."
                );
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                this, "Please enter a valid amount."
            );

        } catch (IllegalArgumentException e) {

            JOptionPane.showMessageDialog(
                this, "Please enter the date as YYYY-MM-DD."
            );
        }
    }
}
