## The task

Each query `[l, r]` is the array `l, l+1, …, r`. One operation picks two numbers and replaces each with itself divided by 4 (rounded down). Return
the total, over all queries, of the fewest operations that make each array all zeros.

## Background

**Steps per number.** Dividing `x` by 4 until it is 0 takes as many steps as `x` has digits in base 4. Numbers from `4^(d−1)` to `4^d − 1` need `d`
steps.

**Two steps per operation.** Each operation divides two numbers, so a query needs at least half of its total steps, rounded up. That is also
enough: pair up the numbers that still need the most steps.

**Fast totals.** The total steps for `1 … x` adds up whole blocks between powers of 4. A range is `total(r) − total(l − 1)`.

## Approaches

### 1. A number x needs (number of base-4 digits of x) divisions by 4 to reach 0; each operation does two such steps, so a query needs ceil(total steps / 2); count total steps over a range by splitting it at powers of 4

**Complexity.** O(q · log r).

<!-- code: steps_by_power_of_four -->

## The general form

*Sum of a "digit count" over a range: split the range at powers of the base.*

- 3495 Minimum Operations to Make Array Elements Zero.
- 233 Number of Digit One.

## Edge cases

- Ranges that cross a power of 4.

## Related problems

- 233.
