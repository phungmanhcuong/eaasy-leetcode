## The task

Count the substrings made only of `1`s, modulo 10⁹ + 7.

## Background

**Count each substring at its last character.** If the current run of 1s has length `r`, then `r`
all-ones substrings end here (of lengths 1, 2, …, r). Add them up.

(For a whole run of length `L` that gives `L · (L + 1) / 2`.)

## Approaches

### 1. Each 1 ends as many all-ones substrings as the length of the current run of 1s

**Complexity.** O(n) time, O(1) space.

<!-- code: run_lengths -->

## The general form

*Count substrings inside runs: add the run length at every position.*

- 1513 Number of Substrings With Only 1s.
- 1759 Count Number of Homogenous Substrings.
- 413 Arithmetic Slices.

## Edge cases

- No 1s (0).
- One long run.

## Related problems

- 1759, 413.
