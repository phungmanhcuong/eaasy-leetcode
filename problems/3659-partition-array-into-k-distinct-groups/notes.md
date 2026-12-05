## The task

Can the array be split into groups of exactly `k` numbers, each group with all different values?

## Background

**Two checks.** The length must split evenly, giving `n / k` groups. Each group can hold one copy of a value, so no value may appear more than
`n / k` times. If both hold, deal the values out round-robin (sorted by value) and every group gets different values.

## Approaches

### 1. There must be n / k groups of k numbers; it works exactly when n is divisible by k and no value appears more than n / k times (each group can hold one copy)

**Complexity.** O(n).

<!-- code: fits_in_groups -->

## The general form

*"Split into groups with distinct items": compare the largest count with the number of groups.*

- 3659 Partition Array Into K-Distinct Groups.
- 2610 Convert an Array Into a 2D Array With Conditions.

## Edge cases

- `n` not divisible by `k`.

## Related problems

- 2610.
