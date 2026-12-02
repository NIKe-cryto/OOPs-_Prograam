package oopselc;

import oopsblc.Payment;

public class PaymentProcess {

	public static void main(String[] args) {
		IO.println("Payment Menu");
		IO.println("Please select any one Payment Method from the Menu :");
		IO.println("\t\t 1) Payment by using Cash ");
		IO.println("\t\t 2) Payment by using Credit Card ");
		IO.println("\t\t 3) Payment by using Debit Card ");

		int choice = Integer.parseInt(IO.readln());

		Payment p =new Payment();
		
		switch (choice) {
		case 1 -> {
			double amount=Double.parseDouble(IO.readln("Enter the amount you want to pay through cash :"));
			p.makePayment(amount);
		}
		case 2 -> {
			String cardHolderName = IO.readln("Enter your name :");
			String creditCardNumber = IO.readln(" Enter your 16 digit Credit Card Number :");
			double amount=Double.parseDouble(IO.readln("Enter your Payment Amount :"));
			p.makePayment(cardHolderName, creditCardNumber, amount);
		}
		case 3 -> {
			String debitCardNumber = IO.readln(" Enter your 16 digit Debit Card Number :");
			double amount=Double.parseDouble(IO.readln("Enter your Payment Amount :"));
			p.makePayment(debitCardNumber,amount);
		}
		default->throw new IllegalArgumentException("Unexpected value: " + choice);
		}

	}

}
