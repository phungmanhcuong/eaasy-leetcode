## The task

You may replace one number with any integer. Then return the length of the longest subarray whose neighbouring differences are all equal.

## Background

**Work with differences.** Let `d[i] = nums[i + 1] − nums[i]`. An arithmetic subarray of length `L` is a run of `L − 1` equal differences.

**Ways one change helps.**

- **Extend a run.** Changing the number right after (or before) a run can make one more difference match: length = run + 2 (at most `n`).
- **Bridge two runs.** Changing `nums[i]` to the average of its neighbours makes both differences around it equal to `step = (nums[i+1] − nums[i−1])/2`
  (only if that is a whole number). Then join the run of `step`s ending just before and the run of `step`s starting just after. Length = left run +
  right run + 2 new differences + 1.

## Approaches

### 1. An arithmetic subarray is a run of equal neighbour differences; changing one number can extend a run by one at either end, or replace nums[i] by the average of its neighbours and join the runs on both sides that use that same step

**Complexity.** O(n).

<!-- code: runs_and_bridge -->

## The general form

*"Change at most one element" for a longest run: runs ending and starting at each spot, joined across the changed spot.*

- 3872 Longest Arithmetic Sequence After Changing At Most One Element.
- 413 Arithmetic Slices.

## Edge cases

- Already arithmetic (the whole array).
- An odd gap around `nums[i]` (no whole-number average).

## Related problems

- 413, 3830.
