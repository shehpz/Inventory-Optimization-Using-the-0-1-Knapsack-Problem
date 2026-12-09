package Project_1;
import java.util.*;
public class OptimizationResult {
	private final String algorithmName;
    private final int totalValue;
    private final int totalWeight;
    private final List<Item> selectedItems;
    private final long executionTimeNanos;
    
    
	public OptimizationResult(String algorithmName, int totalValue, int totalWeight, List<Item> selectedItems, long executionTimeNanos) {
		super();
		this.algorithmName = algorithmName;
		this.totalValue = totalValue;
		this.totalWeight = totalWeight;
		this.selectedItems = selectedItems;
		this.executionTimeNanos = executionTimeNanos;
	}


	public String getAlgorithmName() {
		return algorithmName;
	}


	public int getTotalValue() {
		return totalValue;
	}


	public int getTotalWeight() {
		return totalWeight;
	}
	
	public int getSelectedItemCount() {
        return selectedItems.size();
    }

	public List<Item> getSelectedItems() {
		return selectedItems;
	}


	public long getExecutionTimeNanos() {
		return executionTimeNanos;
	}
    
	public double getExecutionTimeMillis() {
        return executionTimeNanos / 1_000_000.0;
    }
    
}
