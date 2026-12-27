package workshop4;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Q06_NegativeNumber {
    static class NegativeNumberException extends Exception {
        private static final long serialVersionUID = 1L;

        NegativeNumberException(String message) {
            super(message);
        }
    }

    static void check(int n) throws NegativeNumberException {
        if (n < 0) {
            throw new NegativeNumberException("Negative number not allowed: " + n);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        try {
            int n = sc.nextInt();
            check(n);
            System.out.println("Accepted: " + n);
        } catch (NegativeNumberException e) {
            System.out.println(e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("That is not an integer.");
        } finally {
            sc.close();
        }
    }
}
