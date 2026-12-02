package oopselc;

class Parent 
{
    public void show() 
    { 
      IO.println("Parent");
    }
}
class Child extends Parent 
{
    public void show() 
    { 
       IO.println("Child"); 
    }
}
public class test1 
{
   void main()
    {
        Child obj = new Child();
        obj.show();
    }
}