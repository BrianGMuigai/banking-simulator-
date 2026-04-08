package banking;

import java.util.Hashmap;
import java.util.Map;
import java.util.Scanner;

public class BankingApp{

  private final Map<String, Account> accounts = new Hashmap<>();
  private Scanner scanner = new Scanner(System.in);

  publlic static void main(String[] args ){
    new BankingApp().run();

  }

  private void run(){

      System.out.println("╔══════════════════════════════════╗");
      System.out.println("║      Java Banking Simulator      ║");
      System.out.println("╚══════════════════════════════════╝");

      seedAccoounts();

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
    System.out.println("  Account type (1) Checking  (2) Savings -> ");
    int type = readInt("");

    System.out.print("  Owner name: ");
    scanner.nextLine();
    String name = scanner.nextLine.trim();

    double opening = readDouble(" Opening deposit (KES): ");

    Account account;
    if (type == 2) {
      double rate = 
    }
  }
}






