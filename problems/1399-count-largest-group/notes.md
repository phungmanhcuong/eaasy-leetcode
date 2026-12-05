## The task

Group the numbers `1 … n` by the sum of their digits. Return how many groups have the largest size.

## Background

**Count group sizes, then count the biggest ones.** Compute each number's digit sum and count how many
numbers fall into each sum. Find the largest count and how many sums reach it.

## Approaches

### 1. Count how many numbers 1..n have each digit sum; return how many digit sums share the largest count

**Complexity.** O(n log n) (digits per number).

<!-- code: digit_sum_groups -->

## The general form

*Group by a computed key, then examine the group sizes.*

- 1399 Count Largest Group.
- 1207 Unique Number of Occurrences.

## Edge cases

- `n = 1`.
- Small `n` where every group has size 1.

## Related problems

- 1207.
