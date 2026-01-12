import java.util.Scanner;
public class Electronics
{
public static void main(String[] args)
{
Scanner read= new Scanner(System.in);
System.out.println("Enter Ampere reading: ");
double amp= read.nextDouble();
System.out.println("Enter Voltmeter reading: ");
double volt= read.nextDouble();
double watts= amp*volt;
System.out.println("Power consumption in watts is: " + watts);
}
}