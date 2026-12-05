## The task

A string is *valid* if it is a prefix of some word. Build `target` by joining the fewest valid strings, or return −1.

## Background

**A trie holds every prefix.** Put all words in a trie. Every path from the root is a valid string.

**DP over the target.** `best[i]` = fewest pieces for the first `i` letters. From each position `i` that can be reached, walk down the trie
along the target. Every step is a valid piece, so each position on the way can be reached with one more piece.

For long inputs, see [problem 3292](../3292-minimum-number-of-valid-strings-to-form-target-ii/README.md).

## Approaches

### 1. Put all words in a trie; best[i] = fewest pieces for the first i letters; from each reachable i, walk the trie along the target, and every step is a valid piece ending there

**Complexity.** O(n · L), where `L` is the longest word.

<!-- code: trie_walk -->

## The general form

*Build a string from prefixes of given words: a trie plus DP over positions.*

- 3291 Minimum Number of Valid Strings to Form Target I.
- 139 Word Break.

## Edge cases

- The target cannot be built (−1).

## Related problems

- 3292, 139.
