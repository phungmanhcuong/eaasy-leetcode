## The task

Count the subarrays whose least common multiple is exactly `k`.

## Background

**Extend from each start.** Adding numbers can only make the LCM bigger (or keep it). Once the LCM no longer divides `k`,
it can never become `k`, so stop. This mirrors [problem 2447](../2447-number-of-subarrays-with-gcd-equal-to-k/README.md)
for the gcd.

## Approaches

### 1. For each start, extend the subarray keeping its LCM; count when it equals k, and stop once the LCM no longer divides k (it can only grow)

**Complexity.** O(n² log k).

<!-- code: lcm_from_each_start -->

## The general form

See [problem 2447](../2447-number-of-subarrays-with-gcd-equal-to-k/README.md): values that only move one way as a
subarray grows: extend and stop early.

- 2470 Number of Subarrays With LCM Equal to K.
- 2447 Number of Subarrays With GCD Equal to K.

## Edge cases

- `k = 1` (only runs of 1s).

## Related problems

- 2447.
