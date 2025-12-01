import java.util.Scanner;
/**
 * Write a description of class Switch here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Switch
{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the day");
        String day=sc.nextLine();
        switch(day){
            case "sunday":
                System.out.println("first class Hardware and sec class Programming");
                break;
            case "monday":
                System.out.println("first class IS and sec class Logic");
                break;
            case "tuesday":
                System.out.println("first class tutorial and sec class workshop");
                break;
            case "wednesday":
                System.out.println("first class tutorial and sec class workshop");
                break;
            case "thursday":
                System.out.println("first class tutorial and sec class workshop");
                break;
            case "friday":
                System.out.println("first class tutorial and sec class workshop");
                break;
            case "saturday":
                System.out.println("holiday");
                break;
            }
    }
}