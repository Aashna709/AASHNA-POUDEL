import java.util.Scanner;
/**
 * Write a description of class GradeEvaluator here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class GradeEvaluator
{
   public static void main(String[] args){
       Scanner sc = new Scanner(System.in);
       
       System.out.println("Enter the grade ");
       double grades=sc.nextDouble();
       
       String result= (grades>=40)?"Pass":"Fail";
       System.out.println(result);
   }
}
