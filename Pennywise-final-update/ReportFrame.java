import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Calendar;

public class ReportFrame extends JFrame {

    private JTextField monthField;
    private JTextField yearField;

    private JLabel incomeLabel;
    private JLabel expenseLabel;
    private JLabel balanceLabel;

    public ReportFrame() {

        setTitle("PennyWise - Reports");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // TITLE
        JLabel title = new JLabel("Monthly Financial Report");
        title.setFont(new Font("Arial", Font.BOLD, 24));

        // MONTH AND YEAR INPUT
        JPanel inputPanel = new JPanel();

        monthField = new JTextField(5);
        yearField = new JTextField(6);

        inputPanel.add(new JLabel("Month (1-12):"));
        inputPanel.add(monthField);

        inputPanel.add(new JLabel("Year:"));
        inputPanel.add(yearField);

        JButton generateButton = new JButton("Generate Report");
        inputPanel.add(generateButton);

        // SUMMARY LABELS
        incomeLabel = new JLabel("Total Income: ₱0.00");
        expenseLabel = new JLabel("Total Expenses: ₱0.00");
        balanceLabel = new JLabel("Balance: ₱0.00");

        incomeLabel.setFont(new Font("Arial", Font.BOLD, 18));
        expenseLabel.setFont(new Font("Arial", Font.BOLD, 18));
        balanceLabel.setFont(new Font("Arial", Font.BOLD, 18));

        JPanel summaryPanel = new JPanel(new GridLayout(3, 1, 10, 10));

        summaryPanel.add(incomeLabel);
        summaryPanel.add(expenseLabel);
        summaryPanel.add(balanceLabel);

        // LAYOUT
        setLayout(new BorderLayout(10, 20));

        add(title, BorderLayout.NORTH);
        add(inputPanel, BorderLayout.CENTER);
        add(summaryPanel, BorderLayout.SOUTH);

        // BUTTON ACTION
        generateButton.addActionListener(e -> generateReport());

        setVisible(true);
    }

    // GENERATE MONTHLY REPORT
    private void generateReport() {

        try {

            int month = Integer.parseInt(monthField.getText());
            int year = Integer.parseInt(yearField.getText());

            if (month < 1 || month > 12 || year < 2000) {
                JOptionPane.showMessageDialog(
                    this, "Please enter a valid month and year."
                );
                return;
            }

            TransactionDAO tdao = new TransactionDAO();

            ArrayList<Transaction> transactions =
                tdao.getAllTransactions();

            double totalIncome = 0;
            double totalExpenses = 0;

            for (Transaction trans : transactions) {

                Calendar calendar = Calendar.getInstance();

                calendar.setTime(trans.getTransDate());

                int transactionMonth =
                    calendar.get(Calendar.MONTH) + 1;

                int transactionYear =
                    calendar.get(Calendar.YEAR);

                if (transactionMonth == month &&
                    transactionYear == year) {

                    if (trans.getTransType().equalsIgnoreCase("Income")) {
                        totalIncome += trans.getAmount();
                    }

                    else if (trans.getTransType().equalsIgnoreCase("Expense")) {
                        totalExpenses += trans.getAmount();
                    }
                }
            }

            double balance = totalIncome - totalExpenses;

            incomeLabel.setText(
                "Total Income: " + String.format("₱%,.2f", totalIncome)
            );

            expenseLabel.setText(
                "Total Expenses: " + String.format("₱%,.2f", totalExpenses)
            );

            balanceLabel.setText(
                "Balance: " + String.format("₱%,.2f", balance)
            );

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                this, "Please enter numbers for the month and year."
            );
        }
    }
}
