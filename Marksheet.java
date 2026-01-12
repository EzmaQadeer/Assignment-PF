import java.util.Scanner;
public class Marksheet
{
public static void main(String[] args)
{
Scanner read= new Scanner(System.in);
System.out.println("Enter Maximum marks: ");
double max= read.nextDouble();
System.out.println("Enter Obtained marks: ");
double obt= read.nextDouble();
double per= obt/max*100;
System.out.println("Percentage is: "+ per);
}
}