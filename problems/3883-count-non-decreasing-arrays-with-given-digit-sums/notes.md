## The task

Count non-decreasing arrays where `arr[i]` is between 0 and 5000 and has digit sum `digitSum[i]`. Return the count modulo 10⁹ + 7.

## Background

**Candidates per position.** Only the numbers with the right digit sum can go at each position. List them once for every digit sum, in increasing
order.

**DP with a running sum.** `ways[v]` = number of valid prefixes that end with `v`. For the next position, a candidate `v` can follow any earlier
candidate that is not larger. Both lists are sorted, so one pointer walks the earlier list while a running sum collects their ways.

## Approaches

### 1. List, for each digit sum, the numbers from 0 to 5000 that have it (in increasing order); ways[v] = number of valid prefixes ending with v; for the next position, each candidate adds up the ways of all earlier candidates that are not larger (two pointers over the sorted lists)

**Complexity.** O(n · 5001).

<!-- code: sorted_candidates -->

## The general form

*Count non-decreasing sequences from allowed values: DP over the last value with a running prefix sum.*

- 3883 Count Non Decreasing Arrays With Given Digit Sums.
- 3250 Find the Count of Monotonic Pairs I.

## Edge cases

- A digit sum no number up to 5000 has (0 ways).

## Related problems

- 3250.
