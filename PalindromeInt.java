import java.util.*;
public class PalindromeInt
{
    public static void main(String[] reverse)
    {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt(), b = a, rev = 0;
        while (a>0)
        {
            int c = a%10;
            rev = rev*10 + c;
            a/=10;
        }
        if (b == rev)
        {
            System.out.printf("The Given Number %d, is a Palindrome Number",b);
        }
        else
        {
            System.out.printf("The Given Number %d, is not a Palindrome Number",b);
        }
    }
}
