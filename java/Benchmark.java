import java.util.*;
import java.util.concurrent.*;
import com.google.gson.Gson;

public class Benchmark {
    public static void main(String[] args) throws Exception {
        mathComputation();
        stringConcat();
        jsonParseWrite();
        concurrencyTest();
    }

    static void mathComputation() {
        long start = System.nanoTime();
        double sum = 0;
        for (int i = 1; i <= 10_000_000; i++) {
            sum += Math.sqrt(i) * Math.sin(i);
        }
        long elapsed = (System.nanoTime() - start) / 1_000;
        System.out.println("Java Math took: " + elapsed + " µs, result=" + sum);
    }

    static void stringConcat() {
        long start = System.nanoTime();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 1_000_000; i++) {
            sb.append("a");
        }
        long elapsed = (System.nanoTime() - start) / 1_000;
        System.out.println("Java String concat took: " + elapsed + " µs, length=" + sb.length());
    }

    static void jsonParseWrite() {
        long start = System.nanoTime();
        Gson gson = new Gson();
        List<Map<String, Object>> data = new ArrayList<>();
        for (int i = 0; i < 100_000; i++) {
            Map<String, Object> obj = new HashMap<>();
            obj.put("id", i);
            obj.put("name", "Item" + i);
            data.add(obj);
        }
        String json = gson.toJson(data);
        List<?> parsed = gson.fromJson(json, List.class);
        long elapsed = (System.nanoTime() - start) / 1_000;
        System.out.println("Java JSON parse/write took: " + elapsed + " µs, size=" + parsed.size());
    }

    static void concurrencyTest() throws Exception {
        long start = System.nanoTime();
        ExecutorService pool = Executors.newFixedThreadPool(8);
        List<Callable<Double>> tasks = new ArrayList<>();
        for (int i = 0; i < 1000; i++) {
            tasks.add(() -> Math.sqrt(Math.random() * 1_000_000));
        }
        pool.invokeAll(tasks);
        pool.shutdown();
        long elapsed = (System.nanoTime() - start) / 1_000;
        System.out.println("Java concurrency took: " + elapsed + " µs");
    }
}