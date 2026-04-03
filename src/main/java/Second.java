import java.util.Scanner;

public class Second {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Введіть перше число $x$: ");
        int x = sc.nextInt();

        System.out.println("Введіть перше число $y$: ");
        int y = sc.nextInt();

        boolean first = (x++ > 10) && (--y < 5); // Якщо перша умова false, інкремент у другій умові не виконується! Щоб обидві умови виконувались потрібно використовувати "&"!
        boolean second = (x < 20) || (y++ > 20); //Якщо перше умова true, декремент у другій умові не виконується!  Щоб обидві умови виконувались потрібно використовувати "|"!

        System.out.println("Значення $x$: " + x);
        System.out.println("Значення $y$: " + y);
        System.out.println("Значення $first$: " + first);
        System.out.println("Значення $second$: " + second);
    }
}
