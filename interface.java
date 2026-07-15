//interface 1: Payment Contract
interface Payable {
    void processPayment(double amount);
    String getPaymnentStatus();
    void refundpayment(double amount);
}
//Interface 2: Taxable Contract
interface Taxable {
    double calculateTax();
    void generateTaxInvoice();

}
//Interface 3: Logger Contract
interface Loggable {
    void logActivity(String action);

}

//A class can implement multiple interfaces!
class CreditCardPayment implements Payable, Taxable, Loggable {
    private String cardNumber;
    private String status = "PENDING";
    private double amount;
    private double tax;
    public CreditCardpayment(String cardNumber) {
        this.cardNumber = cardNumber;
    
    }
    @Override
    public void processPayment(double amount) {
        this.amount = amount;
        System.out.println()

    }
    

    @Override 
    public String getPaymentStatus{
        return status;
    }

    @Override
    public void refundPayment(double amount) {

    }

    @Override 
    public double calculateTax() {
        // credit card transaction  18% GST
        
    }

    @Override
    public void generateTaxInvoice() {
        System.out.println("Tax Invoice")
        System.out.println("Transaction : Credit Card")
        System.out.println(" Amount: rupee sym" + amount)
        System.out.println(" GST(18%): + tax")
        System.out.println("Total: Rupee sym" + (amount+tax))
    }

    @Override
    public void logActivity(String action) {
        System.out.println("[LOG] Credit Card:" + action + "at" + new java.util.Date());
    }
}
// fill the business logic and create 2 more classes programs like paypalpayment and upipayment by using the same interfaces::