package org.day2;

import java.net.URISyntaxException;

public class Main {
    public static void main(String[] args) {

        // day 2 - task 1
        DistanceCalculator distanceCalculator = new DistanceCalculator("input-1.txt");
        int totalDistance = distanceCalculator.getTotalDistance();
        System.out.println(totalDistance);

        // day 2 - task 2
        distanceCalculator.sortByFlag();
        totalDistance = distanceCalculator.getTotalDistance();
        System.out.println(totalDistance);

    }
}