package workshop4;

/**
 * Exception: a problem a program can reasonably catch and recover from.
 * Error: a serious JVM problem that a program normally should not catch.
 */
public class Q01_ExceptionVsError {
    static void recurse() {
        recurse(); // never stops, so the stack fills up
    }

    public static void main(String[] args) {
        try {
            Integer.parseInt("abc");
        } catch (NumberFormatException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

        // Caught here only for demonstration
        try {
            recurse();
        } catch (StackOverflowError e) {
            System.out.println("Error caught: " + e.getClass().getSimpleName());
        }
        System.out.println("Program continues.");
    }
}
