## The task

Remove the shortest subarray (possibly empty, but not the whole array) so that the sum of what is left is
divisible by `p`. Return its length, or −1.

## Background

**What must the removed part look like?** If the total has remainder `r` (mod `p`), the removed part must
also have remainder `r`. Then what is left has remainder 0.

**Prefix sums with remainders.** A subarray `nums[j+1..i]` has remainder
`(prefix[i] − prefix[j]) mod p`. For it to equal `r`, the earlier prefix must have remainder
`(prefix[i] − r) mod p`.

**Shortest means: the latest such earlier prefix.** So store, for each remainder, the **last** index where it
appeared, and look up the one needed at every step.

**Watch the overflow.** Sums can exceed 32 bits; keep only remainders.

## Approaches

### 1. We must remove a subarray whose sum has the same remainder as the total; with prefix sums mod p, remember the last index of each remainder and look up the one we need

**Complexity.** O(n) time and space.

<!-- code: last_seen_remainder -->

## The general form

*Subarrays with a given remainder: prefix remainders in a map (latest index for the shortest, earliest index
for the longest).*

- 1590 Make Sum Divisible by P.
- 974 Subarray Sums Divisible by K.
- 523 Continuous Subarray Sum.

## Edge cases

- Already divisible (0).
- Only the whole array works (−1).

## Related problems

- 974, 523.
