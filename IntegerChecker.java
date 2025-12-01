import java.util.Scanner;
/**
 * Write a description of class IntegerChecker here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class IntegerChecker
{
  public static void main(String [] args){
      Scanner sc = new Scanner(System.in);
      System.out.println("Enter any number:");
      int num =sc.nextInt();
      if(num==0){
          System.out.println("Number Zero!");
      }
      else if (num>0){
          System.out.println("Number is Positive"); 
      }
      else{
          System.out.println("Number is Negative");
      }
      }
      }
