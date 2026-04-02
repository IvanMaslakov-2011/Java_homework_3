import java.util.Scanner;

public class Ninth {
    public static void  main(String[] args){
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

        int [] numbers = {a, b, c, d, e};

        int res = 0;
        double average = 0;

        int maxValue = numbers[0];
        int maxIndex = 0;

        int minValue = numbers[0];
        int minIndex = 0;

        int oddNumCount = 0;

        int higherAverageNumCounter = 0;

        System.out.println("Масив складається з: ");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + "");
            System.out.println();
        }

        for (int i = 0; i < numbers.length; i++){
            res += numbers[i];
            average = res / numbers.length;
        }

        for (int i = 0; i < numbers.length; i++) {
            if (maxValue < numbers[i]) {
                maxValue = numbers[i];
                maxIndex = i;
            }

            if (minValue > numbers[i]) {
                minValue = numbers[i];
                minIndex = i;
            }

            if (numbers[i] % 2 == 0) {
                oddNumCount++;
            }

            if (numbers[i] > average) {
                higherAverageNumCounter++;
            }
        }

        System.out.println("Середнє арифметичне: " + average);
        System.out.println("Найбільший елемент масиву: " + maxValue + ", його індекс: " + maxIndex);
        System.out.println("Найменший елемент масиву: " + minValue + ", його індекс: " + minIndex);
        System.out.println("Кількість парних чисел: " + oddNumCount);
        System.out.println("Кількість чисел вище за середнє арифметичне масиву: " + higherAverageNumCounter);
    }
}

