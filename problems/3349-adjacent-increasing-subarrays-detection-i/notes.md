## The task

Are there two subarrays of length `k`, right next to each other, that are both strictly increasing?

## Background

**Look at increasing runs.** The two subarrays either both fit in one run (it needs length at least `2k`), or the first ends a run and the
second starts the next run (both runs need length at least `k`). Walking the runs once checks both cases.

## Approaches

### 1. Split the array into increasing runs; two adjacent good subarrays fit inside one run of length 2k or across two touching runs that are each at least k

**Complexity.** O(n).

<!-- code: neighbour_runs -->

## The general form

*Questions about increasing pieces: think in runs.*

- 3349 Adjacent Increasing Subarrays Detection I.
- 3350 Adjacent Increasing Subarrays Detection II.

## Edge cases

- The whole array is one run.

## Related problems

- 3350.
