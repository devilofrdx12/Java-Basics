import java.util.*;
public class LastDigExtracter
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int digit = num%10;
        System.out.print("The extracted last digit is "+digit);
    }
}
