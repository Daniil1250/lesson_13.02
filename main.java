import java.util.*;
import java.lang.*;
import java.io.*;

public class Main {
    
    public static long measureTime(Runnable runnable) {
        long startTime = System.nanoTime();
        runnable.run();
        long endTime = System.nanoTime();
        
        return (endTime - startTime) / 1_000_000;
    }
    
    public static double measureAverageTime(Runnable runnable, int iterations) {
        long totalTime = 0;
        
        for (int i = 0; i < iterations; i++) {
            totalTime += measureTime(runnable);
        }
        
        return (double) totalTime / iterations;
    }
    
    public static void compare(String name1, Runnable algo1,
                                String name2, Runnable algo2, int iterations) {
        System.out.println("\n Сравнение: " + name1 + " vs " + name2);
        System.out.println("=".repeat(50));
        
        double time1 = measureAverageTime(algo1, iterations);
        double time2 = measureAverageTime(algo2, iterations);
        
        System.out.printf("%s: %.3f мс\n", name1, time1);
        System.out.printf("%s: %.3f мс\n", name2, time2);
        
        if (time1 < time2) {
            System.out.printf("%s быстрее в %.2f раз\n",
                name1, time2 / time1);
        } else {
            System.out.printf("%s быстрее в %.2f раз\n",
                name2, time1 / time2);
        }
    }
    
    public static void main(String[] args) {
        System.out.println("тестирование производите");
        System.out.println("=".repeat(60));
        
   
        testCollections();
        
       
        testStrings();
    }
    
    public static void testCollections() {
        System.out.println("\n тест: ArrayList и LinkedList");
        
        int size = 100_000;
        
     
        compare(
            "ArrayList.add",
            () -> {
                List<Integer> list = new ArrayList<>();
                for (int i = 0; i < size; i++) {
                    list.add(i);
                }
            },
            "LinkedList.add",
            () -> {
                List<Integer> list = new LinkedList<>();
                for (int i = 0; i < size; i++) {
                    list.add(i);
                }
            },
            5
        );
        
     
        List<Integer> arrayList = new ArrayList<>();
        List<Integer> linkedList = new LinkedList<>();
        for (int i = 0; i < size; i++) {
            arrayList.add(i);
            linkedList.add(i);
        }
        
        Random rand = new Random(42);
        
        compare(
            "ArrayList.get",
            () -> {
                int index = rand.nextInt(size);
                Integer val = arrayList.get(index);
            },
            "LinkedList.get",
            () -> {
                int index = rand.nextInt(size);
                Integer val = linkedList.get(index);
            },
            1000
        );
    }
    
    public static void testStrings() {
            System.out.println("\n тест: String и StringBuilder");
        
        int iterations = 50_000;
        
        compare(
            "String +=",
            () -> {
                String result = "";
                for (int i = 0; i < iterations; i++) {
                    result += i;
                }
            },
            "StringBuilder.append",
            () -> {
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < iterations; i++) {
                    sb.append(i);
                }
            },
            3
        );
    }
}
