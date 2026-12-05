## The task

For each number, count how many numbers in the array are **strictly smaller** than it.

## Background

**Values are small (0–100), so count them.** Count how often each value appears. The number of values
below `v` is the sum of the counts of `0 … v − 1`: a running total (prefix sum). Then each answer is one
lookup.

**Without the small range:** sort a copy; the number of smaller values is the first position of the value in
the sorted list.

**Related:** 315 (count smaller numbers **after** each one: needs a Fenwick tree), 1331, 1170.

## Approaches

### 1. Count each value (0..100); the number of smaller values is the sum of the counts below

**Complexity.** O(n + 101).

<!-- code: prefix_counts -->

## The general form

*How many values are smaller than x: counts with prefix sums, or sort and look up.*

- 1365 How Many Numbers Are Smaller Than the Current Number.
- 315 Count of Smaller Numbers After Self.
- 1331 Rank Transform of an Array.

## Edge cases

- All values equal (all 0).
- The values 0 and 100.

## Related problems

- 315, 1331.
