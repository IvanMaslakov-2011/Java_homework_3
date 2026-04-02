import java.util.Scanner;

public class Third {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Введіть перше число $a$");
        int a = sc.nextInt();
        System.out.println("Введіть друге число $b$");
        int b = sc.nextInt();
        System.out.println("Введіть третє число $c$");
        int c = sc.nextInt();

        System.out.println("Початкове значення a: " + a);
        System.out.println("Початкове значення b: " + b);
        System.out.println("Початкове значення c: " + c);

        int max = (a++ > b) ? (++c) : (b-- + a);

        System.out.println("Результат: " + max);

        System.out.println("Фінальне значення a: " + a);
        System.out.println("Фінальне значення b: " + b);
        System.out.println("Фінальне значення c: " + c);


    }
}
