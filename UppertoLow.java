import java.util.Scanner;
public class UppertoLow
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        char a = sc.next().charAt(0);
        System.out.print((char)(a+32));
    }
}
