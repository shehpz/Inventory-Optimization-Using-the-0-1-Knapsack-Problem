package Project_1;

import java.util.ArrayList;
import java.util.List;

// GREEDY: always take the item with the best value/weight ratio that still fits.
// Very fast (O(n log n)) but the answer is NOT always optimal.
public class GreedySolver {

    public Result solve(List<Item> items, int capacity) {
        long start = System.nanoTime();

        // Sort a copy so the original list stays unchanged (best ratio first).
        List<Item> sorted = new ArrayList<>(items);
        sorted.sort((a, b) -> Double.compare(b.getRatio(), a.getRatio()));

        int totalValue = 0;
        int totalWeight = 0;
        int count = 0;
        List<Item> chosen = new ArrayList<>();

        // Walk through the sorted list and take every item that still fits.
        for (Item item : sorted) {
            if (totalWeight + item.getWeight() <= capacity) {
                totalWeight += item.getWeight();
                totalValue += item.getValue();
                count++;
                chosen.add(item);
            }
        }

        double timeMs = (System.nanoTime() - start) / 1_000_000.0;
        Result r = new Result("Greedy", totalValue, totalWeight, count, timeMs);
        r.chosenItems = chosen;
        return r;
    }
}
