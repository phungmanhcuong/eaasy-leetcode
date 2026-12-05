## The task

Is the longest block of 1s strictly longer than the longest block of 0s?

## Background

**Track the current run and the longest run for each digit** in one pass.

## Approaches

### 1. Track the longest run of 1s and of 0s in one pass and compare

**Complexity.** O(n).

<!-- code: longest_runs -->

## The general form

*Longest runs: one counter that resets when the value changes.*

- 1869 Longer Contiguous Segments of Ones than Zeros.
- 485 Max Consecutive Ones.

## Edge cases

- No zeros at all (the longest zero run is 0).

## Related problems

- 485.
