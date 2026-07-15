//Encapsulation Example:

class BankAccount {
   private double balance;
   
//setter with validation
   public void setBalance(double balance) {
       if (balance < 0) {
           throw new IllegalArgumentException(s: "Balance cannot be negative!");
       }
       this.balance = balance;
       System.out.println("Balance updated to: " + this.balance);
    }
    
    public double getBalance() {
       //you can add logging here
       // System.out.println("Balance accessed at: " + new Date());
       return this.balance;
    }
}


//Abstraction:


