## The task

Nodes `i` and `j` are linked if `|nums[i] − nums[j]| ≤ maxDiff`. For each query, return the fewest edges on a path from `u` to `v`, or −1. Here
`nums` is not sorted.

## Background

**Sort by value.** Now every step moves to a node whose value is at most `maxDiff` away. Going from the smaller value towards the bigger one, the
best single step jumps to the furthest node still in range.

**Many steps fast: doubling.** Store where `1, 2, 4, 8, …` best steps take you from each place. For a query, take the biggest jumps that still stay
short of the target, then one more step lands on it. If even the longest jump stays short, there is no path.

## Approaches

### 1. Sort the nodes by value; from each one the best single step goes to the furthest node within maxDiff; build doubling tables of those steps, then for a query count the fewest steps from the smaller value to reach the bigger one

**Complexity.** O((n + q) log n).

<!-- code: jump_table -->

## The general form

*"Fewest jumps" where the best jump is greedy: binary lifting (doubling tables).*

- 3534 Path Existence Queries in a Graph II.
- 3532 Path Existence Queries in a Graph I.

## Edge cases

- A query from a node to itself (0).
- Two different nodes with the same value (1).

## Related problems

- 3532, 1483.
