## The task

Choose some of the numbers so that their sum is **strictly larger** than the sum of the others. Use as few
numbers as possible; among equally small choices take the one with the largest sum. Return it sorted from
largest to smallest.

## Background

**Take the largest numbers first.** Each big number moves the most weight from "the rest" to "chosen". Stop
as soon as the chosen sum is larger than what is left. This uses the fewest numbers, and taking the largest
ones also gives the largest sum.

**Related:** 1338 (reduce to half), 1029.

## Approaches

### 1. Sort from largest to smallest and take elements until their sum is bigger than the rest

**Complexity.** O(n log n).

<!-- code: largest_first -->

## The general form

*Reach a target with as few items as possible: biggest first.*

- 1403 Minimum Subsequence in Non-Increasing Order.
- 1338 Reduce Array Size to The Half.

## Edge cases

- One element.
- All equal.

## Related problems

- 1338.
