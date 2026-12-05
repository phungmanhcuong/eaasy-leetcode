## The task

Split `2n` numbers (`n ≤ 15`) into two groups of exactly `n` numbers each. Minimise the absolute difference of the
two group sums.

## Background

**Too many choices to try them all** (`C(30, 15)` ≈ 155 million), but half is fine: **meet in the middle**, as in
[problem 1755](../1755-closest-subsequence-sum/README.md).

**The size rule matters.** Split the array into two halves. The first group takes `k` numbers from the left half and
`n − k` from the right half. So list the subset sums of each half **grouped by how many numbers they use**.

**Pair them up.** For a left sum `a` using `k` numbers, the best right sum `b` (using `n − k` numbers) makes `a + b`
closest to `total / 2`. Sort each group of right sums and binary search.

## Approaches

### 1. Split the array in two halves; for each half list subset sums grouped by how many elements were taken; a left choice of k elements pairs with a right choice of n - k, and binary search finds the right sum closest to half the total

**Complexity.** O(2ⁿ · n) roughly.

<!-- code: halves_by_count -->

## The general form

See [problem 1755](../1755-closest-subsequence-sum/README.md): meet in the middle; add the count to the key when sizes
are fixed.

- 2035 Partition Array Into Two Arrays to Minimize Sum Difference.
- 1755 Closest Subsequence Sum.

## Edge cases

- Negative numbers.
- `n = 1`.

## Related problems

- 1755.
