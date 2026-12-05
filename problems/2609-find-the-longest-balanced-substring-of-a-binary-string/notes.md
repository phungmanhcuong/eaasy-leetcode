## The task

A substring is *balanced* if it is some 0s followed by the same number of 1s (like `0011`). Return the length of the longest
one.

## Background

**Look at runs.** A balanced substring sits where a run of zeros meets the following run of ones; the best one there has
`2 · min(zeros, ones)` letters.

## Approaches

### 1. Walk the runs: a run of zeros followed by a run of ones gives a balanced substring of 2 * min(zeros, ones)

**Complexity.** O(n).

<!-- code: zero_then_one_runs -->

## The general form

*Patterns made of runs: walk the runs and combine neighbours.*

- 2609 Find the Longest Balanced Substring of a Binary String.
- 696 Count Binary Substrings.

## Edge cases

- No zeros or no ones (0).

## Related problems

- 696.
