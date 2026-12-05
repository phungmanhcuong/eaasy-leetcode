## The task

List a subarray's different values in the order they first appear. It is a *staircase* if the first appears once, the second twice, …, the `k`-th
`k` times. Count the staircase subarrays.

## Background

**Grow from each start.** A new value gets the next rank. Keep each value's count, and how many values have count exactly equal to their rank. The
subarray is a staircase when that number equals the number of different values.

**Stop early.** Counts only grow. Once a value has more copies than its rank, no longer subarray from this start can work.

## Approaches

### 1. From each start, grow the subarray; give each new value the next rank, keep each value's count, and keep how many values have count equal to their rank; the subarray is a staircase when that number equals the number of different values; stop early once a count passes its rank

**Complexity.** O(n²).

<!-- code: grow_with_ranks -->

## The general form

*Count subarrays with a rule on counts: grow from each start, keep a "how many already satisfied" counter.*

- 4094 Count Frequency Staircase Subarrays I.
- 4095 Count Frequency Staircase Subarrays II.

## Edge cases

- Single elements (always staircases).

## Related problems

- 4095, 3960.
