import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.ArrayList;
public class Main
{
    public static void main(String[] args)
    {
        Scanner scan=new Scanner(System.in);
        ArrayList<Manager> accounts=new ArrayList<>();
        boolean running=true;
        int option;
        while (running){
            try{
                System.out.println("1. Create new Account");
                System.out.println("2. Enter account");
                System.out.println("3. Delete Account");
                System.out.println("4. Quit");
                option=scan.nextInt();
            } catch (InputMismatchException e){
                System.out.println("Please enter 1-4\n");
                continue;
            } catch (Exception e){
                System.out.println("Something went wrong.\n");
                continue;
            }

            if (option<1 || option>4){
                System.out.println("Please enter between 1 and 4.");
                continue;
            }

            switch (option) {
                case 1 -> {
                    int age = 0;
                    boolean oneRun=true;
                    String name="";
                    while (oneRun){
                        System.out.println("What's your name?");
                        scan.nextLine();
                        name=scan.nextLine();
                        try {
                            System.out.println("What's your age?: ");
                            age=scan.nextInt();
                            oneRun=false;
                        } catch (InputMismatchException e){
                            System.out.println("Please enter your age");
                        } catch (Exception e){
                            System.out.println("Something went severely wrong");
                        }
                    }
                    Manager newAccount=new Manager(name, age);
                    accounts.add(newAccount);
                    System.out.println("Account successfully added. Name: "+name+" Age: "+age);
                }
                case 2 -> {
                    if (accounts.isEmpty()){
                        System.out.println("There are no accounts.");
                    }
                    else {
                        int i=0;
                        boolean twoRun=true;
                        while (twoRun){
                            if (i==1){
                                option=1;
                                break;
                            }
                            for (Manager account: accounts) {
                                i++;
                                System.out.println(i+". "+account.getName());
                            }
                            try{
                                System.out.print("Choose from (1-"+i+"): ");
                                option=scan.nextInt();
                                twoRun=false;
                            } catch (InputMismatchException e){
                                System.out.println("Please enter a number between 1-"+i+"\n");
                            } catch (Exception e){
                                System.out.println("Something went wrong\n");
                            }
                            if (option<1 || option>i){
                                System.out.println("Please enter a number between 1-"+i);
                            }
                        }
                        Manager chosenAccount=accounts.get(option-1);
                        twoRun=true;
                        while (twoRun){
                            try{
                                System.out.println("1. Add Expenses");
                                System.out.println("2. Calculate Total");
                                System.out.println("3. Print Expenses");
                                System.out.println("4. Complete Expense");
                                System.out.println("5. Quit");
                                option=scan.nextInt();
                            } catch (InputMismatchException e){
                                System.out.println("Please enter between 1-5");
                            } catch (Exception e){
                                System.out.println("Something went wrong");
                            }
                            switch (option){
                                case 1 -> {
                                    String category, description, date;
                                    double amount;
                                    while (true){
                                        try{
                                            System.out.print("Enter the amount: ");
                                            amount=scan.nextDouble();
                                            scan.nextLine();
                                            System.out.print("Enter the category: ");
                                            category=scan.nextLine();
                                            System.out.print("Enter the description: ");
                                            description=scan.nextLine();
                                            System.out.print("Enter the date: ");
                                            date=scan.nextLine();
                                            break;
                                        } catch (InputMismatchException e){
                                            System.out.println("Please enter a valid amount");
                                        } catch (Exception e){
                                            System.out.println("Something went wrong");
                                        }
                                    }
                                    chosenAccount.addExpense(amount, category, description, date);
                                }
                                case 2 -> {
                                    System.out.printf("The total is $.2f\n", chosenAccount.calculateTotal());
                                }
                                case 3 -> System.out.println(chosenAccount);
                                case 4 -> chosenAccount.completeExpense();
                                case 5 -> twoRun=false;
                            }
                        }
                    }
                }
                case 3 -> {
                    int i=0;
                    if (accounts.isEmpty()){
                        System.out.println("There are no accounts");
                    } else {
                        while (true){
                            if (accounts.isEmpty()){
                                break;
                            }
                            if (i==1){
                                option=1;
                                break;
                            }
                            for (Manager account: accounts){
                                i++;
                                System.out.println(i+". "+account.getName());
                            }
                            try{
                                System.out.print("Enter an option between 1 and "+i+": ");
                                option=scan.nextInt();
                                if (option<1 || option>i){
                                    System.out.println("Please enter between 1 and "+i);
                                    continue;
                                }
                                break;
                            } catch (InputMismatchException e){
                                System.out.println("Enter a number between 1 and "+i);
                            } catch (Exception e){
                                System.out.println("Something went wrong");
                            }
                        }
                        accounts.remove(accounts.get(i-1));
                        System.out.println("Successfully deleted");
                    }
                }
                case 4 -> running=false;
            }

        }
    }
}