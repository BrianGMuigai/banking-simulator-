package banking;

public class SavingAccount extends Account {

  private  final double interestRate;
  private static final double MINIMUM_BALANCE = 500.00;

  public SavingAccount( String ownerName, double initialDeposit, double interestRate){

    super(ownerName, initialDeposit);
    if (interestRate < 0 ) {
      throw new ILLegalArgumentException("Interest rate cannot be negative.");

    }
    this.interestRate = interestRate;

  }


@Override
public boolean withdraw(double amount ){
  if (getBalance() - amount < MINIMUM_BALANCE) {
    System.err.printf(
        "  [!] Savings accounts require a minimum balance of %.2f.%n" + 
        "       Max you can withdraw: KES %.2f%n",
         MINIMUM_BALANCE,getBalance() - MINIMUM_BALANCE
        );
    return false;
  }

  return super.withdraw(amount);
}

 public void applyInterest(){

   double interest = getBalance() * interestRate;
   setBalance(getBalance() * interest);
   getTransactions().add(
          newTransaction("INTERESR", interest, getBalance())
       );
   System.out.printf(  [%%] Interest applied: KES %.2f (%.1f%%) → New blance: KES %.2f%n,
       interest, interestRate * 100, getBalance());

 }

@Override 
public String toString() {
  return "[SAVINGS ]" + super.toString() +
    String.format( " Rate: %.1f%%, interestRate * 100  ");
}

}
