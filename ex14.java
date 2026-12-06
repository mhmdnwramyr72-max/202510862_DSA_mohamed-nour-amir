import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int num;
        int sum = 0;

        System.out.print("Enter a number: ");
        num = input.nextInt();

        while (num != 0) {
            sum += num;

            System.out.print("Enter a number: ");
            num = input.nextInt();
        }

        System.out.println("Total = " + sum);
    }
}
