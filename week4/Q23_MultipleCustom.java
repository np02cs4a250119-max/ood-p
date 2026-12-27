package workshop4;

public class Q23_MultipleCustom {
    static class InvalidNameException extends Exception {
        private static final long serialVersionUID = 1L;

        InvalidNameException(String message) {
            super(message);
        }
    }

    static class InvalidMarksException extends Exception {
        private static final long serialVersionUID = 1L;

        InvalidMarksException(String message) {
            super(message);
        }
    }

    static void register(String name, int marks)
            throws InvalidNameException, InvalidMarksException {
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidNameException("Name cannot be empty");
        }
        if (marks < 0 || marks > 100) {
            throw new InvalidMarksException("Marks out of range: " + marks);
        }
        System.out.println("Registered " + name + " with " + marks);
    }

    static void attempt(String name, int marks) {
        try {
            register(name, marks);
        } catch (InvalidNameException e) {
            System.out.println("Name error: " + e.getMessage());
        } catch (InvalidMarksException e) {
            System.out.println("Marks error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        attempt("Ram", 80);
        attempt("", 70);
        attempt("Sita", 150);
    }
}
