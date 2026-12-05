## The task

You may replace at most one number with any value. Return the length of the longest non-decreasing subarray you can get.

## Background

**Runs on both sides.** For each index, know the non-decreasing run that ends just before it and the one that starts just after it. Replacing the
number at that index:

- always lets it extend one of those runs by one;
- joins both runs if the number before it is at most the number after it (put a value between them).

## Approaches

### 1. Compute the non-decreasing run ending at each index and starting at each index; replacing nums[i] can join the run before it and the run after it when nums[i - 1] <= nums[i + 1], otherwise it extends one of them by one

**Complexity.** O(n).

<!-- code: join_two_runs -->

## The general form

*"Change one element to get the longest run": runs ending before and starting after each index, then try joining.*

- 3738 Longest Non-Decreasing Subarray After Replacing at Most One Element.
- 1493 Longest Subarray of 1's After Deleting One Element.

## Edge cases

- Already non-decreasing (the whole array).

## Related problems

- 1493.
