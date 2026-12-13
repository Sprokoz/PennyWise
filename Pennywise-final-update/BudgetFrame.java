
import java.util.Calendar;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import javax.swing.table.TableCellRenderer;

public class BudgetFrame extends JFrame {

    private JTable table;
    private DefaultTableModel model;

    public BudgetFrame() {

        setTitle("PennyWise - Budgets");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());

        // TITLE
        JLabel title = new JLabel("Monthly Budgets");
        title.setFont(new Font("Arial", Font.BOLD, 26));

        JPanel topPanel = new JPanel();
        topPanel.add(title);

        // TABLE
        String[] columns = {
            "Budget ID", "Category", "Monthly Limit",
            "Spent", "Remaining", "Used (%)", "Month", "Year"
        };

        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);

        table.getColumnModel().getColumn(5).setCellRenderer(
            new ProgressRenderer()
        );

        JScrollPane scrollPane = new JScrollPane(table);

        // BUTTONS
        JButton refreshButton = new JButton("Refresh");
        JButton addButton = new JButton("Add Budget");
        JButton editButton = new JButton("Edit Budget");
        JButton deleteButton = new JButton("Delete Budget");

        addButton.addActionListener(e -> {
            new AddBudgetFrame(this);
        });

        editButton.addActionListener(e -> {

            int selectedRow = table.getSelectedRow();

            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(
                    this, "Please select a budget first."
                );
                return;
            }

            int budgetID = (int) model.getValueAt(selectedRow, 0);

            BudgetDAO bdao = new BudgetDAO();
            ArrayList<Budget> list = bdao.getAllBudgets();

            for (Budget budget : list) {
                if (budget.getBudgetID() == budgetID) {
                    new EditBudgetFrame(this, budget);
                    break;
                }
            }
        });

        deleteButton.addActionListener(e -> {

            int selectedRow = table.getSelectedRow();

            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(
                    this, "Please select a budget first."
                );
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this budget?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {

                int budgetID = (int) model.getValueAt(selectedRow, 0);

                BudgetDAO bdao = new BudgetDAO();

                if (bdao.deleteBudget(budgetID)) {

                    JOptionPane.showMessageDialog(
                        this, "Budget deleted successfully!"
                    );

                    loadBudgets();

                } else {

                    JOptionPane.showMessageDialog(
                        this, "Failed to delete budget."
                    );
                }
            }
        });

        refreshButton.addActionListener(e -> loadBudgets());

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

        loadBudgets();

        setVisible(true);
    }

    // REUSABLE BUDGET DATA
    public static DefaultTableModel getBudgetData(
            boolean currentMonthOnly) {

        String[] columns = {
            "Budget ID", "Category", "Monthly Limit",
            "Spent", "Remaining", "Used (%)", "Month", "Year"
        };

        DefaultTableModel data =
            new DefaultTableModel(columns, 0);

        BudgetDAO bdao = new BudgetDAO();
        CategoryDAO cdao = new CategoryDAO();
        TransactionDAO tdao = new TransactionDAO();

        ArrayList<Budget> budgets = bdao.getAllBudgets();
        ArrayList<Category> categories = cdao.getAllCategories();
        ArrayList<Transaction> transactions =
            tdao.getAllTransactions();

        Calendar today = Calendar.getInstance();

        int currentMonth = today.get(Calendar.MONTH) + 1;
        int currentYear = today.get(Calendar.YEAR);

        for (Budget budget : budgets) {

            if (currentMonthOnly &&
                (budget.getBudgetMonth() != currentMonth ||
                 budget.getBudgetYear() != currentYear)) {
                continue;
            }

            String categoryName = "Unknown";

            for (Category cat : categories) {
                if (cat.getCategoryID() == budget.getCategoryID()) {
                    categoryName = cat.getCategoryName();
                    break;
                }
            }

            double spent = 0;

            for (Transaction trans : transactions) {

                Calendar calendar = Calendar.getInstance();
                calendar.setTime(trans.getTransDate());

                int transactionMonth =
                    calendar.get(Calendar.MONTH) + 1;

                int transactionYear =
                    calendar.get(Calendar.YEAR);

                if (trans.getCategoryID() == budget.getCategoryID()
                    && transactionMonth == budget.getBudgetMonth()
                    && transactionYear == budget.getBudgetYear()
                    && trans.getTransType().equalsIgnoreCase("Expense")) {

                    spent += trans.getAmount();
                }
            }

            double limit = budget.getMonthlyLimit();
            double remaining = limit - spent;

            double usage = 0;

            if (limit > 0) {
                usage = (spent / limit) * 100;
            }

            data.addRow(new Object[] {
                budget.getBudgetID(),
                categoryName,
                limit,
                spent,
                remaining,
                (int) Math.round(usage),
                budget.getBudgetMonth(),
                budget.getBudgetYear()
            });
        }

        return data;
    }

    // LOAD BUDGETS
    private void loadBudgets() {

        DefaultTableModel data = getBudgetData(false);

        model.setRowCount(0);

        for (int i = 0; i < data.getRowCount(); i++) {
            Object[] row = new Object[data.getColumnCount()];

            for (int j = 0; j < data.getColumnCount(); j++) {
                row[j] = data.getValueAt(i, j);
            }

            model.addRow(row);
        }
    }

    public void refreshTable() {
        loadBudgets();
    }

    // REUSABLE COLORED PROGRESS BAR
    public static class ProgressRenderer extends JProgressBar
            implements TableCellRenderer {

        public ProgressRenderer() {
            super(0, 100);
            setStringPainted(true);
            setBackground(new Color(220, 220, 220));
        }

        public Component getTableCellRendererComponent(
                JTable table, Object value,
                boolean isSelected, boolean hasFocus,
                int row, int column) {

            int usage = ((Number) value).intValue();

            setValue(Math.min(usage, 100));
            setString(usage + "%");

            if (usage < 50) {
                setForeground(new Color(34, 197, 94));
            } else if (usage < 80) {
                setForeground(new Color(245, 158, 11));
            } else {
                setForeground(new Color(239, 68, 68));
            }

            return this;
        }
    }
}
