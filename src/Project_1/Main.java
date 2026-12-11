package Project_1;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

// 0/1 Knapsack project: solve the same problem with three different algorithms
// and compare their value and running time.
public class Main {

    static Random random = new Random(20261216L); // fixed seed = same data every run

    // Creates 'count' random items.
    static List<Item> generateItems(int count, String prefix) {
        List<Item> items = new ArrayList<>();
        for (int i = 1; i <= count; i++) {
            int weight = random.nextInt(25) + 1;       // 1..25
            int value = random.nextInt(141) + 10;      // 10..150
            items.add(new Item(i, prefix + "_Item_" + i, weight, value)); // ID + name
        }
        return items;
    }

    // Capacity = 45% of the total weight of all items.
    static int calculateCapacity(List<Item> items) {
        int total = 0;
        for (Item item : items) {
            total += item.getWeight();
        }
        return (int) (total * 0.45);
    }

    // Returns the quality as a percentage string, e.g. "99.97%".
    static String quality(int value, int optimal) {
        return String.format("%.2f%%", 100.0 * value / optimal);
    }

    // Runs all three algorithms on one dataset and prints the results.
    static void runTest(String title, List<Item> items, boolean showChosen) {
        int capacity = calculateCapacity(items);
        System.out.println("=== " + title + " (Items: " + items.size() + ", Capacity: " + capacity + ") ===");

        Result dp = new DynamicProgrammingSolver().solve(items, capacity);
        dp.print();
        Result greedy = new GreedySolver().solve(items, capacity);
        greedy.print();

        // Divide and Conquer may be too slow, so it has a 1 minute limit.
        Result dc = new DivideAndConquerSolver().solve(items, capacity, 60_000L);
        if (dc == null) {
            System.out.println("Divide and Conquer | Timeout (more than 1 minute)");
        } else {
            dc.print();
        }

        // Solution quality = algorithm value / optimal value (Dynamic Programming is optimal).
        System.out.println("--- Solution quality (compared to optimal) ---");
        System.out.println("Dynamic Programming: " + quality(dp.totalValue, dp.totalValue));
        System.out.println("Greedy: " + quality(greedy.totalValue, dp.totalValue));
        if (dc != null) {
            System.out.println("Divide and Conquer: " + quality(dc.totalValue, dp.totalValue));
        } else {
            System.out.println("Divide and Conquer: N/A (timeout)");
        }
        System.out.println();

        // Separate list: which items each algorithm chose (only for dataset 1).
        if (showChosen) {
            System.out.println("--- Chosen items ---");
            dp.printChosen();
            greedy.printChosen();
            if (dc != null) {
                dc.printChosen();
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        // Dataset 1: small (20-30 items)
        runTest("DATASET 1", generateItems(random.nextInt(11) + 20, "D1"), true);

        // Dataset 2: large (150-300 items)
        runTest("DATASET 2", generateItems(random.nextInt(151) + 150, "D2"), false);
    }
}
