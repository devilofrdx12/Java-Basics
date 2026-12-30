import java.util.*;
public class Pyramid
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        
        for (int i=1;i<=a;i++)
        {
            for (int j=1;j<=a-i;j++)
            {
                System.out.print("__");
            }
            for (int j=1;j<=2*i-1;j++)
            {
                System.out.print("*_");
            }
            System.out.println();
        }
    }
}
