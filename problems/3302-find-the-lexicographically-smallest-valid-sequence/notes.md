## The task

Pick indexes `i₀ < i₁ < …` of `word1`, one for each letter of `word2`, so that the picked letters match `word2` except in at most one place.
Return the alphabetically smallest list of indexes, or an empty list.

## Background

**Small indexes first.** To get the smallest list, each index should be as early as possible.

**Know what the end needs.** For each position `i` of `word1`, compute how many of `word2`'s last letters can be matched exactly using
`word1[i:]` (match greedily from the right).

**Walk from the left:**

- If the letter matches, take it.
- Otherwise, if the mismatch is still unused and the rest of `word2` can be matched exactly after this position, spend the mismatch here.

## Approaches

### 1. First work out, for every position of word1, how much of word2's end can still be matched exactly from there; then walk word1 from the left, taking a letter when it matches, or spending the one allowed mismatch when the rest can still be matched exactly

**Complexity.** O(n + m).

<!-- code: suffix_then_greedy -->

## The general form

*Greedy from the left with one "joker": precompute what the suffix can still do, then use the joker as early as it is safe.*

- 3302 Find the Lexicographically Smallest Valid Sequence.
- 392 Is Subsequence.

## Edge cases

- No valid list (empty).

## Related problems

- 392.
