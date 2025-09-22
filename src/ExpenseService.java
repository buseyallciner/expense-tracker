import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ExpenseService {
    private List<ExpenseTracker> expenses=new ArrayList<>();
    private int nextId=1;

    public ExpenseTracker add(String description,ExpenseTracker.Category category,BigDecimal amount,LocalDate date){
        ExpenseTracker expense=new ExpenseTracker(description,category,amount,date);
        expense.setId(nextId++);
        expenses.add(expense);
        return expense;
    }

    public List<ExpenseTracker> listAll(){
        return expenses;
    }

    public List<ExpenseTracker> filterByCategory(ExpenseTracker.Category category){
        List<ExpenseTracker> result=new ArrayList<>();
        for(ExpenseTracker e:expenses){
            if(e.getCategory()==category){
                result.add(e);
            }
        }
        return result;
    }

    public boolean deleteById(int id){
        var it=expenses.iterator();
        while(it.hasNext()){
            ExpenseTracker e=it.next();
            if(e.getId()==id){
                it.remove();
                return true;
            }
        }
        return false;
    }

    public BigDecimal totalAmount(){
        BigDecimal total=BigDecimal.ZERO;
        for(ExpenseTracker e:expenses){
            total=total.add(e.getAmount());
        }
        return total;
    }
}
