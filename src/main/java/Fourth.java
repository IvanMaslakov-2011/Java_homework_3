import java.util.Scanner;

public class Fourth {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Введіть перше число $w$");
        int w = sc.nextInt();
        System.out.println("Введіть друге число $x$");
        int x = sc.nextInt();
        System.out.println("Введіть третє число $y$");
        int y = sc.nextInt();
        System.out.println("Введіть четверте число $z$");
        int z = sc.nextInt();

        System.out.println("Початкове значення w: " + w);
        System.out.println("Початкове значення x: " + x);
        System.out.println("Початкове значення y: " + y);
        System.out.println("Початкове значення z: " + z);

        int result = w++ * --x + y-- * ++z - w++ + --y;

        System.out.println("Результат: " + result);

    }
}
