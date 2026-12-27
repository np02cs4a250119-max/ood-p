package workshop4;

public class Q04_MultipleInOneTry {
    static void test(int choice) {
        try {
            if (choice == 1) {
                System.out.println(5 / 0);
            } else if (choice == 2) {
                int[] a = new int[3];
                System.out.println(a[5]);
            } else {
                String s = null;
                System.out.println(s.length());
            }
        } catch (ArithmeticException e) {
            System.out.println("ArithmeticException handled");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException handled");
        } catch (NullPointerException e) {
            System.out.println("NullPointerException handled");
        }
    }

    public static void main(String[] args) {
        // Only the first exception in a try block is thrown, so test each case
        for (int i = 1; i <= 3; i++) {
            test(i);
        }
    }
}
