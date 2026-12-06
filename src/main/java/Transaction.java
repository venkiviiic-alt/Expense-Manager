import java.util.Date;
public class Transaction {
    double amount;
    Date date;
    String description;
    String category;
    String type;
    Transaction(double amount,Date date,String description,String category,String type){
        this.amount=amount;
        this.date=date;
        this.description=description;
        this.category=category;
        this.type=type;
    }
    double getAmt(){return amount;}// to sort the array in order of amount
}
