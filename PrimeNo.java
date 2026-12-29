import java.util.*;
public class PrimeNo
{
    public static void main(String[] reverse)
    {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt(),count = 0;
        for (int i=1;i<=a;i++)
        {
            if (a%i==0)
            {
                count++;
            }
        }
        
        if (count>2)
        {
            System.out.printf("The given digit %d is not a Prime Number",a);
        }
        else
        {
            System.out.printf("The given digit %d is a Prime Number",a);
        }
        
    }
}
