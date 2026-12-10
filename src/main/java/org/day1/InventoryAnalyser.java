package org.day1;

import java.io.File;
import java.io.FileNotFoundException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.*;

public class InventoryAnalyser {

    private String filename;
    private Map<Integer, Integer> idFrequencyMap = new HashMap<>();

    public InventoryAnalyser(String filename) throws URISyntaxException {
        this.filename = filename;
        readIdCountFromFile();
    }

    private void readIdCountFromFile()  {
        URL fileUrl = getClass().getResource(filename);

        File inFile;
        try {
            inFile = new File(fileUrl.toURI());
        } catch (URISyntaxException e) {
            System.out.println("Invalid file path: " + e.getMessage());
            return;
        }

        try {
            Scanner myScanner = new Scanner(inFile);
            while (myScanner.hasNextLine()){
                Integer currentId = Integer.valueOf(myScanner.nextLine());
                if (idFrequencyMap.containsKey(currentId)) {
                    idFrequencyMap.put(currentId, idFrequencyMap.get(currentId) + 1);
                } else {
                    idFrequencyMap.put(currentId, 1);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        }
    }

    public List<Integer> getMostCommonIds(int numberOfMostCommonToReturn) {
        List<Integer> mostCommonIds = new ArrayList<>();
        idFrequencyMap.entrySet().stream()
                .sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed())
                .limit(numberOfMostCommonToReturn)
                .forEach(entry -> mostCommonIds.add(entry.getKey()));
        return mostCommonIds;
    }

    public List<Integer> getLeastCommonIds(int numberOfLeastCommonToReturn) {
        List<Integer> leastCommonIds = new ArrayList<>();
        idFrequencyMap.entrySet().stream()
                .sorted(Map.Entry.<Integer, Integer>comparingByValue())
                .limit(numberOfLeastCommonToReturn)
                .forEach(entry -> leastCommonIds.add(entry.getKey()));
        return leastCommonIds;
    }
}