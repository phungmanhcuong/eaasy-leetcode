## The task

Choose some of the given strings and concatenate them so that the result has **no repeated character**.
Return the maximum possible length.

## Background

**Only letter sets matter.** A concatenation has unique characters iff the chosen words each have unique
characters and their letter sets are **pairwise disjoint**. Encode each usable word as a 26-bit mask; a word
with a repeated letter is discarded at once.

**Search over subsets.** With at most 16 words there are at most 2¹⁶ subsets. Two equivalent ways:

- **backtracking:** for each word, skip it, or take it if `used & mask == 0`;
- **set of reachable masks:** start with `{0}`; for each word add `r | mask` for every reachable `r`
  disjoint from it. The set never exceeds the number of distinct reachable letter sets.

The answer is the largest popcount.

**Greedy fails.** Taking the longest word first can block several shorter words that together are longer.

**Bitmask set operations** (disjointness `a & b == 0`, union `a | b`, size `popcount`) are the tools of 318
(maximum product of word lengths), 1178, 2002, 1255 (maximum score words).

## Approaches

### 1. Turn each word with distinct letters into a 26-bit mask; backtrack over the words, adding a word only if its mask is disjoint from the current one

**Complexity.** O(2ⁿ) in the worst case, n ≤ 16.

<!-- code: masks_and_backtracking -->

## The general form

*Choose items with disjoint resource sets: bit masks + subset search.*

- 1239 Maximum Length of a Concatenated String with Unique Characters.
- 318 Maximum Product of Word Lengths.
- 1255 Maximum Score Words Formed by Letters.
- 1125 Smallest Sufficient Team.

## Edge cases

- Words with repeated letters (never usable).
- Duplicate words (at most one of them).
- A single 26-letter word.

## Related problems

- 318, 1255, 78 Subsets.
