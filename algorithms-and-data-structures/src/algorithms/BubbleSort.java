package algorithms;

import java.io.*;
import java.util.*;

public class BubbleSort {

    public static void main(String[] args) {
        String filePath = "worldcities.csv";
        List<Double> latitudes = loadLatitudes(filePath);

        // Begrens til 500 for test
        latitudes = latitudes.subList(0, Math.min(500, latitudes.size()));
        System.out.println("Antall latitudes brukt i testen: " + latitudes.size());

        // Ikke-optimalisert Bubble Sort
        List<Double> basicList = new ArrayList<>(latitudes);
        long startBasic = System.nanoTime();
        bubbleSortBasic(basicList);
        long endBasic = System.nanoTime();
        System.out.println("Første 10 (basic bubble sort): " + basicList.subList(0, 10));
        System.out.printf("Basic sort runtime: %.6f sekunder\n", (endBasic - startBasic) / 1_000_000_000.0);

        // Optimalisert Bubble Sort
        List<Double> optimizedList = new ArrayList<>(latitudes);
        long startOpt = System.nanoTime();
        bubbleSortOptimized(optimizedList);
        long endOpt = System.nanoTime();
        System.out.println("Første 10 (optimized bubble sort): " + optimizedList.subList(0, 10));
        System.out.printf("Optimized sort runtime: %.6f sekunder\n", (endOpt - startOpt) / 1_000_000_000.0);
    }

    // Laster inn unike breddegrader
    private static List<Double> loadLatitudes(String filePath) {
        List<Double> latitudes = new ArrayList<>();
        Set<Double> seen = new HashSet<>();
        int errors = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            br.readLine(); // hopp over header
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
                        errors++;
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Feil ved lesing: " + e.getMessage());
        }

        if (errors > 0) {
            System.out.println("Antall linjer med parsing-feil: " + errors);
        }

        return latitudes;
    }

    // Ikke-optimalisert bubble sort
    private static void bubbleSortBasic(List<Double> arr) {
        int n = arr.size();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n - 1; j++) {
                if (arr.get(j) > arr.get(j + 1)) {
                    Collections.swap(arr, j, j + 1);
                }
            }
        }
    }

    // Optimalisert bubble sort
    private static void bubbleSortOptimized(List<Double> arr) {
        int n = arr.size();
        for (int i = 0; i < n; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (arr.get(j) > arr.get(j + 1)) {
                    Collections.swap(arr, j, j + 1);
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
    }
}
