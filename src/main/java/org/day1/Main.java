package org.day1;

import java.net.URISyntaxException;
import java.util.List;

public class Main {
    public static void main(String[] args) throws URISyntaxException {

        // day 1 - task 1
        InventoryAnalyser inventoryAnalyser = new InventoryAnalyser("input-1.txt");
        List<Integer> mostCommonIds = inventoryAnalyser.getMostCommonIds(3);

        Integer reduce = mostCommonIds.stream().reduce(1, (a, b) -> a * b);
        System.out.println(reduce);

        // day 1 - task 2
        List<Integer> leastCommonIds = inventoryAnalyser.getLeastCommonIds(3);
        Integer reduce2 = leastCommonIds.stream().reduce(1, (a, b) -> a * b);
        System.out.println(reduce2);
    }
}