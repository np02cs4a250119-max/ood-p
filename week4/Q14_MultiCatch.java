package workshop4;

public class Q14_MultiCatch {
    public static void main(String[] args) {
        String[] inputs = {"abc", "0"};
        for (String input : inputs) {
            try {
                System.out.println(50 / Integer.parseInt(input));
            } catch (NumberFormatException | ArithmeticException e) {
                System.out.println("Caught: " + e.getClass().getSimpleName());
            }
        }
    }
}
