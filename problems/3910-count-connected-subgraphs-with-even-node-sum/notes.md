## The task

Each node has the value 0 or 1. Count the non-empty sets of nodes that are connected (using only edges between chosen nodes) and whose values add up to
an even number.

## Background

**Few nodes.** With at most 13 nodes there are at most 8,191 sets. For each one, check the sum, then run a search from one of its nodes that only steps
onto chosen nodes. Bitmasks make each search step one OR.

## Approaches

### 1. With at most 13 nodes there are at most 8,191 subsets; for each, check that its node values add up to an even number and that a search from one of its nodes reaches all of them using only nodes inside the subset

**Complexity.** O(2ⁿ · n²) at worst; tiny for `n ≤ 13`.

<!-- code: try_every_subset -->

## The general form

*Very small graphs: enumerate node sets as bitmasks and test each.*

- 3910 Count Connected Subgraphs with Even Node Sum.
- 1617 Count Subtrees With Max Distance Between Cities.

## Edge cases

- A single node with value 0 (counts).

## Related problems

- 1617.
