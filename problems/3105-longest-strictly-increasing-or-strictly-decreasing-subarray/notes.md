## The task

Return the length of the longest subarray that is strictly increasing or strictly decreasing.

## Background

**Two running lengths.** Keep the length of the increasing run and of the decreasing run that end at the current number. Equal neighbours
reset both.

## Approaches

### 1. Walk once, keeping the length of the strictly increasing run and of the strictly decreasing run that end here; keep the longest

**Complexity.** O(n).

<!-- code: two_runs -->

## The general form

*Longest run with a neighbour rule: one pass with a running length.*

- 3105 Longest Strictly Increasing or Strictly Decreasing Subarray.
- 674 Longest Continuous Increasing Subsequence.

## Edge cases

- All equal (1).

## Related problems

- 674.
