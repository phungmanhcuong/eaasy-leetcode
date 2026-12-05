## The task

Return the length of the longest substring in which every letter appears at most twice.

## Background

**Sliding window.** Only the newly added letter can break the rule. When it reaches 3 copies, move the left end until it is back to 2.

## Approaches

### 1. Grow the window to the right; if the new letter now appears 3 times, move the left end until it appears twice; keep the longest window

**Complexity.** O(n).

<!-- code: two_each_window -->

## The general form

See [problem 2958](../2958-length-of-longest-subarray-with-at-most-k-frequency/README.md): longest window with a limit per value.

- 3090 Maximum Length Substring With Two Occurrences.
- 2958 Length of Longest Subarray With at Most K Frequency.

## Edge cases

- One letter repeated (2).

## Related problems

- 2958.
