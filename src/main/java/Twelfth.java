import java.util.Scanner;

public class Twelfth {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] numbers = new int[8];

        String[] names = {"перше", "друге", "третє", "четверте", "п'яте", "шосте", "сьоме", "восьме"};

        for (int i = 0; i < numbers.length; i++) {
            System.out.println("Введіть " + names[i] + " число: ");
            numbers[i] = sc.nextInt();
        }

        System.out.println("Введіть коефіцієнт зсуву $k$: ");
        int k = sc.nextInt();

        for (int i = 0; i < numbers.length; i++){
            System.out.print( numbers[i] + ", ");
        }

       int n = numbers.length;
       k = k % n;

       int numberShifted [] = new int[n];

       for (int i = 0; i < n; i++){
            numberShifted[(i + k) % n] = numbers[i];
       }

       System.out.println("Масив після зсуву: ");

       for (int i = 0; i < numberShifted.length; i++){
           System.out.print( numberShifted[i] + ", ");
       }

    }
}
