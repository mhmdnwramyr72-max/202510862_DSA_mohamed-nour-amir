import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive number: ");
        int num = input.nextInt();

        while (num >= 0) {
            System.out.println(num);
            num--;
        }
    }
}
