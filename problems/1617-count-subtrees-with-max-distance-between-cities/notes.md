## The task

`n` cities (at most 15) are connected as a tree. A *subtree* is a set of cities that is connected using only
roads between them. For each `d` from 1 to `n − 1`, count the subtrees whose largest distance between two
cities (the *diameter*) is exactly `d`.

## Background

**Only 2¹⁵ = 32,768 sets of cities.** Try them all.

**Is a set connected?** In a tree, a set of `k` cities is connected exactly when `k − 1` roads have both ends
inside the set. (Fewer roads means it falls apart into pieces.)

**Its diameter.** In a tree there is only one path between two cities, and for a connected set that path
stays inside the set. So distances inside the subtree are the same as in the whole tree. Precompute all
distances once (Floyd-Warshall, or a BFS from each city), then take the largest distance between two cities
of the set.

## Approaches

### 1. Precompute all distances (Floyd-Warshall); for each subset of cities, it is a subtree when it holds exactly size - 1 edges; its diameter is the largest distance between two of its cities

**Complexity.** O(2ⁿ · n²) time, O(n²) space.

<!-- code: subsets_with_floyd -->

## The general form

*Questions about every subset of a small graph: bitmask enumeration plus precomputed distances.*

- 1617 Count Subtrees With Max Distance Between Cities.
- 1601 Maximum Number of Achievable Transfer Requests.
- 543 Diameter of Binary Tree.

## Edge cases

- Two cities.
- A straight path (one subtree per length).

## Related problems

- 1601, 543.
