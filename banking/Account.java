package banking;

import java.util.ArrayList;
import java.util.List;

public class Account{


  private static int nextId = 1000;

  private final String accountId;
  private final String ownerName;
  private double balance;
  private final List< Transaction > transactions;



public Account(String ownerName, double initialDeposit){

  if( initialDeposit < 0 ){
    throw new IllegalArgumentException(" Initial deposit cannot be negative. ");

  }

  this.accountId = "ACC-" + (++nextId);
  this.ownerName = ownerName;
  this.balance = initialDeposit;
  this.transactions = new ArrayList<>();

  if (initialDeposit > 0 ){
    transactions.add( new Transaction("OPEN", initialDeposit , balance));

  }
}

public void deposit(double amount ){
  
  if (amount <= 0 ) {
     System.out.println(" [!] Deposit amount must be positive. ");
     return;
    
  }

  balance += amount;
  transactions.add( new Transaction("Deposit", amount, balance));
  System.out.printf(" [+] Deposited KES %.2f →  New balance: KES %.2f%n", amount,balance);

}

public void deposit(double amount, String description){

  if (amount <= 0 ) {
    System.out.println(" [!] Deposit amount must be positive.");
    return;

  }

  balance += amount;
  transactions.add( new Transaction("Deposit:" + description.toUpperCase(), amount, balance));
  System.out.printf(" [+] Deposited KES %.2f (%s) → New balance: KES %.2f%n",
      amount, description,balance);
}
public boolean withdraw( double amount){

  if (amount <= 0) {
    System.out.println( " [!] withdraw amount must be positive. ");
    return false;
  }

 if (amount > balance ) {
  
   System.out.printf(" [!] Insufficient funds. Balance: KES %.2f, Requested: %.2f%n",
       balance, amount);
   return false;
 }
 balance -= amount;
 transactions.add( new Transaction("WITHDRAWAL", amount, balance ));
 System.out.printf(" [-] Withdrew KES %.2f → New balance: KES %.2f%n", amount, balance);
   return true;

}
 
public void printHistory(){

  System.out.println("\n ===Transaction History: " + accountId + "(" + ownerName +") ===");

if ( transactions.isEmpty()){
  System.out.println( " No transactions yet.");
    return;
}

for(Transaction t : transactions){
   System.out.println( " " + t);

}
 System.out.printf(" Current balance: KES %.2f%n", balance);
 System.out.println(" " + "=".repeat(60));

}

public String getAccountId() { return accountId; }
public String getOwnerName() { return ownerName; }
public double getBalance() { return balance;     }

protected void setBalance(double balance ){ this.balance = balance; }
protected List<Transaction> getTransactions() { return transactions; }


@Override 

public String toString(){

  return String.format("%s %-20s KES %10.2f", accountId, ownerName, balance );

}
}
