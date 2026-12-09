package Project_1;
import java.util.*;

public class GreedySolver {
	public OptimizationResult solve(List<Item> items, int capacity) {
        long startTime = System.nanoTime();

        if (items == null || items.isEmpty() || capacity <= 0) {
            long elapsed = System.nanoTime() - startTime;
            return new OptimizationResult(
                    "Greedy (Value/Weight)",
                    0,
                    0,
                    Collections.emptyList(),
                    elapsed
            );
        }

        List<Item> sortedItems = new ArrayList<>(items);
        sortedItems.sort(Comparator.comparingDouble(Item::getValueToWeightRatio).reversed()
                        .thenComparing(Comparator.comparingInt(Item::getValue).reversed())
                        .thenComparingInt(Item::getWeight)
        );

        List<Item> selectedItems = new ArrayList<>();
        int remainingCapacity = capacity;
        int totalValue = 0;
        int totalWeight = 0;

        for (Item item : sortedItems) {
            if (item.getWeight() <= remainingCapacity) {
                selectedItems.add(item);
                remainingCapacity -= item.getWeight();
                totalValue += item.getValue();
                totalWeight += item.getWeight();
            }
        }

        long elapsed = System.nanoTime() - startTime;

        return new OptimizationResult(
                "Greedy (Value/Weight)",
                totalValue,
                totalWeight,
                selectedItems,
                elapsed
        );
    }
}
