## The task

A subtree is *perfect* if every level is full. Return the size of the `k`-th largest perfect subtree (sizes may repeat), or −1.

## Background

**From the leaves up.** A subtree is perfect when both child subtrees are perfect and have the same height. Then its size is `2^(h+1) − 1`.
Collect all such sizes, sort them, and pick the `k`-th.

## Approaches

### 1. From the leaves up, a node's subtree is perfect when both children's subtrees are perfect and of the same height; collect the sizes (2^(h+1) - 1) of all perfect subtrees, sort them, and return the k-th largest

**Complexity.** O(n log n).

<!-- code: perfect_heights -->

## The general form

*Properties of every subtree: compute them bottom-up and collect.*

- 3319 K-th Largest Perfect Subtree Size in Binary Tree.
- 110 Balanced Binary Tree.

## Edge cases

- Fewer than `k` perfect subtrees (−1).

## Related problems

- 110.
