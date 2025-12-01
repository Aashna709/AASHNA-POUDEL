import java.util.Scanner;
/**
 * Write a description of class ScholarEligibilityChecker here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ScholarEligibilityChecker
{
    public static void main(String[] args){
      Scanner sc= new Scanner(System.in);
      System.out.println("Enter the GPA");
      double gpa=sc.nextDouble();
      System.out.println("Enter the Attendance");
      double Attendance=sc.nextDouble();
      System.out.println("Enter the Attitude score");
      double Attitude=sc.nextDouble();
    if(gpa>=3.2)
           System.out.println("You are not eligible for scholarship");
           if(Attendance>80){
                System.out.println("You are not eligible for scholarship");
               if(Attitude<5){
                   System.out.println("You are eligible for scholarship");
                }
            }
     else {
        System.out.println("you are not eligible for scholarship");
    }
  }
}