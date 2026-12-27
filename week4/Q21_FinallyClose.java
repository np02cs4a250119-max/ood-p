package workshop4;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Q21_FinallyClose {
    public static void main(String[] args) {
        BufferedReader br = null;
        try {
            br = new BufferedReader(new FileReader("data.txt"));
            System.out.println(br.readLine());
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            // A database Connection is closed the same way
            if (br != null) {
                try {
                    br.close();
                    System.out.println("File closed in finally");
                } catch (IOException e) {
                    System.out.println("Could not close file");
                }
            }
        }
    }
}
