package org.day2;

import java.net.URISyntaxException;
import java.util.List;

public class Main {
    public static void main(String[] args) throws URISyntaxException {

        // day 2 - task 1
        DistanceCalculator distanceCalculator = new DistanceCalculator("input-1.txt");
        int totalDistance = distanceCalculator.getTotalDistance();
        System.out.println(totalDistance);

    }
}