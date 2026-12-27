package workshop4;

public class Q12_FinallyWithReturn {
    static int fromTry() {
        try {
            return 1;
        } finally {
            System.out.println("finally runs although try has return");
        }
    }

    static int fromCatch() {
        try {
            throw new RuntimeException();
        } catch (RuntimeException e) {
            return 2;
        } finally {
            System.out.println("finally runs although catch has return");
        }
    }

    public static void main(String[] args) {
        System.out.println("Returned " + fromTry());
        System.out.println("Returned " + fromCatch());
    }
}
