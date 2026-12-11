package org.day2;

import java.io.File;
import java.io.FileNotFoundException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.*;
import java.util.stream.Collectors;

public class DistanceCalculator {
    private static final List<String> ORDER = Arrays.asList("r", "o", "y", "g", "b", "v");
    private static final List<String> BEST_ORDER = Arrays.asList("r", "v", "b", "g", "y", "o");
    private List<String> splitInputPath;

    public DistanceCalculator(String filename) {
        URL fileURL = getClass().getResource(filename);
        File inFile;
        try {
            inFile = new File(fileURL.toURI());
        } catch (URISyntaxException e) {
            System.out.println("Invalid file path: " + e.getMessage());
            return;
        }

        try {
            Scanner myScanner = new Scanner(inFile) ;

            String fileLines = "";
            // read each line
            while(myScanner.hasNextLine()) {
                fileLines += myScanner.nextLine();
            }

            // separate file content into a list of characters
            splitInputPath = Arrays.stream(fileLines.split("")).collect(Collectors.toList());


        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        }
    }

    public int getTotalDistance() {
        int totalDistance = 0;

        // distance to starting point
        totalDistance += getDistanceBetweenTwoFlags("r", splitInputPath.get(0));

        for (int i = 0; i < splitInputPath.size() - 1; i++) {
            totalDistance += getDistanceBetweenTwoFlags(splitInputPath.get(i), splitInputPath.get(i + 1));
        }
        return totalDistance;
    }

    private int getDistanceBetweenTwoFlags(String currentFlag, String nextFlag) {
        // return 0 for unexpected flag
        if (!ORDER.contains(currentFlag) || !ORDER.contains(nextFlag)) {
            return 0;
        }

        // return full length if traversing back to same flag
        if (currentFlag.equals(nextFlag)) {
            return ORDER.size();
        }

        // get distance between two flags
        int distanceBetweenFlags = ORDER.indexOf(nextFlag) - ORDER.indexOf(currentFlag);

        // if wrapping back round to start, i.e. negative distance, add to full length to get distance
        if (distanceBetweenFlags < 0) {
            distanceBetweenFlags = ORDER.size() + distanceBetweenFlags;
        }
        return distanceBetweenFlags;
    }

    public void sortByFlag() {
        splitInputPath.sort(Comparator.comparingInt(BEST_ORDER::indexOf));
    }
}
