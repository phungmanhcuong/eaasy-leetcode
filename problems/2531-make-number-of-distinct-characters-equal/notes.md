## The task

Swap exactly one letter of `word1` with one letter of `word2`. Can both words then have the same number of different
letters?

## Background

**Only the two letters matter, not their positions.** Try every letter `a` present in `word1` with every letter `b` present
in `word2`: at most 26 × 26 pairs. Update the letter counts as if swapped, compare the numbers of different letters, and
undo.

**Swapping a letter with the same letter** changes nothing, but it still counts as a swap, so that case is tried too.

## Approaches

### 1. Only which letters are swapped matters; try every letter a from word1 with every letter b from word2 (26 x 26), update the letter counts as if swapped, and compare the numbers of different letters

**Complexity.** O(n + 26³).

<!-- code: try_letter_pairs -->

## The general form

*Effects that depend only on values, not positions: try every pair of values.*

- 2531 Make Number of Distinct Characters Equal.
- 2423 Remove Letter To Equalize Frequency.

## Edge cases

- Swapping equal letters.

## Related problems

- 2423.
