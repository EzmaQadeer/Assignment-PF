import java.util.Scanner;
public class Triangles
{
public static void main(String[] args)
{
Scanner read= new Scanner(System.in);
System.out.println("Enter length of one side of the triangle: ");
double a =  read.nextDouble();
System.out.println("Enter length of second side of the triangle: ");
double b =  read.nextDouble();
System.out.println("Enter length of third side of the triangle: ");
double c =  read.nextDouble();
double s= (a+b+c)/2;
double area = Math.sqrt(s * (s - a) * (s - b) * (s - c));
System.out.println("Area of triangle is: " + area );
}
}