import java.util.Scanner;

public class Task4 {
    public static long count(int k, int s, boolean first) {
        if (k == 0) {
            return s == 0 ? 1 : 0;
        }
        if (s < 0 || s > 9L * k) {
            return 0;
        }
        long result = 0;
        for (int digit = first ? 1 : 0; digit <= 9 && digit <= s; digit++) {
            result += count(k - 1, s - digit, false);
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int k = scanner.nextInt();
        int s = scanner.nextInt();
        System.out.println(count(k, s, true));
    }
}
