## The task

Pick two numbers whose largest digits are equal, with the biggest possible sum. Return that sum, or −1.

## Background

**Group by the largest digit.** For each digit 1 to 9, keep the biggest number seen so far. A new number pairs best with that
biggest earlier number in its group.

## Approaches

### 1. Group numbers by their largest digit; for each group keep the biggest number seen, and try it with each new number of the same group

**Complexity.** O(n log V).

<!-- code: best_per_digit -->

## The general form

*Best pair with a matching key: keep the best item per key.*

- 2815 Max Pair Sum in an Array.
- 2342 Max Sum of a Pair With Equal Sum of Digits.

## Edge cases

- No two numbers share a largest digit (−1).

## Related problems

- 2342.
