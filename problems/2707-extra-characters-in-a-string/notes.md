## The task

Cut `s` into pieces that are dictionary words; letters that do not fit into any word are left over. Return the fewest
left-over letters.

## Background

**DP over prefixes.** For the first `i` letters, the last letter is either left over (one more than for `i − 1` letters), or
it ends a dictionary word that starts at some `j` (then the best for the first `j` letters). This is
[problem 139](../0139-word-break/README.md) with a count instead of yes/no.

## Approaches

### 1. best[i] = fewest extra letters in the first i letters: either letter i - 1 is extra (best[i - 1] + 1), or the prefix ends with a dictionary word (best[i - len(word)])

**Complexity.** O(n² · L) with substring checks.

<!-- code: prefix_dp -->

## The general form

See [problem 139](../0139-word-break/README.md): split a string into dictionary words: DP over prefixes.

- 2707 Extra Characters in a String.
- 139 Word Break.

## Edge cases

- No word fits (every letter is extra).

## Related problems

- 139.
