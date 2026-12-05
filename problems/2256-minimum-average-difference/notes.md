## The task

For each index `i`, compare the average of the first `i + 1` numbers with the average of the rest (both rounded down; an
empty rest has average 0). Return the index with the smallest absolute difference (the smallest such index on ties).

## Background

**A running sum gives both parts.** The left sum grows as you go; the right sum is the total minus it. Sums can pass 32
bits.

## Approaches

### 1. Keep the sum of the first i + 1 numbers as you go; the rest is total minus that; compare the two rounded-down averages (the right part may be empty)

**Complexity.** O(n).

<!-- code: running_sums -->

## The general form

*Compare a prefix with the matching suffix: one running sum and the total.*

- 2256 Minimum Average Difference.
- 724 Find Pivot Index.

## Edge cases

- One number.
- The last index (the right part is empty).

## Related problems

- 724.
