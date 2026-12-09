package Project_1;

public class Item {
	private final int id;
    private final String name;
    private final int weight;
    private final int value;
    
    public Item(int id, String name, int weight, int value){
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
	
	
	// We need to for Greedy Algorithms.
	public double getValueToWeightRatio() {
        return (double) value / weight;
    }
}
