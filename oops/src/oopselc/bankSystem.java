package oopselc;

public class bankSystem
{
	public static void main(String args[])
{
		String cn=IO.readln("Enter name: ");
		int ac=Integer.parseInt(IO.readln("Enter account number"));
		double cb=Double.parseDouble(IO.readln("Enter current balance"));
	   bank bn=new bank();
	   System.out.println("----Welcome to icici bank ");
	   bn.setCustomerData(cn, ac, cb);
       IO.println("Bank Address : "+bank.bankAdd);
       IO.println("Bank IFSC Code : "+bank.ifsc);
       IO.println("Customer account created successfully!");
	  
       while(true)
       {
	   int choice=Integer.parseInt(IO.readln("Enter choice"));
	   
	   switch(choice)
	   {
	   case 1:
		   double amount = Double.parseDouble(IO.readln());
           bn.deposite(amount);
           break;
           
	   case 2: amount=Double.parseDouble(IO.readln());
	           bn.withdrawa(amount);
	           break;
	   case 3: 
	   IO.println("Current balance is: "+bn.getCurrentBalance());
	         break;
	   case 4:IO.println(bn.displayDetails());
	              break;
	   case 5: IO.println("Thank you for banking with ICICI Bank");
       System.exit(0);
break;
      default:IO.println("Invalid choice");
	   }
       }
}
}




//Blc

class bank
{
	private String cn;
	private int ac;
	private double cb;
	static String bankname="ICICI Bank";
	static String bankAdd="Hyderabad";
	static String ifsc="ICICI0015";
	
	public void setCustomerData(String cn,int ac,double cb)
	{
		this.cn=cn;
		this.ac=ac;
		this.cb=cb;
	}
	public void withdrawa(double amount)
	{
	
		
		if(amount>cb)
		{
			System.out.println("You have insufficient balance");
		   System.exit(0);
		}
		else
		{
			amount=cb-amount;
		}
	}
	public void deposite(double amount)
	{
		if(amount<=0)
		{
			System.exit(0);
		}
		else
		{
			amount=cb+amount;
			IO.println("money deposite");
		}
	}
	
	public double getCurrentBalance()
	{
		return cb;
		
	}

	public String displayDetails() 
	{
		return "bank [cn=" + cn + ", ac=" + ac + ", cb=" + cb + "]";
	}
}