## The task

Count the paths in a binary tree whose node values sum to `targetSum`. A path goes **downwards** (from a node to
one of its descendants) and may start and end anywhere.

## Background

**The array version first.** Problem 560 counts subarrays with sum `k` using prefix sums: a subarray `(i, j]`
has sum `k` exactly when `prefix[j] − prefix[i] = k`, so for each `j` one looks up **how many earlier prefixes
equal `prefix[j] − k`** in a hash map of counts.

**A root-to-node path is an array.** For any node, the values on the path from the root down to it form a
sequence, and a downward path ending at that node is a **contiguous piece** of that sequence. So the same
lookup works, with `prefix` = sum from the root to the current node and the map holding the prefixes of the
node's **ancestors**:

```text
paths ending at node  =  count of ancestors (plus the empty prefix 0) with prefix sum == prefix − target
```

**The map must describe the current path only.** A prefix belonging to a node in another branch is not an
ancestor's prefix. Hence the backtracking step: add the node's prefix when entering it, **remove it when
leaving** (after both subtrees are done). This "do, recurse, undo" discipline keeps a shared structure in sync
with the recursion stack, exactly as in permutation or subset backtracking.

**The seed `{0: 1}`** stands for the empty prefix, so that paths starting at the root are counted.

**Order inside the function:** look up *before* inserting the node's own prefix. Otherwise a target of 0 would
count the empty path at every node.

**Overflow.** Sums of up to 1000 values of ±10⁹ exceed 32 bits: use `long` for prefixes in Java.

**The direct solution** ("for each node, count the downward paths that start there") needs no map and visits
each node once per ancestor: O(n·h), O(n²) on a degenerate tree. It is the natural first answer; the prefix map
removes the repeated work.

## Approaches

### 1. Prefix sums along the current root path, counted in a hash map

**Complexity.** O(n) time, O(h) extra space for the map and the recursion.

**Choose it when** asked this question.

<!-- code: prefix_sums_on_path -->

### 2. Start a downward search from every node

**Complexity.** O(n·h): O(n log n) on a balanced tree, O(n²) on a chain.

**Choose it when** deriving the solution; n ≤ 1000 makes it acceptable.

<!-- code: start_from_every_node -->

## The general form

*An array technique applied to the current root-to-node path, with backtracking on the way up:*

- 437 Path Sum III (prefix-sum counts: problem 560 on a path).
- 113 Path Sum II (the path itself as a list).
- 1457 Pseudo-Palindromic Paths (a parity mask of digit counts).
- 1026 Maximum Difference Between Node and Ancestor (min and max on the path).
- 2791-style tree path counting (prefix XOR masks in a global map).

## Edge cases

- The empty tree.
- Target 0 with zeros in the tree (many paths, none of them empty).
- Negative values (paths cannot be pruned when the sum overshoots).
- Sums beyond 32 bits.

## Related problems

- 560 Subarray Sum Equals K, 112 Path Sum, 113 Path Sum II, 124 Binary Tree Maximum Path Sum.
