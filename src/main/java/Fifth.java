import java.util.Scanner;

public class Fifth {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Введіть ваше число: ");

        int n = sc.nextInt();

        String cellTemplate = "| %18s | ";
        String cellTemplateInt = "| %18d | ";
        String separator = "-------------------------------------------------------------------------------------------";
        System.out.printf(separator);
        System.out.println();
        System.out.printf(cellTemplate, "Число");
        System.out.printf(cellTemplate, "Квадрат");
        System.out.printf(cellTemplate, "Куб");
        System.out.printf(cellTemplate, "Четвертий степінь");
        System.out.println();
        System.out.printf(separator);
        System.out.println();

        for(int i = 1; i<=n; i++){
            for (int j = 1; j <= 4; j++){
                int res = (int) Math.pow(i, j);
                System.out.printf(cellTemplateInt, res);
            }
            System.out.println();
        }

        System.out.printf(separator);

    }
}

