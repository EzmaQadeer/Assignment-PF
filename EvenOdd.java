import java.util.Scanner;
public class EvenOdd
{
public static void main(String[] args)
{
Scanner read= new Scanner(System.in);
System.out.println("Enter an integer number: ");
int n= read.nextInt();
 if ( n%2 == 0)
 {
  System.out.println("EVEN");
  }
  else 
   System.out.println("ODD");
   }
}
