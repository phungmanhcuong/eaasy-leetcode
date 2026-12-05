## The task

Return the absolute difference between the sum of the `k` largest numbers and the sum of the `k` smallest numbers.

## Background

**Sort once** and read both ends.

## Approaches

### 1. Sort; add the k largest numbers, subtract the k smallest, and take the absolute value

**Complexity.** O(n log n).

<!-- code: top_minus_bottom -->

## The general form

*Sums of the largest and smallest few: sort and read the ends.*

- 3774 Absolute Difference Between Maximum and Minimum K Elements.
- 1984 Minimum Difference Between Highest and Lowest of K Scores.

## Edge cases

- `k = n` (the two sums are equal: 0).

## Related problems

- 1984.
