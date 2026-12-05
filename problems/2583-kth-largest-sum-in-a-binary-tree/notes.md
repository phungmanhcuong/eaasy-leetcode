## The task

Return the `k`-th largest level sum of a binary tree (levels may have equal sums), or −1 if the tree has fewer than `k`
levels.

## Background

**Sum each level** with a level-by-level walk, then sort the sums. Sums can pass 32 bits.

## Approaches

### 1. Add up each level with a level-by-level walk; sort the sums from big to small and return the k-th, or -1 if there are fewer than k levels

**Complexity.** O(n + L log L) for `L` levels.

<!-- code: level_sums -->

## The general form

See [problem 102](../0102-binary-tree-level-order-traversal/README.md): handle a tree one level at a time.

- 2583 Kth Largest Sum in a Binary Tree.
- 1161 Maximum Level Sum of a Binary Tree.

## Edge cases

- Fewer than `k` levels (−1).

## Related problems

- 1161.
