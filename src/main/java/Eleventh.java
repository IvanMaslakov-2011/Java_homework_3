import java.util.Scanner;
public class Eleventh {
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
        int num = numbers[0];

        System.out.println("Усі унікальні числа");
        for ( int i = 0; i < numbers.length; i++){
            for(int j = i + 1; j < numbers.length; j++){
                if (numbers[i] != (numbers[j])) {
                    System.out.print(numbers[i]);
                }
            }
        }

    }
}
