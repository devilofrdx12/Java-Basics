import java.util.*;
public class ReverseInt
{
    public static void main(String[] reverse)
    {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        while (a>0)
        {
            int c = a%10;
            System.out.print(c);
            a/=10;
        }
    }
}
