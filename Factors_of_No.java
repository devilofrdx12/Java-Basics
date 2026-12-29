import java.util.*;
public class Factors_of_No
{
    public static void main(String[] reverse)
    {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt(),b = 0;
        
        System.out.printf("Factors of the given Number %d are: ",a);
        
        for (int i=1;i<=a;i++)
        {
            if (a%i==0)
            {
                System.out.print(i+" ");
            }
        }
    }
}
