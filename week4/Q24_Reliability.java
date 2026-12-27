package workshop4;

public class Q24_Reliability {
    public static void main(String[] args) {
        String[] records = {"100", "250", "oops", "75"};
        int total = 0;
        int skipped = 0;

        // One bad record does not stop the whole program
        for (String record : records) {
            try {
                total += Integer.parseInt(record);
            } catch (NumberFormatException e) {
                skipped++;
                System.out.println("Skipping bad record: " + record);
            } finally {
                System.out.println("Processed: " + record);
            }
        }
        System.out.println("Total = " + total + ", skipped = " + skipped);
    }
}
