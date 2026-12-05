## The task

A string is *balanced* if every letter in it appears the same number of times. Cut `s` into the fewest balanced pieces.

## Background

**DP over prefixes.** `best[i]` is the fewest pieces for the first `i` letters. The last piece is some `s[j..i−1]`.

**Checking a piece fast.** Grow the last piece one letter to the left at a time, keeping letter counts, the biggest count, and the number of
different letters. The piece is balanced exactly when (biggest count) × (different letters) = its length.

## Approaches

### 1. best[i] = fewest pieces for the first i letters; for each end i, grow the last piece to the left, keeping letter counts; the piece is balanced when (biggest count) x (different letters) equals its length

**Complexity.** O(n²).

<!-- code: balanced_dp -->

## The general form

*Fewest pieces of a given kind: DP over prefixes, checking pieces while growing them.*

- 3144 Minimum Substring Partition of Equal Character Frequency.
- 2767 Partition String Into Minimum Beautiful Substrings.

## Edge cases

- One letter (1 piece).

## Related problems

- 2767.
