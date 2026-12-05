## The task

Count the subarrays whose AND equals `k`.

## Background

**Few different ANDs.** For all subarrays ending at a position, the AND can only lose bits as the subarray grows, so there are at most about
30 different values. Keep each value with how many subarrays give it, and update the whole map when a new number arrives.

## Approaches

### 1. For each end position, the ANDs of all subarrays ending there take at most about 30 values; keep them with how many starts give each value, and add the count for value k

**Complexity.** O(30 n).

<!-- code: and_counts -->

## The general form

See [problem 3171](../3171-find-subarray-with-bitwise-or-closest-to-k/README.md): ANDs (or ORs) of all subarrays: only a few values end
at each position.

- 3209 Number of Subarrays With AND Value of K.
- 3171 Find Subarray With Bitwise OR Closest to K.

## Edge cases

- `k` not reachable (0).

## Related problems

- 3171.
