import java.util.Scanner;
public class Eleventh {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        boolean correctNum = false;

//        while (!correctNum) {
//            System.out.println("Введіть перше число (0-9): ");
//            int a = sc.nextInt();
//            correctNum = (a <= 9 && a >= 0);
//
//            System.out.println("Введіть друге число (0-9): ");
//            int b = sc.nextInt();
//            correctNum = (b <= 9 && b >= 0);
//
//            System.out.println("Введіть третє число (0-9): ");
//            int c = sc.nextInt();
//            correctNum = (c <= 9 && c >= 0);
//
//            System.out.println("Введіть четверте число (0-9): ");
//            int d = sc.nextInt();
//            correctNum = (d <= 9 && d >= 0);
//
//            System.out.println("Введіть п'яте число (0-9): ");
//            int e = sc.nextInt();
//            correctNum = (d <= 9 && d >= 0);
//
//            System.out.println("Введіть шосте число (0-9): ");
//            int f = sc.nextInt();
//            correctNum = (f <= 9 && f >= 0);
//
//            System.out.println("Введіть сьоме число (0-9): ");
//            int g = sc.nextInt();
//            correctNum = (f <= 9 && f >= 0);
//        }
//
//        int [] numbers = {a, b, c, d, e, f, g};

        int[] numbers = new int[7];

        String[] names = {"перше", "друге", "третє", "четверте", "п'яте", "шосте", "сьоме"};

        while (!correctNum) {
            correctNum = true;

            for (int i = 0; i < numbers.length; i++) {
                System.out.println("Введіть " + names[i] + " число: ");
                numbers[i] = sc.nextInt();

                if (numbers[i] > 9 || numbers[i] < 0){
                    correctNum = false;
                }

                if (!correctNum){
                    System.out.println("Помилка! Введіть коректне значення у діапазоні від 0 до 9!");
                    break;
                }
            }


        }


        for (int i = 0; i < numbers.length; i++){
            boolean isDuplicate = false;
            boolean isFirstOccurance = true;
            int count = 1;

            for(int j = 0; j < numbers.length; j++) {

                if (j != i && numbers[i] == numbers[j]) {
                    isDuplicate = true;
                    count++;
                }

            }

            for (int k = 0; k < i; k++){
                if (numbers[k] == numbers[i]) {
                    isFirstOccurance = false;
                    break;
                }
            }


                if (!isDuplicate) {
                    System.out.println("Число: " + numbers[i] + " унікальне, повторюється: 1 раз!");
                }
                if (isFirstOccurance) {
                if (isDuplicate) {
                    System.out.println("Число " + numbers[i] + " не унікальне, повторюється " + count + " раз(и)");
                }
            }
        }
//        for (int i = 0; i < numbers.length; i++){
//
//            for(int j = 0; j < numbers.length; j++) {
//
//                if (j != i && numbers[i] == numbers[j]) {
//
//                }
//            }
//            System.out.println(i + "повторюється" + count + "раз(и)");
//        }
    }
}
