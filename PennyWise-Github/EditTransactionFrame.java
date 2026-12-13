
import javax.swing.*;
import java.awt.*;
import java.sql.Date;
import java.util.ArrayList;

public class EditTransactionFrame extends JFrame {

    private TransactionFrame parent;
    private Transaction trans;

    private JTextField amountField;
    private JTextField descriptionField;
    private JTextField dateField;

    private JComboBox<Category> categoryBox;
    private JComboBox<String> typeBox;

    public EditTransactionFrame(TransactionFrame parent, Transaction trans) {

        this.parent = parent;
        this.trans = trans;

        setTitle("Edit Transaction");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(6, 2, 10, 10));

        panel.add(new JLabel("Amount:"));
        amountField = new JTextField(String.valueOf(trans.getAmount()));
        panel.add(amountField);

        panel.add(new JLabel("Category:"));

        categoryBox = new JComboBox<>();

        CategoryDAO cdao = new CategoryDAO();
        ArrayList<Category> categories = cdao.getAllCategories();

        for (Category cat : categories) {
            categoryBox.addItem(cat);

            if (cat.getCategoryID() == trans.getCategoryID()) {
                categoryBox.setSelectedItem(cat);
            }
        }

        panel.add(categoryBox);

        panel.add(new JLabel("Type:"));
        typeBox = new JComboBox<>(
            new String[]{"Income", "Expense"}
        );
        typeBox.setSelectedItem(trans.getTransType());
        panel.add(typeBox);

        panel.add(new JLabel("Description:"));
        descriptionField = new JTextField(trans.getDescription());
        panel.add(descriptionField);

        panel.add(new JLabel("Date (YYYY-MM-DD):"));
        dateField = new JTextField(trans.getTransDate().toString());
        panel.add(dateField);

        JButton saveButton = new JButton("Save Changes");
        panel.add(saveButton);

        saveButton.addActionListener(e -> saveChanges());

        add(panel);
        setVisible(true);
    }

    private void saveChanges() {

        try {

            double amount = Double.parseDouble(amountField.getText());

            if (amount <= 0) {
                JOptionPane.showMessageDialog(
                    this, "Amount must be greater than zero."
                );
                return;
            }

            Category selectedCategory =
                (Category) categoryBox.getSelectedItem();

            if (selectedCategory == null) {
                JOptionPane.showMessageDialog(
                    this, "Please select a category."
                );
                return;
            }

            String type = typeBox.getSelectedItem().toString();
            String description = descriptionField.getText();
            Date date = Date.valueOf(dateField.getText());

            Transaction updatedTrans = new Transaction(
                trans.getTransID(),
                selectedCategory.getCategoryID(),
                type,
                amount,
                description,
                date
            );

            TransactionDAO tdao = new TransactionDAO();

            if (tdao.updateTransaction(updatedTrans)) {

                JOptionPane.showMessageDialog(
                    this, "Transaction updated successfully!"
                );

                parent.refreshTable();
                dispose();

            } else {

                JOptionPane.showMessageDialog(
                    this, "Failed to update transaction."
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
