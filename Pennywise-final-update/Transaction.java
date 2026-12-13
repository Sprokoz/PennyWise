import java.sql.Date;

public class Transaction {

    private int transID;
    private int categoryID;
    private String transType;
    private double amount;
    private String description;
    private Date transDate;

    
    public Transaction(int categoryID, String transType,
                       double amount, String description, Date transDate) {

        this.categoryID = categoryID;
        this.transType = transType;
        this.amount = amount;
        this.description = description;
        this.transDate = transDate;
    }

    
    public Transaction(int transID, int categoryID, String transType,
                       double amount, String description, Date transDate) {

        this.transID = transID;
        this.categoryID = categoryID;
        this.transType = transType;
        this.amount = amount;
        this.description = description;
        this.transDate = transDate;
    }

    public int getTransID() {
        return transID;
    }

    public int getCategoryID() {
        return categoryID;
    }

    public String getTransType() {
        return transType;
    }

    public double getAmount() {
        return amount;
    }

    public String getDescription() {
        return description;
    }

    public Date getTransDate() {
        return transDate;
    }
}
