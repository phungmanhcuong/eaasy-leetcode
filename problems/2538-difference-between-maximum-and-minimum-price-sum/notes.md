## The task

Each node of a tree has a positive price. Choose a root. Its *cost* is (the most expensive path starting at the root) minus
(the cheapest path starting at the root). Return the largest cost over all roots.

## Background

**The cheapest path is just the root itself** (prices are positive, so any longer path costs more). So a root's cost is
"heaviest path from the root, minus the root's price". Over all roots, that is the heaviest path in the tree **with one
end's price left out**.

**Two values per node.** Going down from node `v`:

- `full[v]`: the heaviest path from `v` down to some node, counting every price;
- `cut[v]`: the same, but without the price of the far end.

**Joining at `v`.** The best path that bends at `v` takes one branch with its end and another branch without its end (or
`v` itself is an end). Combine each new child with the best of the children before it: `full + cut` or `cut + full`.

## Approaches

### 1. The cost of a root is its heaviest path minus the root's own price, so the answer is the heaviest path with one end's price removed; for each node keep the best downward path with and without its far end's price, and combine pairs of children

**Complexity.** O(n).

<!-- code: with_and_without_end -->

## The general form

See [problem 124](../0124-binary-tree-maximum-path-sum/README.md): best path in a tree = join two downward branches at
their top node; extra states handle special rules at the ends.

- 2538 Difference Between Maximum and Minimum Price Sum.
- 124 Binary Tree Maximum Path Sum.

## Edge cases

- One node (0).

## Related problems

- 124.
