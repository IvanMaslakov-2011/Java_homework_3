import java.util.Scanner;

public class First {
    public static void main(String[] args) {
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

        int result = ((a++ /*Спочатку використовується значення "a" введене користувачем, потім значення зміної збільнується на 1*/)
                + (++b /* "b" одразу збільшується на один значення введене користувачем та використвоє уже збільшене значення*/ )
                - (c-- /*"c" спочатку використовується, а потім зменшується*/)
                + (++a /*"a" спочатку збільшується ще раз, а потім використовується вже збільшене значення */));

        System.out.println("Фінальне значення a: " + a);
        System.out.println("Фінальне значення b: " + b);
        System.out.println("Фінальне  значення c: " + c);

    }
}
