package Project_1;

import java.util.List;

// DIVIDE AND CONQUER (brute force recursion): for each item, split the problem in two:
//   1) do not take the item   2) take the item
// and return the better of the two. Always optimal, but O(2^n), so it is very slow
// for big inputs. That is why we stop it after a time limit.
public class DivideAndConquerSolver {

    private long deadline;       // time (in ms) after which we give up
    private boolean timedOut;    // becomes true if we ran out of time

    // Returns null if the time limit was exceeded.
    public Result solve(List<Item> items, int capacity, long timeLimitMs) {
        long start = System.nanoTime();
        deadline = System.currentTimeMillis() + timeLimitMs;
        timedOut = false;

        int bestValue = bestValue(items, 0, capacity);
        if (timedOut) {
            return null;
        }

        double timeMs = (System.nanoTime() - start) / 1_000_000.0;
        // This version only computes the best value (not which items were chosen).
        Result r = new Result("Divide and Conquer", bestValue, -1, -1, timeMs);

        // Find which items were chosen (not included in the measured time).
        deadline = Long.MAX_VALUE;
        int remaining = capacity;
        int currentBest = bestValue;
        int totalWeight = 0;
        for (int i = 0; i < items.size(); i++) {
            if (bestValue(items, i + 1, remaining) == currentBest) {
                continue; // skipping item i still gives the best value
            }
            Item item = items.get(i);
            r.chosenItems.add(item);
            remaining -= item.getWeight();
            totalWeight += item.getWeight();
            currentBest -= item.getValue();
        }
        r.totalWeight = totalWeight;
        r.itemCount = r.chosenItems.size();
        return r;
    }

    // Best value we can get from items[index..end] with the given free capacity.
    private int bestValue(List<Item> items, int index, int capacity) {
        if (System.currentTimeMillis() > deadline) {
            timedOut = true;
            return 0;
        }
        // Base case: no items left.
        if (index == items.size()) {
            return 0;
        }

        // Sub-problem 1: skip this item.
        int skip = bestValue(items, index + 1, capacity);

        // Sub-problem 2: take this item (only if it fits).
        Item item = items.get(index);
        if (item.getWeight() > capacity) {
            return skip;
        }
        int take = item.getValue() + bestValue(items, index + 1, capacity - item.getWeight());

        // Combine: choose the better answer.
        return Math.max(skip, take);
    }
}
