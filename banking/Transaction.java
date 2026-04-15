package banking;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class Transaction {

   private final String type;
   private final double amount;
   private final double balanceAfter;
   private final LocalDateTime timestamp;
 



   public Transaction(String type, double amount, double balanceAfter ){

    this.type = type;
    this.amount = amount;
    this.balanceAfter = balanceAfter;
    this.timestamp = LocalDateTime.now();


   }

   @Override
   public String toString() {
     DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
     return String.format(
         "[%s] %-12s KES %10.2f | Balance: KES %.2f ",
         timestamp.format(fmt), type, amount, balanceAfter
         );
   }

}
