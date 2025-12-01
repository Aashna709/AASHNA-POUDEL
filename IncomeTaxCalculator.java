import java.util.Scanner;
/**
 * Write a description of class IncomeTaxCalculator here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class IncomeTaxCalculator
{
   public static void main (String [] args){
   Scanner sc = new Scanner(System.in);
   System.out.println("Enter your income:");
   double inc =sc.nextInt();
   if(inc>0 &&inc<500000){
   double inc1=0.01*inc;
   System.out.println("Total TAX:"+inc1);
   }
   else if(inc<700000 && inc>500000  ){
   double inc2=5000+0.1*(inc-500000);
   System.out.println("Total TAX:"+inc2);
   }
   else if(inc<1000000 && inc>700000  ){
   double inc3=5000+20000+0.2*(inc-700000);
   System.out.println("Total TAX:"+inc3);
   }
   else if(inc<1000000 && inc>2000000  ){
   double inc4=5000+200000+60000+0.3*(inc-1000000);
   System.out.println("Total TAX:"+inc4);
    }
    else if(inc<5000000 && inc>2000000  ){
   double inc5=5000+200000+60000+300000+360000+0.36*(inc-2000000);
   System.out.println("Total TAX:"+inc5);
    }
   else if(inc<5000000 && inc>2000000  ){
   double inc6=5000+200000+60000+300000+360000+0.39*(inc-5000000);
   System.out.println("Total TAX:"+inc6);
    }
   else
   {
    System.out.println("Please enter income range in 1-5000000");
   }
}
}