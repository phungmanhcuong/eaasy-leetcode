## The task

Each node of a tree has a value. A *good path* starts and ends at nodes with the same value, and every node on the path has
a value no bigger than that. A single node counts. Count the good paths.

## Background

**Build the tree up from small values.** Add nodes in order of value, and join each new node with its neighbours that are
already added (their values are not bigger). At the moment value `x` is added, each group contains only nodes with values
up to `x`.

**Count the pairs.** Two nodes with value `x` in the same group are joined by a path whose values are all at most `x`:
a good path. So a group with `c` such nodes gives `c(c − 1)/2` paths. Add `n` for the single-node paths.

## Approaches

### 1. Add nodes from the smallest value up, joining each to neighbours already added; then every group only has values up to the current one, so nodes with the current value in the same group form good paths: c nodes give c(c - 1)/2 paths, plus each node alone

**Complexity.** O(n log n).

<!-- code: join_in_value_order -->

## The general form

*"Paths where the ends are the maximum": add items in increasing order with union-find.*

- 2421 Number of Good Paths.
- 1697 Checking Existence of Edge Length Limited Paths.

## Edge cases

- One node (1).
- Equal values that are cut apart by a bigger value.

## Related problems

- 1697.
