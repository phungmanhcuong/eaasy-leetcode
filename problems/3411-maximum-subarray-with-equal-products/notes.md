## The task

Find the longest subarray whose product equals its lcm times its gcd.

## Background

**Grow each subarray from its start.** Keep the product, gcd and lcm as numbers are added.

**Stop early.** Numbers are at most 10, so the lcm is at most 2520 and the gcd at most 10. Once the product is above 25200 it can never come back
down, so no longer subarray from this start can match. This also keeps the product small.

## Approaches

### 1. Try every start and grow the subarray, keeping product, gcd and lcm; numbers are at most 10, so lcm * gcd stays at most 25200, and once the product passes that it can never match again

**Complexity.** O(n²).

<!-- code: grow_and_stop -->

## The general form

*Small input: try every subarray, with an early stop once a growing value passes a known limit.*

- 3411 Maximum Subarray With Equal Products.
- 2447 Number of Subarrays With GCD Equal to K.

## Edge cases

- Any two numbers (always match: their product is lcm · gcd).

## Related problems

- 2447.
