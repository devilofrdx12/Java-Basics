import java.util.Scanner;
public class LastDigRemove
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = a/10;
        System.out.print("The value after removing the last digit is "+b);
    }
}
