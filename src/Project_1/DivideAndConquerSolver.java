package Project_1;


import java.util.*;


public class DivideAndConquerSolver {

    private static class BranchResult {
        final int value;
        final int weight;
        final List<Item> items;

        BranchResult(int value, int weight, List<Item> items) {
            this.value = value;
            this.weight = weight;
            this.items = items;
        }
    }

    public OptimizationResult solve(List<Item> items, int capacity) {
        // Default 60 seconds timeout if called without an explicit deadline
        return solveWithDeadline(items, capacity, System.currentTimeMillis() + 60_000L);
    }

    public OptimizationResult solveWithDeadline(List<Item> items, int capacity, long deadlineMillis) {
        long startTime = System.nanoTime();

        if (items == null || items.isEmpty() || capacity <= 0) {
            long elapsed = System.nanoTime() - startTime;
            return new OptimizationResult(
                    "Divide and Conquer",
                    0,
                    0,
                    Collections.emptyList(),
                    elapsed
            );
        }

        BranchResult best = solveRecursive(items, 0, capacity, deadlineMillis);
        List<Item> selectedItems = new ArrayList<>(best.items);
        Collections.reverse(selectedItems);

        long elapsed = System.nanoTime() - startTime;

        return new OptimizationResult(
                "Divide and Conquer",
                best.value,
                best.weight,
                selectedItems,
                elapsed
        );
    }

    private BranchResult solveRecursive(List<Item> items, int index, int remainingCapacity, long deadlineMillis) {
        if (System.currentTimeMillis() > deadlineMillis) {
            throw new RuntimeException("Divide and Conquer timeout: exceeded 1 minute limit.");
        }

        if (index >= items.size() || remainingCapacity <= 0) {
            return new BranchResult(0, 0, new ArrayList<>());
        }

        // Exclude current item
        BranchResult excludeBranch = solveRecursive(items, index + 1, remainingCapacity, deadlineMillis);

        Item currentItem = items.get(index);
        if (currentItem.getWeight() > remainingCapacity) {
            return excludeBranch;
        }

        // Include current item
        BranchResult includeSubproblem = solveRecursive(items, index + 1, remainingCapacity - currentItem.getWeight(), deadlineMillis);
        List<Item> includedItems = new ArrayList<>(includeSubproblem.items);
        includedItems.add(currentItem);

        BranchResult includeBranch = new BranchResult(
                currentItem.getValue() + includeSubproblem.value,
                currentItem.getWeight() + includeSubproblem.weight,
                includedItems
        );

        // Combine results by picking the higher total value
        if (includeBranch.value > excludeBranch.value) {
            return includeBranch;
        }
        return excludeBranch;
    }
}