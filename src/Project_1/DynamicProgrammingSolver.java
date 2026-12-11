package Project_1;

import java.util.List;

// DYNAMIC PROGRAMMING: builds a table of best answers for smaller problems.
// dp[i][w] = best value using only the first i items with a bag of size w.
// Always optimal. Time and memory: O(n * capacity).
public class DynamicProgrammingSolver {

    public Result solve(List<Item> items, int capacity) {
        long start = System.nanoTime();
        int n = items.size();
        int[][] dp = new int[n + 1][capacity + 1];

        // Fill the table row by row.
        for (int i = 1; i <= n; i++) {
            Item item = items.get(i - 1);
            for (int w = 0; w <= capacity; w++) {
                dp[i][w] = dp[i - 1][w];                 // option 1: skip the item
                if (item.getWeight() <= w) {             // option 2: take it (if it fits)
                    int take = item.getValue() + dp[i - 1][w - item.getWeight()];
                    dp[i][w] = Math.max(dp[i][w], take); // keep the better option
                }
            }
        }

        // Go backwards through the table to find which items were taken.
        int w = capacity;
        int totalWeight = 0;
        int count = 0;
        List<Item> chosen = new java.util.ArrayList<>();
        for (int i = n; i >= 1; i--) {
            if (dp[i][w] != dp[i - 1][w]) {  // value changed, so item i was taken
                Item item = items.get(i - 1);
                w -= item.getWeight();
                totalWeight += item.getWeight();
                count++;
                chosen.add(item);
            }
        }

        double timeMs = (System.nanoTime() - start) / 1_000_000.0;
        Result r = new Result("Dynamic Programming", dp[n][capacity], totalWeight, count, timeMs);
        java.util.Collections.reverse(chosen);
        r.chosenItems = chosen;
        return r;
    }
}
