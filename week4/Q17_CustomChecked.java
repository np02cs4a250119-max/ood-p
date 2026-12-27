package workshop4;

public class Q17_CustomChecked {
    // extends Exception = checked
    static class InsufficientBalanceException extends Exception {
        private static final long serialVersionUID = 1L;

        InsufficientBalanceException(String message) {
            super(message);
        }
    }

    static void withdraw(double balance, double amount) throws InsufficientBalanceException {
        if (amount > balance) {
            throw new InsufficientBalanceException("Insufficient balance");
        }
        System.out.println("Remaining: " + (balance - amount));
    }

    public static void main(String[] args) {
        // Checked: will not compile without this try-catch or a throws clause
        try {
            withdraw(1000, 1500);
        } catch (InsufficientBalanceException e) {
            System.out.println("Checked: " + e.getMessage());
        }

        // Unchecked: compiles without handling; handled here by choice
        try {
            String s = null;
            s.length();
        } catch (NullPointerException e) {
            System.out.println("Unchecked: NullPointerException");
        }
    }
}
