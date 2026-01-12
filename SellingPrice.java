import java.util.Scanner;
public class SellingPrice
{
    public static void main(String[] args)
    {
        Scanner sales = new Scanner(System.in);
        double dsp = -1;
        double dp;
        double osp;
        // Input discounted selling price (must be positive)
        while (dsp <= 0)
        {
            System.out.println("Enter discounted selling price: ");
            dsp = sales.nextDouble();
        }
        System.out.println("Enter discount percentage: ");
        dp = sales.nextDouble();
        osp = dsp / (1 - dp / 100);
        System.out.println("Original Selling Price is: " + osp);
    }
}