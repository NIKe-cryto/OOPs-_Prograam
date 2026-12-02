package oopsblc;

public class fan {
	String name;
	String coil;
	int wings;

	   public  fan(String name, String coil, int wings)
	   {
		this.name=name;
		this.coil=coil;
		this.wings=wings;
	   }
	public void switchOn()
	{
		IO.println("Fan comapny is: "+name);
		IO.println("Fan coil is made by: "+coil);
		IO.println("Fan have"+wings+"wings");
		IO.println("Fan is on");
	}

}
