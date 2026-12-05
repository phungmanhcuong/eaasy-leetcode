## The task

One operation adds `k` to or subtracts `k` from one number. For each query `[l, r]`, return the fewest operations to make all of `nums[l..r]` equal,
or −1 if impossible.

## Background

**Remainders never change.** Adding or subtracting `k` keeps a number's remainder mod `k`. So all numbers in the range must share one remainder; a
prefix count of "the remainder changes here" checks that in O(1).

**Then it is "move to the median".** With the same remainder, write each number as `q · k + rest`. Each operation moves `q` by 1, so the cost is the sum
of `|q − target|`, smallest when the target is the median `q`.

**Median and sums of any range: a persistent segment tree.** Build one version of a value-indexed tree per prefix (each insert copies only one path).
The difference of versions `r + 1` and `l` describes the range: walk down to find the median, and add up the count and sum of the values below it.

## Approaches

### 1. Steps of size k keep each number's remainder mod k, so a range is only possible if all remainders match (checked with a prefix count); then work with q = number / k and move everything to the median q; a persistent segment tree over the prefixes finds the range's median and the sum of the values below it

**Complexity.** O((n + q) log n).

<!-- code: median_by_versions -->

## The general form

*"Make a range equal with ±k steps": same remainders, then the median; range medians and sums come from a persistent segment tree.*

- 3762 Minimum Operations to Equalize Subarrays.
- 2033 Minimum Operations to Make a Uni-Value Grid.

## Edge cases

- One number (0).
- Different remainders (−1).

## Related problems

- 2033, 3505.
