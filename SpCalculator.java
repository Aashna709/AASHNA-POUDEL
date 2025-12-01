import java.util.Scanner;
public class SpCalculator
{
   public static void main(String[] args){
       Scanner sc = new Scanner (System.in);
       System.out.println("Enter Marked Price :");
       double mp=sc.nextDouble();
       System.out.println("Enter category:");
       String Category=sc.next();
       double discount=0;
       switch (Category){
           case "A":
           discount= mp-0.6*mp;
           System.out.println("Final price:"+discount);
           break;
           case "B":
           discount= mp-0.4*mp;
           System.out.println("Final price:"+discount);
           break;
           case "C":
           discount= mp-0.1*mp;
           System.out.println("Final price:"+discount);
           break;
           case "D":
           discount= mp-0.1*mp;
           System.out.println("Final price:"+discount);
           break;
           default:
                 System.out.println("Please enter correctly!");
       }
       }
       }
