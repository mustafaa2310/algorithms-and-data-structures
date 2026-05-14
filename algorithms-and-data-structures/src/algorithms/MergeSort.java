package algorithms;

import java.io.*;
        import java.util.*;

public class MergeSort {

    public static void main(String[] args) {
        String filePath = "worldcities.csv";

        // Load unique latitude values from file
        List<Double> latitudes = loadLatitudes(filePath);
        System.out.println("Number of unique latitudes loaded: " + latitudes.size());

        // Print first few unsorted values
        System.out.println("First 10 latitudes (unsorted): " + latitudes.subList(0, Math.min(10, latitudes.size())));

        // Sort with MergeSort
        List<Double> mergeSorted = new ArrayList<>(latitudes);
        long startTime = System.currentTimeMillis();
        int mergeCount = mergeSort(mergeSorted, 0, mergeSorted.size() - 1);
        long endTime = System.currentTimeMillis();

        System.out.println("\nMergeSort completed.");
        System.out.println("Merge operations (MergeSort): " + mergeCount);
        System.out.println("Time taken: " + (endTime - startTime) + " ms");
        System.out.println("Is list sorted? " + isSorted(mergeSorted));

        // Compare result with Java's built-in sort
        List<Double> javaSorted = new ArrayList<>(latitudes);
        Collections.sort(javaSorted);
        System.out.println("MergeSort equals Collections.sort()? " + mergeSorted.equals(javaSorted));

        // Shuffle and sort again
        Collections.shuffle(mergeSorted);
        long reshuffleStart = System.currentTimeMillis();
        int reshuffledCount = mergeSort(mergeSorted, 0, mergeSorted.size() - 1);
        long reshuffleEnd = System.currentTimeMillis();

        System.out.println("\nAfter shuffling:");
        System.out.println("Merge operations (reshuffled): " + reshuffledCount);
        System.out.println("Time taken: " + (reshuffleEnd - reshuffleStart) + " ms");
        System.out.println("Is list sorted again? " + isSorted(mergeSorted));
    }

    // Load unique latitudes from CSV file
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
                        double lat = Double.parseDouble(rawLat);
                        if (seen.add(lat)) {
                            latitudes.add(lat);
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
            System.out.println("Parsing errors: " + parseErrors);
        }

        return latitudes;
    }

    // MergeSort algorithm (counts merges)
    private static int mergeSort(List<Double> list, int left, int right) {
        if (left >= right) return 0;

        int mid = left + (right - left) / 2;
        int count = 0;

        count += mergeSort(list, left, mid);
        count += mergeSort(list, mid + 1, right);
        count += merge(list, left, mid, right);

        return count;
    }

    // Merge step
    private static int merge(List<Double> list, int left, int mid, int right) {
        List<Double> temp = new ArrayList<>();
        int i = left, j = mid + 1;

        while (i <= mid && j <= right) {
            if (list.get(i) <= list.get(j)) {
                temp.add(list.get(i++));
            } else {
                temp.add(list.get(j++));
            }
        }

        while (i <= mid) temp.add(list.get(i++));
        while (j <= right) temp.add(list.get(j++));

        for (int k = 0; k < temp.size(); k++) {
            list.set(left + k, temp.get(k));
        }

        return 1;
    }

    // Check if list is sorted
    private static boolean isSorted(List<Double> list) {
        for (int i = 1; i < list.size(); i++) {
            if (list.get(i - 1) > list.get(i)) return false;
        }
        return true;
    }
}
