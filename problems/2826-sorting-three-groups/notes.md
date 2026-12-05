## The task

Every number is 1, 2 or 3. One operation removes one number. Return the fewest operations that leave a non-decreasing
array.

## Background

**Keep as much as possible.** The numbers we keep must already be non-decreasing. So keep the longest non-decreasing
subsequence and remove all the others.

**Only three values.** For each value `v`, keep the longest non-decreasing subsequence that ends with `v`. A new number `x`
extends the best one ending with any value up to `x`.

## Approaches

### 1. Keep the numbers that already form the longest non-decreasing subsequence and change the rest; with values only 1, 2, 3, keep for each value the longest such subsequence ending with it

**Complexity.** O(n).

<!-- code: three_states -->

## The general form

*Fewest removals to make it sorted = length minus the longest sorted subsequence.*

- 2826 Sorting Three Groups.
- 300 Longest Increasing Subsequence.

## Edge cases

- Already sorted (0).

## Related problems

- 300.
