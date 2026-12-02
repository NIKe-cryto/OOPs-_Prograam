package oopselc;

public class OopsMCQ {

    public static  void paymentGateway(Payment... p){

        int size = Integer.parseInt(IO.readln());
        for(int i=0;i<size;i++){
        int index = Integer.parseInt(IO.readln());
        if(index==4){
            IO.println("Invalid Payment Type");
            System.exit(0);}
       Payment p2  =p[index];
       p2.processpayment();
       

        }

    }
    public static void main(String[] args) {
        // Write your code here

        Payment [] p1 = new Payment[4];
        p1[0]=new CreditCardPayment();
        p1[1]=new DebitCardPayment();
        p1[2]=new UPIPayment();

        paymentGateway(p1);
        
     
    //  int size = Integer.parseInt(IO.readln());
    //     for(int i=0;i<size;i++){
    //         int choice = Integer.parseInt(IO.readln());
    //         switch(choice){
    //             case 1->{
    //     CreditCardPayment c = new CreditCardPayment();
    //     c.processpayment();



    //             }
    //             case 2->{
    //     DebitCardPayment d = new DebitCardPayment();
    //     d.processpayment();

    //             }
    //             case 3->{
    //     UPIPayment u= new UPIPayment();
    //     u.processpayment();

    //             }
    //             default->{
    //                 IO.println("Invalid Payment Type");
    //                 System.exit(0);
    //             }
    //         }
    //     }
   
    }
}
class Payment
{
    public void processpayment()
    {
        IO.println("Generic Processing payment");
    }
}
class CreditCardPayment extends Payment
{
    @Override
    public void processpayment()
    {
        IO.println("Processing Credit Card Payment");
    }
}
class DebitCardPayment extends Payment
{
    @Override
    public void processpayment()
    {
        IO.println("Processing Debit Card Payment");
    }
}
class UPIPayment extends Payment
{
      @Override
    public void processpayment()
    {
       
        IO.println("Processing UPI Payment");
    }
}
