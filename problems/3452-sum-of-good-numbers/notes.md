## The task

A number is *good* if it is strictly bigger than the number `k` places to its left and the number `k` places to its right. A side with no
number there does not count against it. Return the sum of the good numbers.

## Background

**Check each number.** Two comparisons each.

## Approaches

### 1. A number is good if it is bigger than the numbers k places to its left and right (when they exist); check each one and add up the good ones

**Complexity.** O(n).

<!-- code: compare_k_away -->

## The general form

*Compare each item with fixed-offset neighbours.*

- 3452 Sum of Good Numbers.
- 1800 Maximum Ascending Subarray Sum.

## Edge cases

- Equal neighbours (not good).

## Related problems

- 1800.
