## The task

An undirected graph has a success probability on each edge. Find the path from `start` to `end` whose
success probability (the product of its edges' probabilities) is highest. Return it, or 0 if there is no path.

## Background

**This is a shortest-path problem in disguise.** Instead of adding lengths and wanting the smallest sum, we
multiply probabilities and want the largest product.

**Why Dijkstra's algorithm still works.** Dijkstra needs one property: extending a path never makes it
better. Here every probability is at most 1, so multiplying by one never increases the product. So: always
continue from the most likely node found so far (a max-heap); the first time a node comes off the heap, its
probability is final.

**Another view:** taking `−log(p)` turns products into sums of non-negative numbers, which is exactly normal
Dijkstra.

**Related:** 743 (network delay time), 1631, 1976.

## Approaches

### 1. Dijkstra's algorithm with a max-heap: multiplying by a probability never increases it, so the first time a node is taken from the heap its probability is final

**Complexity.** O(E log V) time, O(V + E) space.

<!-- code: dijkstra_max_product -->

## The general form

*Best path where extending never helps: Dijkstra, with whatever "combine" and "compare" fit the problem.*

- 1514 Path with Maximum Probability.
- 743 Network Delay Time.
- 1631 Path With Minimum Effort.

## Edge cases

- No path (0).
- A longer path with a higher product.

## Related problems

- 743, 1631.
