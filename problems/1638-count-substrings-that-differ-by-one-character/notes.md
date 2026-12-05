## The task

Count the pairs (a substring of `s`, a substring of `t`) of the same length that differ in **exactly one**
position.

## Background

**Build each pair around its one difference.** Pick positions `i` in `s` and `j` in `t` with
`s[i] ≠ t[j]`: this is the single mismatch. The pair can extend to the left as long as the letters keep
matching, and the same to the right.

If `L` letters match going left and `R` going right, then the pair can take `0 … L` letters on the left and
`0 … R` letters on the right: `(L + 1) · (R + 1)` pairs.

**Precompute the matching runs.** `left[i][j]` (matches ending just before `i`, `j`) and `right[i][j]`
(matches starting at `i`, `j`) each fill in O(m · n), like the table for the longest common substring.

## Approaches

### 1. For each pair of positions where s and t differ, count the equal letters running left and right; that mismatch is the single difference of (left + 1) * (right + 1) substring pairs

**Complexity.** O(m · n) time and space.

<!-- code: around_the_mismatch -->

## The general form

*Count things with exactly one "special spot": fix the spot, multiply the choices on each side.*

- 1638 Count Substrings That Differ by One Character.
- 718 Maximum Length of Repeated Subarray (the matching-run table).

## Edge cases

- Identical one-letter strings (0).
- Completely different strings (every pair of single letters).

## Related problems

- 718.
