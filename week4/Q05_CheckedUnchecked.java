package workshop4;

import java.io.FileReader;
import java.io.IOException;

public class Q05_CheckedUnchecked {
    public static void main(String[] args) {
        // Checked: the compiler forces us to catch or declare it
        try {
            new FileReader("missing.txt").close();
        } catch (IOException e) {
            System.out.println("Checked: " + e.getClass().getSimpleName());
        }

        // Unchecked: the compiler does not force handling
        try {
            Object o = "text";
            Integer n = (Integer) o;
            System.out.println(n);
        } catch (ClassCastException e) {
            System.out.println("Unchecked: " + e.getClass().getSimpleName());
        }
    }
}
