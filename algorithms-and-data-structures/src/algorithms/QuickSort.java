package algorithms;

import java.io.*;
import java.util.*;

public class QuickSort {

    enum PivotStrategy { FIRST, LAST, RANDOM }

    public static void main(String[] args) {
        String filePath = args.length > 0 ? args[0] : "worldcities.csv";

        // Load unique latitudes from file
        List<Double> latitudes = loadLatitudes(filePath);
        System.out.println("Number of unique latitudes loaded: " + latitudes.size());

        // Run QuickSort with all pivot strategies
        for (PivotStrategy strategy : PivotStrategy.values()) {
            List<Double> list = new ArrayList<>(latitudes); // copy original list
            ComparisonCounter counter = new ComparisonCounter();

            long start = System.currentTimeMillis();
            quickSort(list, 0, list.size() - 1, strategy, counter);
            long end = System.currentTimeMillis();

            System.out.println("\nStrategy: " + strategy);
            System.out.println("Comparisons: " + counter.count);
            System.out.println("Time taken: " + (end - start) + " ms");
            System.out.println("Sorted correctly? " + isSorted(list));
        }
    }

    // Recursive QuickSort
    private static void quickSort(List<Double> list, int low, int high, PivotStrategy strategy, ComparisonCounter counter) {
        if (low < high) {
            int pivotIndex = partition(list, low, high, strategy, counter);
            quickSort(list, low, pivotIndex - 1, strategy, counter);
            quickSort(list, pivotIndex + 1, high, strategy, counter);
        }
    }

    // Partition step with pivot strategy
    private static int partition(List<Double> list, int low, int high, PivotStrategy strategy, ComparisonCounter counter) {
        int pivotIndex = switch (strategy) {
            case FIRST -> low;
            case LAST -> high;
            case RANDOM -> low + new Random().nextInt(high - low + 1);
        };

        Collections.swap(list, pivotIndex, high);
        double pivot = list.get(high);

        int i = low - 1;
        for (int j = low; j < high; j++) {
            counter.count++;
            if (list.get(j) <= pivot) {
                i++;
                Collections.swap(list, i, j);
            }
        }
        Collections.swap(list, i + 1, high);
        return i + 1;
    }

    // Track comparisons
    static class ComparisonCounter {
        int count = 0;
    }

    // Check if list is sorted
    private static boolean isSorted(List<Double> list) {
        for (int i = 1; i < list.size(); i++) {
            if (list.get(i - 1) > list.get(i)) return false;
        }
        return true;
    }

    // Load latitudes and ensure uniqueness
    private static List<Double> loadLatitudes(String filePath) {
        List<Double> latitudes = new ArrayList<>();
        Set<Double> seen = new HashSet<>();
        int parseErrors = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            br.readLine(); // Skip header

            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",(?=([^\"]*\"[^\"]*\")*[^\"]*$)");
                if (parts.length > 2) {
                    try {
                        String rawLat = parts[2].replace("\"", "").trim();
                        double latitude = Double.parseDouble(rawLat);
                        if (seen.add(latitude)) {
                            latitudes.add(latitude);
                        }
                    } catch (NumberFormatException e) {
                        parseErrors++;
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }

        if (parseErrors > 0) {
            System.out.println("Lines with parsing errors: " + parseErrors);
        }

        return latitudes;
    }
}

