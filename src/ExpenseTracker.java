import java.math.BigDecimal;
import java.time.LocalDate;

public class ExpenseTracker {
    private int id;
    private String description;
    private Category category;
    private BigDecimal amount;
    private LocalDate date;

    public enum Category{
        FOOD,
        TRANSPORT,
        BILLS,
        SHOPPING,
        ENTERTAINMENT,
        OTHER
    }

    public ExpenseTracker(String description,Category category,BigDecimal amount,LocalDate date){
        if(description==null||description.isBlank()){
            throw new IllegalArgumentException("Description cannot be empty");
        }
        if(amount==null||amount.compareTo(BigDecimal.ZERO)<=0){
            throw new IllegalArgumentException("Amount must be positive");
        }
        if(date==null){
            throw new IllegalArgumentException("Date cannot be null");
        }
        this.description=description;
        this.category=category;
        this.amount=amount;
        this.date=date;
    }

    public void setId(int id){
        this.id=id;
    }

    public int getId(){
        return id;
    }

    public String getDescription(){
        return description;
    }

    public Category getCategory(){
        return category;
    }

    public BigDecimal getAmount(){
        return amount;
    }

    public LocalDate getDate(){
        return date;
    }

    @Override
    public String toString(){
        return String.format("[%d] %s | %s | %s | %s",id,date,category,description,amount);
    }
}

