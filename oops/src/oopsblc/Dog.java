package oopsblc;

public class Dog {
	
		String name;
		double height;
		int age;
	
	      public void setDogData(String name, double height, int age )
		{
			this.name=name;
			this.height=height;
			this.age=age;
			
		}
		public void bark()
		{
			 IO.println("Dog name Is: "+name);
			 IO.println("Dog Height is: "+height);
			 IO.println("Dog Age is: "+age);
			
		}
		
		
	}
	
	
	
  



