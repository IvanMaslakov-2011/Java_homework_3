import java.util.Scanner;
public class Tenth {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Введіть перше число: ");
        int a = sc.nextInt();
        System.out.println("Введіть друге число: ");
        int b = sc.nextInt();
        System.out.println("Введіть третє число: ");
        int c = sc.nextInt();
        System.out.println("Введіть четверте число: ");
        int d = sc.nextInt();
        System.out.println("Введіть п'яте число: ");
        int e = sc.nextInt();
        System.out.println("Введіть шосте число: ");
        int f = sc.nextInt();
        System.out.println("Введіть сьому число: ");
        int g = sc.nextInt();

        int [] numbers = {a, b, c, d, e, f, g};

        System.out.println("Початковий масив: ");
        for (int i = 0; i < numbers.length; i++){
            System.out.println(numbers[i]);
        }

        for(int i = 0; i < numbers.length / 2; i++){
            int temp = numbers[i];
            numbers[i] = numbers[numbers.length - 1 - i];
            numbers[numbers.length - 1 - i] = temp;
        }
        System.out.println("Фінальний масив: ");
        for (int i = 0; i < numbers.length; i++){
            System.out.println(numbers[i]);
        }

    }
}
