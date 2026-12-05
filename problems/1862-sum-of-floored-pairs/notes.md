## The task

Return the sum of `floor(nums[i] / nums[j])` over **all** pairs `(i, j)` (including `i = j`), modulo 10⁹ + 7.

## Background

**Group by the result of the division.** For a divisor `x`, every number `y` in `[k·x, (k+1)·x − 1]` gives
`floor(y / x) = k`. With prefix counts over values, the number of such `y` is one subtraction. So for each
present value `x` and each `k`, add `count[x] · k · (numbers in that range)`.

**Size.** For each `x` there are `max / x` ranges; summed over all `x` that is about `max · log max`
(10⁵ · 12).

## Approaches

### 1. Count each value; for each present divisor x and each k, the numbers in [k*x, (k+1)*x - 1] each add k; prefix counts give how many there are

**Complexity.** O(max · log max) time, O(max) space.

<!-- code: multiples_ranges -->

## The general form

*Sums of floor divisions over pairs: group by the quotient, count with prefix sums over values.*

- 1862 Sum of Floored Pairs.
- 1819 Number of Different Subsequences GCDs.

## Edge cases

- All numbers equal.

## Related problems

- 1819.
