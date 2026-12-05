## The task

Return a subsequence of length `k` with the largest possible sum (any one, if several).

## Background

**The k largest numbers give the largest sum.** But a subsequence keeps the original order, so pick the **indexes** of
the `k` largest numbers, then sort those indexes before reading the numbers out.

**Checking.** With equal numbers, different picks are equally good, so any valid answer is accepted.

## Approaches

### 1. Pick the indexes of the k largest numbers, then sort those indexes so the numbers keep their original order

**Complexity.** O(n log n).

<!-- code: largest_k_in_order -->

## The general form

*Choose the best k but keep the order: choose by value, then sort by index.*

- 2099 Find Subsequence of Length K With the Largest Sum.
- 215 Kth Largest Element in an Array.

## Edge cases

- Negative numbers.
- Ties.

## Related problems

- 215.
