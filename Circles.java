import java.util.Scanner;
public class Circles
{
public static void main(String[] args)
{
Scanner read= new Scanner(System.in);
System.out.println("Enter radius: ");
double radius= read.nextDouble();
double circum= 2*Math.PI*radius;
System.out.println("Circumference of given radius of circle is: " + circum);
double area= Math.PI*Math.pow(radius,2);
System.out.println("Area of given radius of circle is: " + area);
}
