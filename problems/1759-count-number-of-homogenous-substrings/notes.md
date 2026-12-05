## The task

Count the substrings made of only one repeated letter, modulo 10⁹ + 7.

## Background

**This is [problem 1513](../1513-number-of-substrings-with-only-1s/README.md) for any letter.** At each
position, the substrings of one letter that end here are as many as the current run's length.

## Approaches

### 1. Each letter ends as many one-letter substrings as the length of its current run; add the run length at every position

**Complexity.** O(n) time, O(1) space.

<!-- code: run_lengths -->

## The general form

See [problem 1513](../1513-number-of-substrings-with-only-1s/README.md): count substrings inside runs.

- 1759 Count Number of Homogenous Substrings.
- 1513 Number of Substrings With Only 1s.

## Edge cases

- All letters different (just the single letters).

## Related problems

- 1513.
