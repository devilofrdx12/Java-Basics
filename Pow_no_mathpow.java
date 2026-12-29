import java.util.*;
public class Pow_no_mathpow
{
    public static void main(String[] reverse)
    {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int y = sc.nextInt();
        int z = 1;
        
        
        for (int i=1;i<=y;i++)
        {
            z = x*z;
        }
        System.out.printf("Power of the given Number %d without using the Math.pow()func is: %d",x,z);
        
    }
}
