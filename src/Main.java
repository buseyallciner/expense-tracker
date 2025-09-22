import java.math.BigDecimal;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ExpenseService service=new ExpenseService();
        Scanner sc=new Scanner(System.in);

        while(true){
            System.out.println("1) Add expense");
            System.out.println("2) List all expenses");
            System.out.println("3) List by category");
            System.out.println("4) Show total amount");
            System.out.println("5) Delete by ID");
            System.out.println("0) Exit");
            System.out.print("Choice: ");

            String choiceStr=sc.nextLine().trim();
            int choice;
            try{
                choice=Integer.parseInt(choiceStr);
            }catch(Exception e){
                System.out.println("Invalid choice.");
                continue;
            }

            if(choice==0){
                System.out.println("Program ended.");
                break;
            }
            else if(choice==1){
                try{
                    System.out.print("Description: ");
                    String desc=sc.nextLine();

                    System.out.print("Category (FOOD, TRANSPORT, BILLS, SHOPPING, ENTERTAINMENT, OTHER): ");
                    String catStr=sc.nextLine().trim().toUpperCase();
                    ExpenseTracker.Category cat=ExpenseTracker.Category.valueOf(catStr);

                    System.out.print("Amount (use comma or dot): ");
                    String amountStr=sc.nextLine().trim().replace(',','.');
                    BigDecimal amount=new BigDecimal(amountStr);

                    System.out.print("Date (YYYY-MM-DD): ");
                    String dateStr=sc.nextLine().trim();
                    LocalDate date=LocalDate.parse(dateStr);

                    service.add(desc,cat,amount,date);
                    System.out.println("Expense added!");
                }catch(IllegalArgumentException | DateTimeParseException ex){
                    System.out.println("Invalid input: "+ex.getMessage());
                }catch(Exception ex){
                    System.out.println("Unexpected error.");
                }
            }
            else if(choice==2){
                var list=service.listAll();
                if(list.isEmpty()){
                    System.out.println("No expenses found.");
                }else{
                    for(ExpenseTracker e:list){
                        System.out.println(e);
                    }
                }
            }
            else if(choice==3){
                try{
                    System.out.print("Enter category: ");
                    String catStr=sc.nextLine().trim().toUpperCase();
                    ExpenseTracker.Category cat=ExpenseTracker.Category.valueOf(catStr);
                    var list=service.filterByCategory(cat);
                    if(list.isEmpty()){
                        System.out.println("No expenses in this category.");
                    }else{
                        for(ExpenseTracker e:list){
                            System.out.println(e);
                        }
                    }
                }catch(Exception e){
                    System.out.println("Invalid category.");
                }
            }
            else if(choice==4){
                System.out.println("Total: "+service.totalAmount());
            }
            else if(choice==5){
                System.out.print("Enter ID to delete: ");
                String idStr=sc.nextLine().trim();
                try{
                    int id=Integer.parseInt(idStr);
                    boolean ok=service.deleteById(id);
                    System.out.println(ok ? "Deleted." : "Not found.");
                }catch(Exception e){
                    System.out.println("Invalid id.");
                }
            }
            else{
                System.out.println("Invalid choice.");
            }
        }

        sc.close();
    }
}
