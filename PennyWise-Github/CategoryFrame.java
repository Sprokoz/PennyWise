import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class CategoryFrame extends JFrame {

    private JTable table;
    private DefaultTableModel model;

    public CategoryFrame() {

        setTitle("PennyWise - Categories");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // TABLE
        model = new DefaultTableModel(
            new String[]{"Category ID", "Category Name", "Type"}, 0
        );

        table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);

        // BUTTONS
        JButton addButton = new JButton("Add Category");
        JButton editButton = new JButton("Edit Category");
        JButton deleteButton = new JButton("Delete Category");
        JButton refreshButton = new JButton("Refresh");

        JPanel buttonPanel = new JPanel();

        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(refreshButton);

        // BUTTON ACTIONS
        addButton.addActionListener(e -> addCategory());

        editButton.addActionListener(e -> editCategory());

        deleteButton.addActionListener(e -> deleteCategory());

        refreshButton.addActionListener(e -> loadCategories());

        // LAYOUT
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        loadCategories();

        setVisible(true);
    }

    // LOAD CATEGORIES
    private void loadCategories() {

        model.setRowCount(0);

        CategoryDAO cdao = new CategoryDAO();

        ArrayList<Category> categories =
            cdao.getAllCategories();

        for (Category cat : categories) {

            model.addRow(new Object[]{
                cat.getCategoryID(),
                cat.getCategoryName(),
                cat.getCategoryType()
            });
        }
    }

    // ADD CATEGORY
    private void addCategory() {

        String name = JOptionPane.showInputDialog(
            this, "Enter category name:"
        );

        if (name == null || name.trim().isEmpty()) {
            return;
        }

        String[] types = {"Income", "Expense"};

        String type = (String) JOptionPane.showInputDialog(
            this,
            "Select category type:",
            "Category Type",
            JOptionPane.QUESTION_MESSAGE,
            null,
            types,
            types[1]
        );

        if (type == null) {
            return;
        }

        Category cat = new Category(name.trim(), type);

        CategoryDAO cdao = new CategoryDAO();
        cdao.addCategory(cat);

        loadCategories();

        JOptionPane.showMessageDialog(this, "Category added!");
    }

    // EDIT CATEGORY
    private void editCategory() {

        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(
                this, "Please select a category first."
            );
            return;
        }

        int id = (int) model.getValueAt(row, 0);

        String oldName = (String) model.getValueAt(row, 1);

        String oldType = (String) model.getValueAt(row, 2);

        String name = JOptionPane.showInputDialog(
            this, "Edit category name:", oldName
        );

        if (name == null || name.trim().isEmpty()) {
            return;
        }

        String[] types = {"Income", "Expense"};

        String type = (String) JOptionPane.showInputDialog(
            this,
            "Select category type:",
            "Category Type",
            JOptionPane.QUESTION_MESSAGE,
            null,
            types,
            oldType
        );

        if (type == null) {
            return;
        }

        Category cat = new Category(id, name.trim(), type);

        CategoryDAO cdao = new CategoryDAO();
        cdao.updateCategory(cat);

        loadCategories();

        JOptionPane.showMessageDialog(this, "Category updated!");
    }

    // DELETE CATEGORY
    private void deleteCategory() {

        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(
                this, "Please select a category first."
            );
            return;
        }

        int id = (int) model.getValueAt(row, 0);

        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete this category?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {

            CategoryDAO cdao = new CategoryDAO();
            cdao.deleteCategory(id);

            loadCategories();

            JOptionPane.showMessageDialog(
                this, "Delete operation completed."
            );
        }
    }
}
