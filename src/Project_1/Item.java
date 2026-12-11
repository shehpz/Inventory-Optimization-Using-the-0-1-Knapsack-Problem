package Project_1;

// One object that can be put into the knapsack.
public class Item {
    private final int id;        // unique item ID
    private final String name;   // item name
    private final int weight;
    private final int value;

    public Item(int id, String name, int weight, int value) {
        this.id = id;
        this.name = name;
        this.weight = weight;
        this.value = value;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getWeight() {
        return weight;
    }

    public int getValue() {
        return value;
    }

    // "Value per kilogram". The greedy algorithm sorts items by this number.
    public double getRatio() {
        return (double) value / weight;
    }
}
