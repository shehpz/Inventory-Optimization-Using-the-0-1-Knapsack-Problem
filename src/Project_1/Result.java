package Project_1;

// Stores what a solver found, so Main can print it in the same way for every algorithm.
public class Result {
    String algorithm;   // name of the algorithm
    int totalValue;     // sum of the values of the chosen items
    int totalWeight;    // sum of the weights of the chosen items
    int itemCount;      // how many items were chosen
    double timeMs;      // running time in milliseconds
    java.util.List<Item> chosenItems = new java.util.ArrayList<>(); // which items were chosen

    public void printChosen() {
        System.out.println(algorithm + " chosen items:");
        for (Item item : chosenItems) {
            System.out.println("  ID: " + item.getId() + " | Name: " + item.getName() + " | Weight: " + item.getWeight()
                    + " | Value: " + item.getValue()
                    + " | Ratio: " + String.format("%.2f", item.getRatio()));
        }
    }

    public Result(String algorithm, int totalValue, int totalWeight, int itemCount, double timeMs) {
        this.algorithm = algorithm;
        this.totalValue = totalValue;
        this.totalWeight = totalWeight;
        this.itemCount = itemCount;
        this.timeMs = timeMs;
    }

    public void print() {
        System.out.println(algorithm + " | Value: " + totalValue + " | Weight: " + totalWeight
                + " | Items: " + itemCount + " | Time (ms): " + timeMs);
    }
}
