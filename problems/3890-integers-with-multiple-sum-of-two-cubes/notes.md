## The task

A number is *good* if it can be written as `a³ + b³` (positive `a ≤ b`) in at least two ways. Return all good numbers up to `n`, sorted.

## Background

**Few pairs.** `b³ ≤ n ≤ 10⁹` means `b ≤ 1000`, so there are at most about 500,000 pairs. Count each sum and keep those that appear twice or more.
The smallest one is 1729 (`1 + 1728 = 729 + 1000`).

## Approaches

### 1. b^3 <= n means b <= 1000, so try every pair a <= b with a^3 + b^3 <= n, count how often each sum appears, and return the sums seen at least twice, sorted

**Complexity.** O(n^(2/3)).

<!-- code: count_cube_sums -->

## The general form

*"Two ways to write x": enumerate all representations and count.*

- 3890 Integers With Multiple Sum of Two Cubes.
- 633 Sum of Square Numbers.

## Edge cases

- `n < 1729` (empty list).

## Related problems

- 633.
