## The task

Each node of a tree has a letter. Handle two kinds of queries: change a node's letter, or ask whether the letters on the path between two nodes can be
rearranged into a palindrome.

## Background

**Palindrome test.** Letters can be rearranged into a palindrome when at most one letter appears an odd number of times. A 26-bit mask with one bit
per letter (1 = odd count) captures this: the test is "at most one bit set".

**Paths from root paths.** Let `mask(v)` be the mask of the path from the root to `v`. For a path `u – v` with lowest common ancestor `l`,
`mask(u) ^ mask(v)` cancels everything above `l` and also cancels `l` itself, so add `l`'s letter back: `mask(u) ^ mask(v) ^ letter(l)`.

**Updates.** Changing node `x`'s letter changes `mask(v)` for every `v` in `x`'s subtree, all by the same XOR. In an Euler tour, a subtree is one
range of positions. A Fenwick tree that does "XOR on a range, read one position" handles this in O(log n). The lowest common ancestor comes from
binary lifting.

## Approaches

### 1. A path can be rearranged into a palindrome when at most one letter appears an odd number of times; keep for each node the odd/even letter mask of the root-to-node path; a path's mask is mask(u) ^ mask(v) ^ letter(lca); an update flips one letter for a whole subtree, which is a range XOR on the Euler tour (Fenwick tree)

**Complexity.** O((n + q) log n).

<!-- code: parity_masks_on_tour -->

## The general form

*Path queries with point updates on a tree: root-path values + LCA, and subtree updates as ranges on the Euler tour.*

- 3841 Palindromic Path Queries in a Tree.
- 1177 Can Make Palindrome from Substring.

## Edge cases

- A path of one node (always yes).
- An update to the same letter (no change).

## Related problems

- 1177, 1457.
