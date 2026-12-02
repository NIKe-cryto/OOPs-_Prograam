package oopsblc;

public class Payment {
	
	public void makePayment(double amount) {
		if (validateAmount(amount)) {
			IO.println("Processing payment via Cash...\r\n" 
					+ "Amount Paid RS :" + amount + "\r\n"
					+ "Payment Successful!");
		}
	}

	public void makePayment(String debitCardNumber, double amount) {
		if(validateAmount(amount)&&validateCardNumber(debitCardNumber))
		{
			IO.println("Processing payment via Debit Card...\r\n"
					+ "   Card Number: "+maskCardNumber(debitCardNumber)+"\r\n"
					+ "   Amount Paid RS :"+amount+"\r\n"
					+ "   Payment Successful!");
		}
	}

	public void makePayment(String cardHolderName,String creditCardNumber ,double amount)
	
	{
		if(validateAmount(amount)&&validateCardNumber(creditCardNumber))
		{
			IO.println(" Processing payment via Credit Card...\r\n"
					+ "   Card Holder: "+cardHolderName+"\r\n"
					+ "   Card Number: "+maskCardNumber(creditCardNumber)+"\r\n"
					+ "   Amount Paid RS :"+amount+"\r\n"
					+ "   Payment Successful!");
		}
	}

	private boolean validateAmount(double amount) {

		if (amount <= 0) {
			System.err.println("Error: Amount must be greater than zero.");
			return false;
		}
		return true;
	}

	private boolean validateCardNumber(String cardNumber) {

		if (cardNumber.length() == 16) {
			return true;
		} else {
			System.err.println("Error: Invalid card number. It must be 16 digits.");
			return false;
		}
	}

	private String maskCardNumber(String cardNumber) {
		return "****-****-****-" + cardNumber.substring(12);
	}

}
