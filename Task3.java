import java.util.Scanner;

public class Task3 {
    public static void recursion(int a, int b) {
        System.out.println(a);
        if (a == b) {
            return;
        }
        if (a < b) {
            recursion(a + 1, b);
        } else {
            recursion(a - 1, b);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        recursion(scanner.nextInt(), scanner.nextInt());
    }
}
