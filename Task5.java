import java.util.Scanner;

public class Task5 {
    public static int recursion(int n) {
        if (n < 10) {
            return n;
        }
        return n % 10 + recursion(n / 10);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println(recursion(scanner.nextInt()));
    }
}
