## The task

A subarray is *good* if no number appears in it more than `k` times. Return the length of the longest good subarray.

## Background

**Sliding window.** Add numbers on the right. Only the new number can break the rule, so when it appears more than `k` times, move
the left end forward until it is back to `k`.

## Approaches

### 1. Grow the window to the right; when the new number appears more than k times, move the left end until it is back to k; keep the longest window

**Complexity.** O(n).

<!-- code: count_window -->

## The general form

*Longest window with a limit per value: count map plus a sliding window.*

- 2958 Length of Longest Subarray With at Most K Frequency.
- 3 Longest Substring Without Repeating Characters.

## Edge cases

- All numbers equal.

## Related problems

- 3.
