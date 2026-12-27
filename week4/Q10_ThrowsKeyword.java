package workshop4;

import java.io.FileReader;
import java.io.IOException;

public class Q10_ThrowsKeyword {
    static void readFile(String name) throws IOException {
        try (FileReader reader = new FileReader(name)) {
            System.out.println("First character: " + (char) reader.read());
        }
    }

    public static void main(String[] args) {
        try {
            readFile("missing.txt");
        } catch (IOException e) {
            System.out.println("Handled in main: " + e.getMessage());
        }
    }
}
