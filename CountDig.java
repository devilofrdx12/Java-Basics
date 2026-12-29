import java.util.*;
public class CountDig
{
    public static void main(String[] reverse)
    {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt(),b = 0, count = 0, c = a;
        while (a>0)
        {
            b = a%10;
            count++;
            a/=10;
        }
        System.out.printf("The Count of given digit %d is: %d",c,count);
    }
}
