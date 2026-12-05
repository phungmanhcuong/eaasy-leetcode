## The task

Remove one edge of a binary tree, splitting it into two trees. Make the **product** of the two trees' sums
as large as possible, and return it modulo 10⁹ + 7.

## Background

**Cutting an edge separates one subtree from the rest.** If that subtree's sum is `s` and the whole tree's
sum is `total`, the product is `s · (total − s)`.

**So compute every subtree sum** (children before parents), then try each one. Two passes, or one pass that
stores the sums.

**Take the modulus only at the very end.** "Largest product" must be decided on the real numbers. If you
reduce modulo 10⁹ + 7 first, a bigger product can look smaller. Real products reach about 2.5 · 10¹⁵ here:
use 64-bit integers.

**Related:** 2049 (count nodes with the highest score: products of parts), 1145, 834.

## Approaches

### 1. Compute every subtree sum; cutting above a subtree with sum s gives s * (total - s); take the largest before applying the modulus

**Complexity.** O(n) time and space.

<!-- code: subtree_sums -->

## The general form

*Cut one edge of a tree: one side is a subtree, the other side is "total minus the subtree".*

- 1339 Maximum Product of Splitted Binary Tree.
- 2049 Count Nodes With the Highest Score.
- 1145 Binary Tree Coloring Game.

## Edge cases

- Two nodes.
- A chain.
- Large sums (64-bit, modulus only at the end).

## Related problems

- 2049, 1145.
