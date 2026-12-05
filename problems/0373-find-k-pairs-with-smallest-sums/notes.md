## The task

Two arrays sorted in non-decreasing order are given. A pair takes one element from each. Return the `k` pairs
with the smallest sums.

## Background

**An implicit sorted grid.** Imagine the table of all sums, `S[i][j] = nums1[i] + nums2[j]`. Because both
arrays are sorted, **every row and every column of the table is sorted**. There are m·n cells (up to 10¹⁰), far
too many to build, but only `k` of them are needed, and the sortedness says where the next smallest can be.

**View 1: merge the rows.** Each row `i` is a sorted list `S[i][0] ≤ S[i][1] ≤ …`. The k smallest sums overall
are the first k elements of the **k-way merge** of the rows: problem 23. Keep a min-heap with one entry per row
(its current column); pop the smallest, push the next cell of the same row. Rows with index ≥ k can never
contribute (row `i` is dominated by the i rows above it in column 0), so at most `min(k, m)` rows are loaded.

**View 2: grow a frontier from the corner.** The smallest sum is `S[0][0]`. After taking cell `(i, j)`, the only
cells that may become "next smallest" because of it are its right neighbour `(i, j+1)` and its lower neighbour
`(i+1, j)`. Push both, but each cell only once (a cell is reachable from above and from the left): a `seen` set.
This is a **best-first search** (Dijkstra's pattern) on the grid, and it holds at most O(k) cells.

Both produce the pairs in order of increasing sum, doing O(log) work per pair produced, independent of m·n.

**Details.** The heap stores **indices**, not values, so that the neighbour can be found. Sums can exceed 32
bits (values up to 10⁹ in absolute value each): compare as `long` in Java.

## Approaches

### 1. One heap entry per row (i, 0); after popping (i, j) push (i, j + 1)

**Complexity.** O(min(k, m)) to build the heap, then O(k log min(k, m)).

**Choose it when** asked this question.

<!-- code: heap_rows -->

### 2. Start from (0, 0); after popping (i, j) push its right and lower neighbours once

**Complexity.** O(k log k) time, O(k) space.

**Choose it when** you want the form that generalises to more than two sorted dimensions.

<!-- code: heap_frontier -->

## The general form

See the k-way merge table in [problem 23](../0023-merge-k-sorted-lists/README.md). *The k smallest items of an
implicit sorted grid:*

| Problem | Grid | Tool |
|---|---|---|
| 373 Find K Pairs with Smallest Sums | sums of two sorted arrays | heap, k pops |
| 378 Kth Smallest Element in a Sorted Matrix | an explicit sorted matrix | heap, or binary search on the value |
| 719 Find K-th Smallest Pair Distance | differences within one sorted array | binary search on the value + counting |
| 786 K-th Smallest Prime Fraction | fractions of a sorted array | heap or binary search |
| 264 / 313 Ugly numbers | products with primes | pointers / heap |
| 2040 Kth Smallest Product of Two Sorted Arrays | products (k huge) | binary search on the value only |

When `k` itself is huge (up to m·n) and only the k-th value is wanted, the heap is too slow and **binary search
on the value** with a counting pass takes over.

## Edge cases

- `k` equal to the number of all pairs.
- Duplicate values (equal pairs are listed as often as they exist).
- Negative values; sums beyond 32 bits.
- One array of length 1.

## Related problems

- 378 Kth Smallest Element in a Sorted Matrix, 23 Merge k Sorted Lists, 719, 786.
