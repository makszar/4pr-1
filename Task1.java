import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int number = 1;
        int remaining = 1;
        for (int i = 0; i < n; i++) {
            if (i > 0) {
                System.out.print(" ");
            }
            System.out.print(number);
            remaining--;
            if (remaining == 0) {
                number++;
                remaining = number;
            }
        }
        System.out.println();
    }
}
