## The task

Each row of the matrix is sorted. Pick one number from each row and add them up. Among all possible picks,
return the `k`-th smallest sum.

## Background

**Only the k smallest partial sums matter.** Suppose you have handled the first few rows. A final sum that is
among the `k` smallest overall must start with a partial sum that is among the `k` smallest partial sums
(adding the same later numbers to a smaller partial sum gives a smaller total). So throw away everything else.

**Row by row:** combine the kept sums (at most `k`) with each number of the next row (`n` of them), sort, and
keep the `k` smallest. With `k ≤ 200` and `n ≤ 40`, that is at most 8,000 sums per row.

**A heap version** (as in [problem 373](../0373-find-k-pairs-with-smallest-sums/README.md)) merges two rows in
O(k log k) instead of sorting all `k · n` sums.

**Another option:** binary search on the answer, counting how many sums are `≤ mid` with a DFS that stops
after `k`.

## Approaches

### 1. Keep the k smallest sums of the rows seen so far; combine them with each new row and keep the k smallest again

**Complexity.** O(m · k · n · log(k · n)).

<!-- code: merge_row_by_row -->

## The general form

*k-th smallest combination: keep only the k best partial results at every step.*

- 1439 Find the Kth Smallest Sum of a Matrix With Sorted Rows.
- 373 Find K Pairs with Smallest Sums.
- 786 K-th Smallest Prime Fraction.

## Edge cases

- One row.
- Many equal sums.

## Related problems

- 373, 786.
