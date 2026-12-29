import java.util.Scanner;
public class Average
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        Float a = sc.nextFloat(), b = sc.nextFloat(), c = sc.nextFloat(), d = sc.nextFloat(), e = sc.nextFloat();
        Float avg  = (a+b+c+d+e)/5;
        System.out.print("Your Average of 5 subjects: "+avg);
    }
}
