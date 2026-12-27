package workshop4;

/**
 * throw  : used inside a method body to actually throw one exception object.
 * throws : used in a method signature to declare what the method may pass on.
 */
public class Q25_ThrowVsThrows {
    static void useThrow(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative");
        }
    }

    static void useThrows() throws InterruptedException {
        Thread.sleep(100); // may throw a checked exception
        System.out.println("useThrows() finished");
    }

    public static void main(String[] args) {
        try {
            useThrow(-1);
        } catch (IllegalArgumentException e) {
            System.out.println("From throw: " + e.getMessage());
        }

        try {
            useThrows();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Interrupted");
        }
    }
}
