import java.util.Scanner;
public class Trapezium
{
public static void main(String[] args)
{
Scanner read= new Scanner(System.in);
System.out.println("Enter length of one parallel side of trapezium: ");
double a= read.nextDouble();
System.out.println("Enter length of second parallel side of trapezium: ");
double b= read.nextDouble();
System.out.println("Enter height of trapezium: ");
double h= read.nextDouble();
double k= h*(a+b)/2;
System.out.println("Area of trapezium is: " + k );
}
}