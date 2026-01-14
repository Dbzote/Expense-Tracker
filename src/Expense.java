public class Expense {
    private double amount;
    private String category;
    private String description;
    private String date;
    private double amountPaid;
    public Expense(double amount, String category, String description, String date) {
        this.amount=amount;
        this.category=category;
        this.description=description;
        this.date=date;
        amountPaid=0;
    }
    public double getAmount(){
        return amount;
    }
    /*
    public String getDate(){
        return date;
    }
    public String getCategory(){
        return category;
    }
    public String getDescription(){
        return description;
    }*/
    public double getAmountPaid(){
        return amountPaid;
    }
    public boolean pay(double pay){
        amountPaid+=pay;
        if (amountPaid>=amount){
            System.out.println("Expense fully paid for");
            return true;
        }
        return false;
    }
    public String getExpense(){
        return String.format("%s $%.2f (%s): %s\n", category, amount, date, description);
    }
}
