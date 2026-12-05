## The task

A *deci-binary* number has only digits 0 and 1 (like `101`). Return the fewest deci-binary numbers that add up
to `n` (given as a string).

## Background

**Each deci-binary number adds at most 1 to each digit position** (there are no carries if we never need
them). So a digit `9` needs at least 9 numbers: the answer is at least the largest digit.

**And the largest digit is always enough.** Use `d` numbers, where `d` is the largest digit; the `k`-th number
has a 1 in every position whose digit is at least `k`. They add up to exactly `n`.

## Approaches

### 1. Each deci-binary number adds at most 1 to each digit, so the largest digit is how many are needed, and that many is always enough

**Complexity.** O(n).

<!-- code: max_digit -->

## The general form

*Find a lower bound, then show it can always be reached.*

- 1689 Partitioning Into Minimum Number Of Deci-Binary Numbers.
- 1526 Minimum Number of Increments on Subarrays to Form a Target Array.

## Edge cases

- A single digit.

## Related problems

- 1526.
