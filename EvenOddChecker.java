import java.util.Scanner;
/**
 * Write a description of class EvenOddChecker here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class EvenOddChecker
{
    public static void main(String [] args){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter any number:");
    int num =sc.nextInt();
     if(num%2==0){
            System.out.println("Number is Even!");
     }
    else{
        System.out.println("Number is odd!");
    }
    }
    } 