import javax.xml.transform.Source;
import java.util.Random;
import java.util.Scanner;

public class Seventh {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int randomNum = random.nextInt(101);
        boolean isGuessed = false;

        int count = 0;

        while (!isGuessed){
            System.out.println("Введіть вашу здогадку (1-100): ");
            int userNum = sc.nextInt();
            count++;
            if (userNum == randomNum) {
                System.out.println("Вітаю! Ви вгадали за " + count + " спроб!");
                isGuessed = true;
            } else if(Math.abs(randomNum - userNum) <= 5) {
                System.out.println("Майже, дуже тепло!");
            } else if (randomNum - userNum > 0) {
                System.out.println("Більше!");
            } else if (randomNum - userNum < 0) {
                System.out.println("Менше!");
            } else if(Math.abs(randomNum - userNum) <= 10){
                System.out.println("Тепло!");
            } else if (Math.abs((randomNum - userNum)) >= 10) {
                System.out.println("Холодно!");
            }
        }

    }
}
