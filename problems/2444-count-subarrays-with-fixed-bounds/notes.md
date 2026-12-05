## The task

Count the subarrays whose smallest number is exactly `minK` and whose largest is exactly `maxK`.

## Background

**Count by where the subarray ends.** For a fixed end `i`, a start works when:

- it comes after the last number that is out of range (below `minK` or above `maxK`);
- the subarray still contains a `minK` and a `maxK`, so the start is at or before the latest of each.

So the good starts lie between `bad + 1` and `min(lastMin, lastMax)`. Track those three positions as you go.

## Approaches

### 1. For each end, remember the last out-of-range number and the last minK and maxK; good subarrays ending here start after the last bad number and no later than the earlier of the last minK and maxK

**Complexity.** O(n).

<!-- code: last_positions -->

## The general form

*Count subarrays with "must contain" and "must avoid" rules: for each end, track the last positions that matter.*

- 2444 Count Subarrays With Fixed Bounds.
- 795 Number of Subarrays with Bounded Maximum.

## Edge cases

- `minK = maxK`.
- One of the two never appears (0).

## Related problems

- 795.
