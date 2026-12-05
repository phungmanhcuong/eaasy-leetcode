## The task

Cities are linked by roads with lengths. For each city, count the other cities reachable with a total
distance at most `distanceThreshold`. Return the city with the **smallest** count; on a tie, the one with
the **largest** number.

## Background

**We need the shortest distance between every pair of cities.** With up to 100 cities, the simplest tool is
**Floyd-Warshall**:

```text
for each city k:  for each pair (i, j):
    dist[i][j] = min(dist[i][j], dist[i][k] + dist[k][j])
```

After step `k`, `dist[i][j]` is the shortest path that may stop only at cities `0 … k` along the way. After
all steps, it is the true shortest distance. O(n³) = 10⁶ steps.

**Alternative.** Run Dijkstra from every city: O(n · E log n), better for big, sparse graphs.

**Then count.** For each city count the others within the threshold; keep the smallest count, and on ties
the larger city number.

**Related:** 743 (network delay: one source, Dijkstra), 1462 (course schedule IV: reachability with the same
three loops), 399.

## Approaches

### 1. Floyd-Warshall gives every pairwise shortest distance; count the cities within the threshold and pick the smallest count (largest index on ties)

**Complexity.** O(n³) time, O(n²) space.

<!-- code: floyd_warshall -->

## The general form

*All-pairs shortest paths on small graphs: Floyd-Warshall.*

- 1334 Find the City With the Smallest Number of Neighbors at a Threshold Distance.
- 1462 Course Schedule IV.
- 743 Network Delay Time (single source).
- 399 Evaluate Division.

## Edge cases

- No roads (every count is 0: the largest city number).
- A detour shorter than the direct road.
- Ties between cities.

## Related problems

- 1462, 743, 399.
