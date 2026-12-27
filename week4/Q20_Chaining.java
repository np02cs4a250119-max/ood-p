package workshop4;

public class Q20_Chaining {
    static void loadData() throws Exception {
        try {
            Integer.parseInt("xyz");
        } catch (NumberFormatException e) {
            throw new Exception("Failed to load data", e); // e is the cause
        }
    }

    public static void main(String[] args) {
        try {
            loadData();
        } catch (Exception e) {
            System.out.println("Message: " + e.getMessage());
            System.out.println("Cause: " + e.getCause());
        }
    }
}
