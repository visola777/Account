class Account {
  private String owner;
  private double balance;

Account(String owner, double balance) {
  this.owner = owner;
  this.balance =  balance;
}
 
void deposit(double amount) {
  balance += amount;
}

Boolean withdraw(double amount) {
  if (amount <= balance) {
    balance -= amount;
    return true;
  }
  return false;
}

double getBalance() {
  return balance;
}

String getOwner() {
  return owner;
  }
}