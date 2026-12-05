## The task

Count the subarrays whose greatest common divisor is exactly `k`.

## Background

**Extend from each start.** Adding numbers can only make the gcd smaller (or keep it). Once the gcd is not a multiple of
`k`, it can never come back to `k`, so stop. With at most 1,000 numbers this is fast.

## Approaches

### 1. For each start, extend the subarray keeping its gcd; count when the gcd equals k, and stop once the gcd is no longer a multiple of k

**Complexity.** O(n² log max).

<!-- code: gcd_from_each_start -->

## The general form

*Subarray gcd / AND / OR: the value only moves one way as the subarray grows; stop early.*

- 2447 Number of Subarrays With GCD Equal to K.
- 2470 Number of Subarrays With LCM Equal to K.

## Edge cases

- No subarray works (0).

## Related problems

- 2470.
