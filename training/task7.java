import java.util.Scanner;
public class task7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer number: ");
        int number = sc.nextInt();
        String hex = Integer.toHexString(number);
        System.out.println("Hexadecimal format: " + hex.toUpperCase());
    }
}        