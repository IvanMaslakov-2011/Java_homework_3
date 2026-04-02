import java.util.Scanner;

public class Sixth {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Введіть початок діапазону: ");
        int a = sc.nextInt();
        System.out.println("Введіть кінець діапазону: ");
        int b = sc.nextInt();

        int maxPrime=a;
        int count = 0;
        for (int i = a; i <= b; i++){
            if(isPrime(i)){
                maxPrime = i;
                System.out.println(i);
                count++;
            }
        }
        System.out.println("Кількість простих чисел діапазону:");
        System.out.println(count);
        System.out.println("Найбільше просте число діапазону:");
        System.out.println(maxPrime);
    }

    private static boolean isPrime(int n) {
        if (n == 2) {
            return true;
        }

        if (n % 2 == 0) {
            return false;
        }

        for (int i = 3; i < n/2; i += 2) {
            if (n % i == 0) {
                return false;
            }
        }

        return true;
    }
}
