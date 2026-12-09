package Project_1;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        DatasetGenerator generator = new DatasetGenerator(20261216L);

        DynamicProgrammingSolver dpSolver = new DynamicProgrammingSolver();
        GreedySolver greedySolver = new GreedySolver();
        DivideAndConquerSolver dcSolver = new DivideAndConquerSolver();

        // Test Dataset_1 (20-30 items)
        List<Item> dataset1 = generator.generateDataset1();
        int capacity1 = generator.calculateCapacity(dataset1, 0.45);
        System.out.println("=== DATASET_1 (Items: " + dataset1.size() + ", Capacity: " + capacity1 + ") ===");

        OptimizationResult dp1 = dpSolver.solve(dataset1, capacity1);
        OptimizationResult greedy1 = greedySolver.solve(dataset1, capacity1);

        printResult(dp1);
        printResult(greedy1);
        
        
        // We were trying solve with dcsolver but it's taking a lot of time. So we are using try catch if time past 1 minute we throw timeout error.
        try {
            long deadline1 = System.currentTimeMillis() + 60_000L;
            OptimizationResult dc1 = dcSolver.solveWithDeadline(dataset1, capacity1, deadline1);
            printResult(dc1);
        } catch (RuntimeException e) {
            System.out.println("Divide and Conquer Error: " + e.getMessage());
        }

        System.out.println();

        // Test Dataset_2 (150-300 items)
        List<Item> dataset2 = generator.generateDataset2();
        int capacity2 = generator.calculateCapacity(dataset2, 0.45);
        System.out.println("=== DATASET_2 (Items: " + dataset2.size() + ", Capacity: " + capacity2 + ") ===");

        OptimizationResult dp2 = dpSolver.solve(dataset2, capacity2);
        OptimizationResult greedy2 = greedySolver.solve(dataset2, capacity2);

        printResult(dp2);
        printResult(greedy2);

        try {
            long deadline2 = System.currentTimeMillis() + 60_000L;
            OptimizationResult dc2 = dcSolver.solveWithDeadline(dataset2, capacity2, deadline2);
            printResult(dc2);
        } catch (RuntimeException e) {
            System.out.println("Divide and Conquer Error: " + e.getMessage());
        }
    }

    private static void printResult(OptimizationResult result) {
        System.out.println(
                result.getAlgorithmName()
                        + " | Value: " + result.getTotalValue()
                        + " | Selected Items: " + result.getSelectedItemCount()
                        + " | Time (ms): " + result.getExecutionTimeMillis()
        );
    }
}