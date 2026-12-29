import java.util.*;
public class Pow_mathpow
{
    public static void main(String[] reverse)
    {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int y = sc.nextInt();
        int z = (int)Math.pow(x,y);
        System.out.printf("The power of the given number %d with using the Math.pow() func is: %d",x,z);
    }
}
