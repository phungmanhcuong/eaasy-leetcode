## The task

Give each of `n` cities a different value from 1 to `n`. A road's importance is the sum of the values of its two cities.
Maximise the total importance of all roads.

## Background

**Each value counts once per road.** So the total is `Σ value × (number of roads at the city)`. To make it largest, give
the biggest values to the cities with the most roads (the rearrangement inequality).

## Approaches

### 1. A city's value is added once per road it touches, so give the largest values to the cities with the most roads: sort by degree and assign 1..n

**Complexity.** O(n log n + E).

<!-- code: big_values_to_busy_cities -->

## The general form

*Assign weights to maximise Σ weight × count: pair the largest with the largest.*

- 2285 Maximum Total Importance of Roads.
- 1877 Minimize Maximum Pair Sum in Array.

## Edge cases

- Cities with no roads.

## Related problems

- 1877.
