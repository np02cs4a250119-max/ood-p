package workshop4;

import java.util.Scanner;

public class Q19_GracefulInput {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            while (true) {
                System.out.print("Enter a positive number: ");
                if (!sc.hasNextLine()) {
                    break;
                }
                try {
                    int n = Integer.parseInt(sc.nextLine().trim());
                    if (n <= 0) {
                        System.out.println("Must be greater than 0. Try again.");
                        continue;
                    }
                    System.out.println("You entered " + n);
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Try again.");
                }
            }
        }
    }
}
