  import java.util.Scanner;

public class ex7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double total = 0;

        for (int i = 1; i <= 5; i++) {
            System.out.print("Enter mark: ");
            double mark = input.nextDouble();
            total += mark;
        }

        double average = total / 5;

        System.out.println("Total = " + total);
        System.out.println("Average = " + average);
    }

}
