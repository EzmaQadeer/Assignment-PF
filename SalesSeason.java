import java.util.Scanner;
public class SalesSeason
{
public static void main(String[] args)
    {
    Scanner sales= new Scanner(System.in);
    double csp=-1;
    double dp;
    double discount;
    double dsp;
    while(csp<0)
    {
    System.out.println("Enter csp: ");
     csp= sales.nextDouble();
     }
     if(csp>0)
     {
     System.out.println("Enter discount percentage: ");
     dp= sales.nextDouble();
     discount= dp* csp/100;
     dsp= csp - discount;
     System.out.println(dsp);
      }
}
}