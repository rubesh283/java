import java.util.Scanner;
public class task9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer number: ");
        int number = sc.nextInt();
        String octal = Integer.toOctalString(number);
        System.out.println("Octal format: " + octal);
    }
}