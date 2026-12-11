# Inventory Optimization Using the 0/1 Knapsack Problem

A Java project that solves the **0/1 Knapsack Problem** (inventory optimization) with three different algorithms and compares them by total value, number of selected items, execution time and solution quality.

Each inventory item has an **ID**, a **name**, a **weight** and a **value**. The goal is to select the items that maximize the total value without exceeding the storage capacity.

## Algorithms

| Algorithm | Optimal? | Complexity | Notes |
|---|---|---|---|
| Dynamic Programming | Yes | O(n × W) | Builds a table of best values for sub-capacities |
| Greedy (value/weight ratio) | Not always | O(n log n) | Very fast, near-optimal |
| Divide and Conquer | Yes | O(2ⁿ) | Recursive take / skip; stopped after 1 minute |

## Datasets

Items are generated randomly (weight 1–25, value 10–150) with a fixed seed, so every run produces the same data. The capacity is 45% of the total weight.

| Dataset | Items | Capacity |
|---|---|---|
| Dataset 1 | 21 (range 20–30) | 125 |
| Dataset 2 | 253 (range 150–300) | 1495 |

## Project Structure

```
src/Project_1/
├── Main.java                    # generates data, runs the algorithms, prints results
├── Item.java                    # inventory item (id, name, weight, value)
├── Result.java                  # result of one algorithm
├── DynamicProgrammingSolver.java
├── GreedySolver.java
└── DivideAndConquerSolver.java
```

## How to Run

Requires Java 8 or newer.

**Eclipse:** open the project and run `src/Project_1/Main.java` (`Run As > Java Application`).

**Command line:**
```bash
javac -d bin src/Project_1/*.java
java -cp bin Project_1.Main
```

> Dataset 2 takes about 1 minute because Divide and Conquer runs until its time limit.

## Results

**Dataset 1** (21 items, capacity 125)

| Algorithm | Value | Weight | Items | Time (ms) | Quality |
|---|---|---|---|---|---|
| Dynamic Programming | 1284 | 125 | 12 | 0.2044 | 100.00% |
| Greedy | 1284 | 121 | 13 | 0.8449 | 100.00% |
| Divide and Conquer | 1284 | 125 | 12 | 9.1508 | 100.00% |

**Dataset 2** (253 items, capacity 1495)

| Algorithm | Value | Weight | Items | Time (ms) | Quality |
|---|---|---|---|---|---|
| Dynamic Programming | 16104 | 1495 | 153 | 5.7469 | 100.00% |
| Greedy | 16099 | 1494 | 154 | 0.2614 | 99.97% |
| Divide and Conquer | Timeout (> 1 min) | – | – | > 60000 | N/A |

Quality = algorithm value / optimal value. Times vary slightly between runs.

### Screenshots

![Dataset 1 results](docs/dataset1_results.png)
![Dataset 1 chosen items](docs/dataset1_chosen_items.png)
![Dataset 2 results](docs/dataset2_results.png)

## Conclusion

- **Dynamic Programming** gives the best balance of accuracy and speed: always optimal and fast at these sizes.
- **Greedy** is the fastest and gives a near-optimal result, but optimality is not guaranteed.
- **Divide and Conquer** is correct but exponential; it becomes impractical above roughly 30 items.
