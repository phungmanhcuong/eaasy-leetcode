## The task

Build `target` letter by letter. Each letter is taken from `word1` or from `word2`, and the indices taken from each word must increase. At least one
letter must come from each word. Count the ways, modulo 10⁹ + 7.

## Background

**Remember the last index used in each word.** `ways[a][b]` counts the ways to build the target so far where the last letter taken from `word1` was at
index `a − 1`, and from `word2` at index `b − 1` (`0` means none yet). Tracking the exact last index makes every way counted once.

**Next letter.** It can come from any later index of `word1` with the right letter (moving `a`), or of `word2` (moving `b`). Instead of looping over
all earlier states, keep a running sum over `a` (or `b`), so each target letter costs O(|word1| · |word2|).

**At least one from each.** At the end, add the states with `a ≥ 1` and `b ≥ 1`.

## Approaches

### 1. ways[a][b] = ways to build the target so far where the last letter taken from word1 is at index a - 1 and from word2 at index b - 1 (0 = none yet); the next target letter comes from a later matching index of either word, and prefix sums make each step O(|word1| * |word2|)

**Complexity.** O(T · L1 · L2).

<!-- code: last_index_dp -->

## The general form

*Count ways to pick letters with increasing indices: DP on the last index used, with running sums over earlier indices.*

- 3981 Count Distinct Ways to Form Target from Two Strings.
- 115 Distinct Subsequences.

## Edge cases

- Only one word has the needed letters (0).

## Related problems

- 115, 97.
