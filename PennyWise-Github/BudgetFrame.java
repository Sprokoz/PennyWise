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
        "Budget ID",
        "Category",
        "Monthly Limit",
         "Spent",
        "Remaining",
        "Used (%)",
        "Month",
        "Year"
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

        // ADD BUDGET
        addButton.addActionListener(e -> {
            new AddBudgetFrame(this);
        });

        // EDIT BUDGET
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

        // DELETE BUDGET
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

        // REFRESH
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

    // LOAD BUDGETS FROM DATABASE
    
private void loadBudgets() {

    model.setRowCount(0);

    BudgetDAO bdao = new BudgetDAO();
    CategoryDAO cdao = new CategoryDAO();
    TransactionDAO tdao = new TransactionDAO();

    ArrayList<Budget> budgets = bdao.getAllBudgets();
    ArrayList<Category> categories = cdao.getAllCategories();
    ArrayList<Transaction> transactions =
        tdao.getAllTransactions();

    for (Budget budget : budgets) {

        String categoryName = "Unknown";

        // FIND CATEGORY NAME
        for (Category cat : categories) {

            if (cat.getCategoryID() == budget.getCategoryID()) {
                categoryName = cat.getCategoryName();
                break;
            }
        }

        double spent = 0;

        // CHECK ALL TRANSACTIONS
        for (Transaction trans : transactions) {

            Calendar calendar = Calendar.getInstance();
            calendar.setTime(trans.getTransDate());

            int transactionMonth =
                calendar.get(Calendar.MONTH) + 1;

            int transactionYear =
                calendar.get(Calendar.YEAR);

            // MATCH CATEGORY, MONTH, YEAR AND TYPE
            if (trans.getCategoryID() == budget.getCategoryID()
                && transactionMonth == budget.getBudgetMonth()
                && transactionYear == budget.getBudgetYear()
                && trans.getTransType().equalsIgnoreCase("Expense")) {

                spent += trans.getAmount();
            }
        }

        double remaining = budget.getMonthlyLimit() - spent;
        double usage = 0;

        if (budget.getMonthlyLimit() > 0) {
        usage = (spent / budget.getMonthlyLimit()) * 100;
        }

    Object[] row = {
    budget.getBudgetID(),
    categoryName,
    budget.getMonthlyLimit(),
    spent,
    remaining,
    (int) Math.round(usage),
    budget.getBudgetMonth(),
    budget.getBudgetYear()
}; 

        model.addRow(row);
    }
}


    // REFRESH TABLE
    public void refreshTable() {
        loadBudgets();
    }
    
    
// COLORED PROGRESS BAR
class ProgressRenderer extends JProgressBar
        implements TableCellRenderer {

    public ProgressRenderer() {
        super(0, 100);
        setStringPainted(true);

        setForeground(new Color(34, 197, 94));
        setBackground(new Color(220, 220, 220));
    }

    public Component getTableCellRendererComponent(
            JTable table, Object value,
            boolean isSelected, boolean hasFocus,
            int row, int column) {

        int usage = (int) value;

        setValue(Math.min(usage, 100));
        setString(usage + "%");

        // CHANGE COLOR BASED ON BUDGET USAGE
        if (usage < 50) {
            setForeground(new Color(34, 197, 94)); // GREEN
        }
        else if (usage < 80) {
            setForeground(new Color(245, 158, 11)); // ORANGE
        }
        else {
            setForeground(new Color(239, 68, 68)); // RED
        }

        return this;
    }
}


}
