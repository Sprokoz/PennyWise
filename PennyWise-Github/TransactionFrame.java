import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class TransactionFrame extends JFrame {

    private JTable table;
    private DefaultTableModel model;

    public TransactionFrame() {

        // WINDOW SETTINGS
        setTitle("PennyWise - Transactions");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // MAIN PANEL
        JPanel mainPanel = new JPanel(new BorderLayout());

        // TITLE
        JLabel title = new JLabel("Transaction Records");
        title.setFont(new Font("Arial", Font.BOLD, 26));

        JPanel topPanel = new JPanel();
        topPanel.add(title);

        // TABLE COLUMNS
        String[] columns = {
            "ID", "Category", "Type",
            "Amount", "Description", "Date"
        };

        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);

        // BUTTONS
        JButton refreshButton = new JButton("Refresh");
        JButton addButton = new JButton("Add Transaction");
        JButton deleteButton = new JButton("Delete Transaction");
        JButton editButton = new JButton("Edit Transaction");

        // REFRESH BUTTON
        refreshButton.addActionListener(e -> {
            loadTransactions();
        });

        // ADD TRANSACTION BUTTON
        addButton.addActionListener(e -> {
            new AddTransactionFrame(this);
        });

        // DELETE TRANSACTION BUTTON
        deleteButton.addActionListener(e -> {

            int selectedRow = table.getSelectedRow();

            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(
                    this, "Please select a transaction first."
                );
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this transaction?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {

                int transID = (int) model.getValueAt(selectedRow, 0);

                TransactionDAO tdao = new TransactionDAO();

                if (tdao.deleteTransaction(transID)) {

                    JOptionPane.showMessageDialog(
                        this, "Transaction deleted successfully!"
                    );

                    loadTransactions();

                } else {

                    JOptionPane.showMessageDialog(
                        this, "Failed to delete transaction."
                    );
                }
            }
        });

        // EDIT TRANSACTION BUTTON
        editButton.addActionListener(e -> {

            int selectedRow = table.getSelectedRow();

            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(
                    this, "Please select a transaction first."
                );
                return;
            }

            int transID = (int) model.getValueAt(selectedRow, 0);

            TransactionDAO tdao = new TransactionDAO();

            ArrayList<Transaction> list =
                tdao.getAllTransactions();

            for (Transaction trans : list) {

                if (trans.getTransID() == transID) {
                    new EditTransactionFrame(this, trans);
                    break;
                }
            }
        });

        // BOTTOM PANEL
        JPanel bottomPanel = new JPanel();
        bottomPanel.add(addButton);
        bottomPanel.add(editButton);
        bottomPanel.add(deleteButton);
        bottomPanel.add(refreshButton);

        // ADD COMPONENTS
        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);

        // LOAD TRANSACTIONS
        loadTransactions();

        setVisible(true);
    }

    // LOAD TRANSACTIONS FROM DATABASE
    private void loadTransactions() {

        model.setRowCount(0);

        TransactionDAO tdao = new TransactionDAO();
        CategoryDAO cdao = new CategoryDAO();

        ArrayList<Transaction> transactions =
            tdao.getAllTransactions();

        ArrayList<Category> categories =
            cdao.getAllCategories();

        for (Transaction trans : transactions) {

            String categoryName = "Unknown";

            for (Category cat : categories) {

                if (cat.getCategoryID() == trans.getCategoryID()) {

                    categoryName = cat.getCategoryName();
                    break;
                }
            }

            Object[] row = {
                trans.getTransID(),
                categoryName,
                trans.getTransType(),
                trans.getAmount(),
                trans.getDescription(),
                trans.getTransDate()
            };

            model.addRow(row);
        }
    }

    // REFRESH TABLE FROM OTHER WINDOWS
    public void refreshTable() {
        loadTransactions();
    }
}
