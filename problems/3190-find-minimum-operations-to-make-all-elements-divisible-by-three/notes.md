## The task

One operation adds or subtracts 1. Return the fewest operations to make every number divisible by 3.

## Background

**Every number is at most one step from a multiple of 3** (remainder 1: subtract 1; remainder 2: add 1). So count the numbers that are not
already multiples.

## Approaches

### 1. A number not divisible by 3 is always one step away (add or subtract 1); count those numbers

**Complexity.** O(n).

<!-- code: count_not_divisible -->

## The general form

*Distance to the nearest multiple of m: `min(r, m − r)` for remainder `r`.*

- 3190 Find Minimum Operations to Make All Elements Divisible by Three.
- 1262 Greatest Sum Divisible by Three.

## Edge cases

- All already divisible (0).

## Related problems

- 1262.
