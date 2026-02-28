package java;

public class Loop {
    public static void main(String[] args) {
        long start = System.nanoTime();

        for (int i = 1; i <= 1000; i++) {
            // loop body
        }

        long end = System.nanoTime();
        double elapsedMs = (end - start) / 1_000_000.0;
        System.out.println("Java loop took: " + elapsedMs + " ms");
    }
}
