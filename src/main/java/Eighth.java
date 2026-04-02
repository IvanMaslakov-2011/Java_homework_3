import java.util.Scanner;

public class Eighth {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean correctNum = false;
        int n = 0;

        while (!correctNum) {
            System.out.println("Введіть непарне число: ");
            n = sc.nextInt();

            if ((n % 2) == 0) {
                System.out.println("Помилка! Введіть непарне число!");
                continue;
            }

            String str = "*";
            for (int i = 1, k = 1; i <= n; i++, k += 2) {
                int width = Math.abs(k);

                System.out.printf("%-" + n + "s%n", String.format("%" + (width + (n - width) / 2) + "s", str.repeat(width)));

                if (k == n) {
                    k *= -1;
                }
            }

        }
    }

}
