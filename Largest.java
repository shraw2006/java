import java.util.Scanner;

public class Largest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a, b;

        System.out.println("Enter two numbers:");
        a = sc.nextInt();
        b = sc.nextInt();

        if (a > b) {
            System.out.println("A is largest");
        } else {
            System.out.println("B is largest");
        }
    }
}