## The task

Count the substrings that start and end with the letter `c`.

## Background

**Pick the two ends.** Such a substring is fixed by which copy of `c` it starts at and which copy it ends at (the same copy gives a
one-letter substring). With `m` copies that is `m(m + 1) / 2` choices.

## Approaches

### 1. A substring that starts and ends with c is fixed by choosing its first and last copy of c (they may be the same); with m copies that is m(m + 1) / 2

**Complexity.** O(n).

<!-- code: pairs_formula -->

## The general form

*Count substrings by their two ends: pairs of positions.*

- 3084 Count Substrings Starting and Ending with Given Character.
- 1513 Number of Substrings With Only 1s.

## Edge cases

- `c` does not appear (0).

## Related problems

- 1513.
