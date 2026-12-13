import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Calendar;

public class DashboardFrame extends JFrame {

    private JLabel incomeLabel;
    private JLabel expenseLabel;
    private JLabel balanceLabel;

    private JTable recentTable;
    private DefaultTableModel recentModel;
    private JPanel budgetAlertPanel;

    public DashboardFrame() {

        setTitle("PennyWise - Dashboard");
        setSize(900, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());

        // TITLE
        JLabel title = new JLabel("PennyWise Dashboard");
        title.setFont(new Font("Arial", Font.BOLD, 28));

        JPanel topPanel = new JPanel();
        topPanel.add(title);

        // FINANCIAL SUMMARY
        JPanel summaryPanel = new JPanel(
            new GridLayout(1, 3, 15, 15)
        );

        incomeLabel = new JLabel("₱0.00");
        expenseLabel = new JLabel("₱0.00");
        balanceLabel = new JLabel("₱0.00");

        incomeLabel.setFont(new Font("Arial", Font.BOLD, 22));
        expenseLabel.setFont(new Font("Arial", Font.BOLD, 22));
        balanceLabel.setFont(new Font("Arial", Font.BOLD, 22));

        JPanel incomePanel = new JPanel(new GridLayout(2, 1));
        incomePanel.add(new JLabel("TOTAL INCOME"));
        incomePanel.add(incomeLabel);

        JPanel expensePanel = new JPanel(new GridLayout(2, 1));
        expensePanel.add(new JLabel("TOTAL EXPENSES"));
        expensePanel.add(expenseLabel);

        JPanel balancePanel = new JPanel(new GridLayout(2, 1));
        balancePanel.add(new JLabel("CURRENT BALANCE"));
        balancePanel.add(balanceLabel);

        summaryPanel.add(incomePanel);
        summaryPanel.add(expensePanel);
        summaryPanel.add(balancePanel);

        // RECENT TRANSACTIONS
        String[] columns = {
            "Category",
            "Type",
            "Amount",
            "Date"
        };

        recentModel = new DefaultTableModel(columns, 0);
        recentTable = new JTable(recentModel);

        recentTable.setRowHeight(28);

        JScrollPane recentScrollPane =
            new JScrollPane(recentTable);

        recentScrollPane.setPreferredSize(
            new Dimension(850, 250)
        );

        JLabel recentTitle = new JLabel("Recent Transactions");
        recentTitle.setFont(new Font("Arial", Font.BOLD, 20));

        JPanel recentPanel = new JPanel(new BorderLayout(5, 10));

        recentPanel.add(recentTitle, BorderLayout.NORTH);
        recentPanel.add(recentScrollPane, BorderLayout.CENTER);

        // BUDGET ALERT PANEL
        budgetAlertPanel = new JPanel();
        budgetAlertPanel.setLayout(
            new BoxLayout(budgetAlertPanel, BoxLayout.Y_AXIS)
        );
        budgetAlertPanel.setBorder(
            BorderFactory.createEmptyBorder(8, 5, 5, 5)
        );
        budgetAlertPanel.setVisible(false);

        recentPanel.add(budgetAlertPanel, BorderLayout.SOUTH);

        // REFRESH BUTTON
        JButton refreshButton = new JButton("Refresh Summary");

        refreshButton.addActionListener(e -> {
            loadSummary();
            loadRecentTransactions();
            loadBudgetAlerts();
        });

        JPanel refreshPanel = new JPanel();
        refreshPanel.add(refreshButton);

        // NAVIGATION BUTTONS
        JPanel buttonPanel = new JPanel();

        JButton dashboardButton = new JButton("Dashboard");
        JButton transactionButton = new JButton("Transactions");
        JButton categoryButton = new JButton("Categories");
        JButton budgetButton = new JButton("Budgets");
        JButton reportButton = new JButton("Reports");

        buttonPanel.add(dashboardButton);
        buttonPanel.add(transactionButton);
        buttonPanel.add(categoryButton);
        buttonPanel.add(budgetButton);
        buttonPanel.add(reportButton);

        // NAVIGATION ACTIONS
        dashboardButton.addActionListener(e -> {
            loadSummary();
            loadRecentTransactions();
        });

        transactionButton.addActionListener(e -> {
            new TransactionFrame();
        });

        categoryButton.addActionListener(e -> {
            new CategoryFrame();
        });

        budgetButton.addActionListener(e -> {
            new BudgetFrame();
        });

        reportButton.addActionListener(e -> {
            new ReportFrame();
        });

        // CENTER PANEL
        JPanel centerPanel = new JPanel(new BorderLayout(10, 20));

        centerPanel.setBorder(
            BorderFactory.createEmptyBorder(25, 20, 25, 20)
        );

        JPanel dashboardContent =
            new JPanel(new BorderLayout(10, 20));

        dashboardContent.add(
            summaryPanel, BorderLayout.NORTH
        );

        dashboardContent.add(
            recentPanel, BorderLayout.CENTER
        );

        centerPanel.add(
            dashboardContent, BorderLayout.CENTER
        );

        centerPanel.add(
            refreshPanel, BorderLayout.SOUTH
        );

        // ADD COMPONENTS
        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

        // AUTOMATIC REFRESH WHEN RETURNING TO DASHBOARD
        addWindowFocusListener(new WindowAdapter() {

            public void windowGainedFocus(WindowEvent e) {

                loadSummary();
                loadRecentTransactions();
                loadBudgetAlerts();
            }
        });

        // INITIAL DATA LOAD
        loadSummary();
        loadRecentTransactions();
        loadBudgetAlerts();

        setVisible(true);
    }

    // CALCULATE FINANCIAL SUMMARY
    private void loadSummary() {

        TransactionDAO tdao = new TransactionDAO();

        ArrayList<Transaction> transactions =
            tdao.getAllTransactions();

        double totalIncome = 0;
        double totalExpenses = 0;

        for (Transaction trans : transactions) {

            if (trans.getTransType().equalsIgnoreCase("Income")) {

                totalIncome += trans.getAmount();

            } else if (trans.getTransType().equalsIgnoreCase("Expense")) {

                totalExpenses += trans.getAmount();
            }
        }

        double balance = totalIncome - totalExpenses;

        incomeLabel.setText(
            String.format("₱%,.2f", totalIncome)
        );

        expenseLabel.setText(
            String.format("₱%,.2f", totalExpenses)
        );

        balanceLabel.setText(
            String.format("₱%,.2f", balance)
        );
    }

    // LOAD RECENT TRANSACTIONS
    private void loadRecentTransactions() {

        recentModel.setRowCount(0);

        TransactionDAO tdao = new TransactionDAO();
        CategoryDAO cdao = new CategoryDAO();

        ArrayList<Transaction> transactions =
            tdao.getAllTransactions();

        ArrayList<Category> categories =
            cdao.getAllCategories();

        // DISPLAY FIVE LATEST INSERTED TRANSACTIONS
        for (int i = transactions.size() - 1;
             i >= 0 && i >= transactions.size() - 5; i--) {

            Transaction trans = transactions.get(i);

            String categoryName = "Unknown";

            for (Category cat : categories) {

                if (cat.getCategoryID() == trans.getCategoryID()) {

                    categoryName = cat.getCategoryName();
                    break;
                }
            }

            recentModel.addRow(new Object[]{
                categoryName,
                trans.getTransType(),
                String.format("₱%,.2f", trans.getAmount()),
                trans.getTransDate()
            });
        }
    }

    // SHOW ALERTS ONLY WHEN A BUDGET REACHES 80%
    private void loadBudgetAlerts() {

        budgetAlertPanel.removeAll();

        BudgetDAO bdao = new BudgetDAO();
        TransactionDAO tdao = new TransactionDAO();
        CategoryDAO cdao = new CategoryDAO();

        ArrayList<Budget> budgets = bdao.getAllBudgets();
        ArrayList<Transaction> transactions = tdao.getAllTransactions();
        ArrayList<Category> categories = cdao.getAllCategories();

        Calendar today = Calendar.getInstance();
        int currentMonth = today.get(Calendar.MONTH) + 1;
        int currentYear = today.get(Calendar.YEAR);

        boolean hasAlert = false;

        for (Budget budget : budgets) {

            // ONLY CHECK BUDGETS FOR THE CURRENT MONTH AND YEAR
            if (budget.getBudgetMonth() != currentMonth
                || budget.getBudgetYear() != currentYear) {
                continue;
            }

            double spent = 0;

            for (Transaction trans : transactions) {

                Calendar transactionDate = Calendar.getInstance();
                transactionDate.setTime(trans.getTransDate());

                int transMonth = transactionDate.get(Calendar.MONTH) + 1;
                int transYear = transactionDate.get(Calendar.YEAR);

                if (trans.getCategoryID() == budget.getCategoryID()
                    && transMonth == currentMonth
                    && transYear == currentYear
                    && trans.getTransType().equalsIgnoreCase("Expense")) {

                    spent += trans.getAmount();
                }
            }

            double limit = budget.getMonthlyLimit();

            if (limit <= 0) {
                continue;
            }

            int percentage = (int) Math.round((spent / limit) * 100);

            if (percentage >= 80) {

                hasAlert = true;
                String categoryName = "Unknown Category";

                for (Category cat : categories) {

                    if (cat.getCategoryID() == budget.getCategoryID()) {
                        categoryName = cat.getCategoryName();
                        break;
                    }
                }

                JLabel alertLabel;

                if (percentage >= 100) {

                    alertLabel = new JLabel(
                        "⚠ " + categoryName +
                        ": Budget exceeded (" + percentage + "%)"
                    );

                    alertLabel.setForeground(Color.RED);

                } else {

                    alertLabel = new JLabel(
                        "⚠ " + categoryName +
                        ": Almost at budget limit (" + percentage + "%)"
                    );

                    alertLabel.setForeground(new Color(220, 130, 0));
                }

                alertLabel.setFont(new Font("Arial", Font.BOLD, 14));
                alertLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

                budgetAlertPanel.add(alertLabel);
            }
        }

        budgetAlertPanel.setVisible(hasAlert);
        budgetAlertPanel.revalidate();
        budgetAlertPanel.repaint();
    }

    // REFRESH DASHBOARD FROM OTHER CLASSES
    public void refreshDashboard() {

        loadSummary();
        loadRecentTransactions();
        loadBudgetAlerts();
    }
}