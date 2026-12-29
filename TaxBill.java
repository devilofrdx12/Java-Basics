import java.util.*;
public class TaxBill
{
    public static void main (String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the priced amount of the food product: ");
        double price  = sc.nextDouble();
        System.out.print("\nEnter the GST RATE: ");
        final double GST_RATE = 0.18;
        double tax_amt = price*GST_RATE;
        System.out.print("The taxed amount of the "+tax_amt);
        System.out.print("\nThe Actual amount of the food product is "+(price-tax_amt));
        
    }
}
