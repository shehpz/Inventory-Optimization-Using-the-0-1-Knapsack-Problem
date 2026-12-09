package Project_1;
import java.util.*;

public class DatasetGenerator {
	private final Random random;
	
	public DatasetGenerator(long seed) {
		this.random = new Random(seed);
	}
	
	private int randomBetween(int min, int max) {
        return random.nextInt(max - min + 1) + min;
    }
	
	public List<Item> generateItems(int count, String prefix, int minWeight, int maxWeight, int minValue, int maxValue) {
        if (count <= 0) {
            throw new IllegalArgumentException("Item count must be positive: " + count);
        }
        List<Item> items = new ArrayList<>(count);
        for (int i = 1; i <= count; i++) {
            int weight = randomBetween(minWeight, maxWeight);
            int value = randomBetween(minValue, maxValue);
            items.add(new Item(i, prefix + "_" + i, weight, value));
        }
        return items;
    }
	
	public int calculateCapacity(List<Item> items, double capacityRatio) {
        int totalWeight = 0;
        for (Item item : items) {
            totalWeight += item.getWeight();
        }
        return Math.max(1, (int) Math.round(totalWeight * capacityRatio));
    }
	
	
	public List<Item> generateDataset1() {
        int itemCount = randomBetween(20, 30);
        return generateItems(itemCount, "D1_Item", 1, 25, 10, 150);
    }
	public List<Item> generateDataset2() {
        int itemCount = randomBetween(150, 300);
        return generateItems(itemCount, "D2_Item", 1, 30, 10, 200);
    }
}
