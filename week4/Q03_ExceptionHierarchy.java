package workshop4;

import java.io.FileNotFoundException;

/*
 * java.lang.Object
 *   +-- Throwable
 *        +-- Error                          (unchecked)
 *        |     +-- OutOfMemoryError
 *        |     +-- StackOverflowError
 *        +-- Exception                      (checked, except RuntimeException)
 *              +-- IOException              (checked)
 *              |     +-- FileNotFoundException
 *              +-- SQLException             (checked)
 *              +-- RuntimeException         (unchecked)
 *                    +-- ArithmeticException
 *                    +-- NullPointerException
 *                    +-- IllegalArgumentException
 *                    |     +-- NumberFormatException
 *                    +-- IndexOutOfBoundsException
 *                          +-- ArrayIndexOutOfBoundsException
 */
public class Q03_ExceptionHierarchy {
    static void printChain(Throwable t) {
        Class<?> c = t.getClass();
        StringBuilder chain = new StringBuilder(c.getSimpleName());
        while (c != Throwable.class) {
            c = c.getSuperclass();
            chain.append(" -> ").append(c.getSimpleName());
        }
        System.out.println(chain);
    }

    public static void main(String[] args) {
        printChain(new ArithmeticException());
        printChain(new ArrayIndexOutOfBoundsException());
        printChain(new NumberFormatException());
        printChain(new FileNotFoundException());
        printChain(new StackOverflowError());
    }
}
