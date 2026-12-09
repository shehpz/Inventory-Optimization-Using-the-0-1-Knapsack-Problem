package Project_1;
import java.util.*;


public class DynamicProgrammingSolver {
	public OptimizationResult solve(List<Item> items, int capacity) {
        long startTime = System.nanoTime();

        if (items == null || items.isEmpty() || capacity <= 0) {
            long elapsed = System.nanoTime() - startTime;
            return new OptimizationResult(
                    "Dynamic Programming",
                    0,
                    0,
                    Collections.emptyList(),
                    elapsed
            );
        }

        int n = items.size();
        int[][] dp = new int[n + 1][capacity + 1];

        for (int i = 1; i <= n; i++) {
            Item currentItem = items.get(i - 1);
            int weight = currentItem.getWeight();
            int value = currentItem.getValue();

            for (int w = 0; w <= capacity; w++) {
                if (weight <= w) {
                    int includeValue = value + dp[i - 1][w - weight];
                    int excludeValue = dp[i - 1][w];
                    dp[i][w] = Math.max(includeValue, excludeValue);
                } else {
                    dp[i][w] = dp[i - 1][w];
                }
            }
        }

        List<Item> selectedItems = new ArrayList<>();
        int remainingCapacity = capacity;
        int totalWeight = 0;

        for (int i = n; i >= 1 && remainingCapacity > 0; i--) {
            if (dp[i][remainingCapacity] != dp[i - 1][remainingCapacity]) {
                Item selected = items.get(i - 1);
                selectedItems.add(selected);
                remainingCapacity -= selected.getWeight();
                totalWeight += selected.getWeight();
            }
        }

        Collections.reverse(selectedItems);
        long elapsed = System.nanoTime() - startTime;

        return new OptimizationResult(
                "Dynamic Programming",
                dp[n][capacity],
                totalWeight,
                selectedItems,
                elapsed
        );
    }
}
