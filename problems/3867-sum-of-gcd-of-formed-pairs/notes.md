## The task

For each index, take the gcd of the number and the largest number so far. Sort these values, pair the smallest with the largest, the second smallest
with the second largest, and so on (a middle one is left out). Return the sum of the pairs' gcds.

## Background

**Follow the steps.** A running maximum gives each value; sorting and pairing from the outside in finishes it.

## Approaches

### 1. Build prefixGcd with a running maximum, sort it, and add gcd(smallest, largest) for each pair from the outside in

**Complexity.** O(n log n).

<!-- code: build_sort_pair -->

## The general form

*Multi-step recipes: follow them exactly with the right running values.*

- 3867 Sum of GCD of Formed Pairs.
- 2037 Minimum Number of Moves to Seat Everyone.

## Edge cases

- One number (no pairs, 0).

## Related problems

- 1979.
