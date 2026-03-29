package bites.examples;

import java.util.HashMap;

public class ScratchPad {
    public static void main(String[] args) {
        HashMap<String, Integer[]> scores = new HashMap<String, Integer[]>();
        scores.put("No Ideas", new Integer[] {5, 6, 8, 20});
        scores.put("Working Hard or Hardly Working", new Integer[] {11, 4, 16, 2});
        scores.put("Clever Clogs", new Integer[] {7, 19, 2, 6});
        System.out.println(scores.get("No Ideas")[2]);
    }
}
