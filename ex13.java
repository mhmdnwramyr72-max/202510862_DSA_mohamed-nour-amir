import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String password = "";

        while (!password.equals("Java123")) {
            System.out.print("Enter password: ");
            password = input.nextLine();
        }

        System.out.println("Correct Password!");
    }
}
