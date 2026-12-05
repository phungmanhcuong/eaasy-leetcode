## The task

A subsequence is *ideal* if every two neighbouring letters in it are at most `k` apart in the alphabet. Return the length
of the longest ideal subsequence.

## Background

**Only the last letter matters** for what can come next. Keep `best[c]` = the longest ideal subsequence so far that ends
with letter `c`. A new letter `c` can follow any subsequence ending with a letter from `c − k` to `c + k`.

## Approaches

### 1. best[c] = the longest ideal subsequence so far ending with letter c; a new letter extends the best one ending within k letters of it

**Complexity.** O(26 · n).

<!-- code: best_per_letter -->

## The general form

*Longest subsequence with a rule between neighbours: DP keyed by the last item's value.*

- 2370 Longest Ideal Subsequence.
- 1218 Longest Arithmetic Subsequence of Given Difference.

## Edge cases

- `k = 0` (only equal letters).

## Related problems

- 1218.
