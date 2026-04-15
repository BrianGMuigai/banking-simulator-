package banking;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class BankingApp{

  private final Map<String, Account> accounts = new HashMap<>();
  private Scanner scanner = new Scanner(System.in);

  public static void main(String[] args ){
    new BankingApp().run();

  }

  private void run(){

      System.out.println("╔══════════════════════════════════╗");
      System.out.println("║      Java Banking Simulator      ║");
      System.out.println("╚══════════════════════════════════╝");

      seedAccounts();

      int choice;
    
      do {
         printMenu();
         choice = readInt("Choose option: ");

         switch (choice) {
           
           case 1 -> createAccount();
           case 2 -> deposit();
           case 3 -> withdraw();
           case 4 -> checkBalance();
           case 5 -> viewHistory();
           case 6 -> listAccounts();
           case 7 -> applyInterest();
           case 0 -> System.out.println("\n Goodbye! Thank you for banking with us ");
           default -> System.out.println("  [!] Invalid option. Try again");    
         }

      }
      while (choice != 0 );
  } 
  
  private void createAccount(){
    
    System.out.println("\n  ---Create Account ---");
    System.out.print("  Account type (1) Checking  (2) Savings -> ");
    int type = readInt("");

    System.out.print("  Owner name: ");
    scanner.nextLine();
    String name = scanner.nextLine().trim();

    double opening = readDouble(" Opening deposit (KES): ");

    Account account;
    
    if (type == 2) {
    
      double rate = readDouble("  Annual interest rate  ( e.g. 0.05 for 5%% ): "); 
      account = new SavingsAccount(name, opening, rate);
      System.out.println("  [✓] Savings account created:  " + account.getAccountId());

    } 
    else {
      account = new Account( name, opening);
      System.out.println( " [✓] Checking account created: " + account.getAccountId());

    }
    accounts.put( account.getAccountId(), account);

  }

  private void deposit(){
    
    Account acc = findAccount();
    if( acc == null ) return;

  
    System.out.print("  Add description? (y/n): ");
    String yn = scanner.nextLine().trim().toLowerCase();

    if( yn.equals("y")){

      System.out.print("  Description  (e.g. Salary): ");
      String desc = scanner.nextLine().trim();
      double amount = readDouble(" Amount (KES): ");

     acc.deposit( amount, desc);
    
    }else{
      double amount = readDouble(" Amount (KES): ");
      acc.deposit(amount);
    }
  }

  private void withdraw(){

    Account acc =  findAccount();
    if ( acc == null) return;
    double amount = readDouble("  Amount (KES): ");
    acc.withdraw(amount);
  }

  private void checkBalance(){
    
    Account acc = findAccount();
    if( acc == null) return;
    System.out.printf(" %n Balance for %s: KES %.2f%n",
          acc.getOwnerName(), acc.getBalance());
  }

  private void viewHistory(){

    Account acc = findAccount();
    if( acc == null) return;
    acc.printHistory();

  }

  private void listAccounts(){

    System.out.println("\n  ---All Accounts ---");
    if (accounts.isEmpty()){
      System.out.println(" No accounts found. ");
      return;

    }

    for (Map.Entry<String, Account> entry : accounts.entrySet()){
      System.out.println(" " + entry.getValue());
    }
  }

  private void applyInterest(){

    Account acc = findAccount();
    if( acc == null) return;

    if( acc instanceof SavingsAccount sa ){
    
      sa.applyInterest();
    
    } else{

      System.out.println("  [!] Interest only applies to savings accounts.");

    }
  
  }
  

  //---------------------------------------------------------------------------------
private Account findAccount(){

  System.out.print("\n Account ID  (e.g. ACC-1001): ");
  String id = scanner.nextLine().trim().toUpperCase();

  Account acc = accounts.get(id);
  
  if ( acc == null){
    
    System.out.println(" [!] Account not found: " + id );

  }

  return acc;
}

private int readInt(String prompt ){

  while(true){

    System.out.print(prompt);
    try{
      
      return Integer.parseInt(scanner.nextLine().trim());

    } catch( NumberFormatException e ){
      System.out.println("  [!] Please enter a whole number.");

    } 
  }
}

private double readDouble(String prompt){

 while( true ){
   System.out.print(prompt);
   try{
     return Double.parseDouble(scanner.nextLine().trim());

   }catch(NumberFormatException e){
   System.out.println(" [!] Please enter a valid number.");

 }
}
}


private void printMenu(){
  System.out.println("""

  ┌─────────────────────────────┐

  │  1. Create account          │
  │  2. Deposit                 │
  │  3. Withdraw                │
  │  4. Check balance           │
  │  5. Transaction history     │
  │  6. List all accounts       │
  │  7. Apply interest          │
  │  0. Exit                    │
  
  └─────────────────────────────┘""");

}

private void seedAccounts() {

     Account alice = new Account("Alice Kamau", 5000.00);
     SavingsAccount bob = new SavingsAccount("Bob Otieno", 10000.00, 0.05);
     alice.deposit(2500.00, "Salary");
     alice.withdraw(800.00);
     bob.deposit(3000.00);
     accounts.put(alice.getAccountId(), alice);
     accounts.put(bob.getAccountId(), bob);
    
     System.out.println("  [seed] Two demo accounts created. List them with option 6.\n");
    }

}






