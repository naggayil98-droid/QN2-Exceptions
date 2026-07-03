// BankAccount.java
public class BankAccount {
  private double balance;

  public BankAccount(double initialBalance) {
    this.balance = initialBalance;
  }

  // Part (c) - Method that throws checked exception
  public void withdraw(double amount) throws InsufficientFundsException {
    if (amount > balance) {
      throw new InsufficientFundsException(
          "Insufficient funds. Current balance: " + balance +
              ", Attempted withdrawal: " + amount);
    }
    balance -= amount;
    System.out.println("Successfully withdrew: " + amount +
        " | New balance: " + balance);
  }

  public double getBalance() {
    return balance;
  }
}