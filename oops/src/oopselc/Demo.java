package oopselc;

class Test
{	
	public static final Test t1 = new Test(); //t1 = null;
	
    static
	{
	   System.out.println("static block");//3
	}

	{
	   System.out.println("Non static block");//1
	}

	Test()
	{
		
		System.out.println("No Argument Constructor");//2
	}
}

public class Demo 
{
	public static void main(String[] args) 
	{
	   new Test(); 
	}
}