package workshop4;

public class Q08_NestedTry {
    public static void main(String[] args) {
        try {
            int[] a = {10, 20, 30};
            try {
                System.out.println(a[0] / 0);
            } catch (ArithmeticException e) {
                System.out.println("Inner catch: division by zero");
            }
            System.out.println(a[10]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Outer catch: invalid array index");
        }
    }
}
