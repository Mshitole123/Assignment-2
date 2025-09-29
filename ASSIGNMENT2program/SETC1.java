package ASSIGNMENT2program;
interface CreditCardInterface {
    void viewCreditAmount();
    void useCard(double amount);
    void payCredit(double amount);
    void increaseLimit(double amount);


public class SETC1 {
	class SilverCardCustomer implements CreditCardInterface {
	    String name;
	    String cardNumber;
	    double creditAmount = 0;
	    double creditLimit = 50000;

	    SilverCardCustomer(String name, String cardNumber) {
	        this.name = name;
	        this.cardNumber = cardNumber;
	    }

	    public void viewCreditAmount() {
	        System.out.println(name + "'s Current Credit Amount: ₹" + creditAmount);
	    }

	    public void useCard(double amount) {
	        if (creditAmount + amount <= creditLimit) {
	            creditAmount += amount;
	            System.out.println("Transaction Approved: ₹" + amount + " used.");
	        } else {
	            System.out.println("Transaction Failed: Credit limit exceeded.");
	        }
	    }

	    public void payCredit(double amount) {
	        if (amount <= creditAmount) {
	            creditAmount -= amount;
	            System.out.println("Payment Successful: ₹" + amount + " paid.");
	        } else {
	            System.out.println("Payment Failed: Amount exceeds current credit.");
	        }
	    }

	    public void increaseLimit(double amount) {
	        System.out.println("SilverCard Customers cannot increase credit limit.");
	    }
	}

	
	class GoldCardCustomer extends SilverCardCustomer {
	    private int increaseCount = 0;

	    GoldCardCustomer(String name, String cardNumber) {
	        super(name, cardNumber);
	        this.creditLimit = 100000;
	    }

	 
	    public void increaseLimit(double amount) {
	        if (increaseCount < 3 && amount <= 5000) {
	            creditLimit += amount;
	            increaseCount++;
	            System.out.println("Credit limit increased by ₹" + amount + ". New limit: ₹" + creditLimit);
	        } else {
	            System.out.println("Limit Increase Failed: Either limit exceeded or max attempts reached.");
	        }
	    }
	}

}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
