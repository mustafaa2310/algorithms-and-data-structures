package algorithms;

import java.io.*;
import java.util.*;

public class InsertionSort {

    public static void main(String[] args) {
        String filePath = "worldcities.csv";

        // Load unique latitudes from CSV
        List<Double> latitudes = loadUniqueLatitudes(filePath);
        System.out.println("Antall unike breddegrader: " + latitudes.size());

        // Best case: already sorted
        List<Double> sortedLatitudes = new ArrayList<>(latitudes);
        Collections.sort(sortedLatitudes); // simulate sorted list

        long startBest = System.currentTimeMillis();
        insertionSort(new ArrayList<>(sortedLatitudes)); // sort copy
        long endBest = System.currentTimeMillis();
        System.out.printf("Best case runtime: %.6f sekunder%n", (endBest - startBest) / 1000.0);

        // Average case: shuffled
        List<Double> randomLatitudes = new ArrayList<>(latitudes);
        Collections.shuffle(randomLatitudes);

        long startAvg = System.currentTimeMillis();
        insertionSort(randomLatitudes);
        long endAvg = System.currentTimeMillis();
        System.out.printf("Average case runtime: %.6f sekunder%n", (endAvg - startAvg) / 1000.0);
    }

    // Load unique latitude values from CSV
    private static List<Double> loadUniqueLatitudes(String filePath) {
        Set<Double> latitudeSet = new HashSet<>();
        List<Double> latitudes = new ArrayList<>();
        int parseErrors = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            br.readLine(); // skip header

            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",(?=([^\"]*\"[^\"]*\")*[^\"]*$)");
                if (parts.length > 2) {
                    try {
                        String latRaw = parts[2].replace("\"", "").trim();
                        double lat = Double.parseDouble(latRaw);
                        if (latitudeSet.add(lat)) {
                            latitudes.add(lat);
                        }
                    } catch (NumberFormatException e) {
                        parseErrors++;
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Feil ved lesing av fil: " + e.getMessage());
        }

        if (parseErrors > 0) {
            System.out.println("Antall linjer med parse-feil: " + parseErrors);
        }

        return latitudes;
    }

    // Insertion sort algorithm
    private static void insertionSort(List<Double> arr) {
        for (int i = 1; i < arr.size(); i++) {
            double key = arr.get(i);
            int j = i - 1;
            while (j >= 0 && arr.get(j) > key) {
                arr.set(j + 1, arr.get(j));
                j--;
            }
            arr.set(j + 1, key);
        }
    }
}
