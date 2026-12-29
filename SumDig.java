import java.util.*;
public class Sum
{
    public static void main(String[] reverse)
    {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt(), b = 0, sum = 0, c = a;
        while (a>0)
        {
            b = a%10;
            sum = sum +b;
            a/=10;
        }
        System.out.printf("Sum of the given digit %d is: %d",c,sum);
    }
}
