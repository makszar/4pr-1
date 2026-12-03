import java.util.Scanner;

public class Task2 {
    public static void recursion(int n) {
        if (n <= 0) {
            return;
        }
        recursion(n - 1);
        System.out.println(n);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        recursion(scanner.nextInt());
    }
}
