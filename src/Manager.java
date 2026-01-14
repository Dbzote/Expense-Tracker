import java.util.ArrayList;
import java.util.Scanner;
import java.util.InputMismatchException;
public class Manager {
    private ArrayList<Expense> expenses=new ArrayList<>();
    private String name;
    private int age;
    Scanner scan=new Scanner(System.in);

    public Manager(String name, int age){
        this.name=name;
        this.age=age;
    }

    public void addExpense(double amount, String category, String description, String date){
        Expense e=new Expense(amount, category, description, date);
        expenses.add(e);
    }

    public double calculateTotal(){
        double total=0;
        for (Expense expense:expenses){
            total+=expense.getAmount();
        }
        return total;
    }
    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }

    public void completeExpense(){
        int i=0;
        int option=0;
        while (true) {
            for (Expense expense: expenses){
                i++;
                System.out.println(i+". "+ expense.getAmount());
            }
            try{
                System.out.println("Choose between 1-"+i);
                option=scan.nextInt();
                if (option<1 || option>i){
                    System.out.println("Please enter between 1 and "+i);
                    continue;
                }
                break;
            } catch (InputMismatchException e){
                System.out.println("Please enter a number between 1-"+i);
            } catch (Exception e){
                System.out.println("Something went wrong");
            }
        }
        Expense expense=expenses.get(option-1);
        double pay=0;
        while (true){
            System.out.print("$"+(expense.getAmount()-expense.getAmountPaid())+" How much money will you pay for the expense: ");
            try {
                pay=scan.nextDouble();
                if (pay<0){
                    System.out.println("Not a valid money count");
                    continue;
                }
                break;
            } catch (InputMismatchException e){
                System.out.println("Not a valid money count");
            } catch (Exception e){
                System.out.println("Something went wrong");
            }
        }
        boolean paid=expense.pay(pay);
        if (paid){
            expenses.remove(expense);
        } else {
            System.out.println("Paid $"+expense.getAmountPaid()+" out of $"+expense.getAmount());
        }
    }

    public String toString(){
        String allExpenses="";
        for (Expense expense: expenses){
            allExpenses+=expense.getExpense();
        }
        return name+": "+age+"\n"+allExpenses;
    }
}
