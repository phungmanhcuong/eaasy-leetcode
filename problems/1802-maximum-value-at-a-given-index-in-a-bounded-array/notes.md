## The task

Build an array of `n` positive integers where neighbours differ by at most 1 and the total is at most `maxSum`.
Make `nums[index]` as large as possible and return it.

## Background

**For a given peak value, the cheapest array is a "tent".** Put the peak at `index` and let the values fall by 1
on each side until they reach 1, then stay at 1. Any other valid array with that peak has a sum at least this
big.

**Its sum comes from arithmetic series.** Each side is a run `peak, peak − 1, …` that may hit 1 and then
continue with 1s. Compute it with the formula for `1 + 2 + … + k`.

**Bigger peaks need bigger sums**, so binary search for the largest peak whose tent fits in `maxSum`.

## Approaches

### 1. Binary search the value at the index; the cheapest array with that peak falls by 1 on each side down to 1; its sum comes from arithmetic series

**Complexity.** O(log maxSum).

<!-- code: search_peak -->

## The general form

*Make one value as large as possible under a total budget: binary search the value, price the cheapest shape
around it.*

- 1802 Maximum Value at a Given Index in a Bounded Array.
- 1011 Capacity To Ship Packages Within D Days.

## Edge cases

- One element (the whole budget).
- The peak at an end.

## Related problems

- 1011.
