## The task

A pair `i < j` is *bad* if `j − i ≠ nums[j] − nums[i]`. Count the bad pairs.

## Background

**Rewrite the condition.** `j − i = nums[j] − nums[i]` is the same as `nums[i] − i = nums[j] − j`. So good pairs are pairs
with equal keys `nums[k] − k`, which are easy to count.

**Count the opposite.** Bad pairs = all pairs − good pairs. The answer can pass 32 bits.

## Approaches

### 1. A pair is good when j - i = nums[j] - nums[i], i.e. nums[i] - i = nums[j] - j; count good pairs by that key and subtract them from all pairs

**Complexity.** O(n).

<!-- code: good_pairs_by_key -->

## The general form

*Move all `i` terms to one side to get a key; count equal keys; count the opposite if that is easier.*

- 2364 Count Number of Bad Pairs.
- 1512 Number of Good Pairs.
- 1814 Count Nice Pairs in an Array.

## Edge cases

- Every pair is good (0).

## Related problems

- 1512, 1814.
