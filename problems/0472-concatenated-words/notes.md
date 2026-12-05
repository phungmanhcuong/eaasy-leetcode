## The task

Given a list of distinct words, return every word that is the concatenation of **two or more shorter words**
from the same list.

## Background

**For one word this is Word Break (problem 139):** can the word be split into dictionary words? The DP over
prefixes answers it:

```text
ok[0] = true;      ok[i] = some j < i has ok[j] and word[j:i] in the dictionary
```

Applying it to every word is the solution; two details need care.

**The word must not use itself.** Every word is in the dictionary, so "split into dictionary words" is
trivially true with one piece. Two clean ways to exclude that:

- **process by increasing length**, keeping a set of the words handled so far: when a word is tested, the set
  contains only shorter words (a word can only be built from shorter ones), so it cannot use itself. Words that
  are themselves concatenations go into the set too and may serve as pieces of longer words (that is harmless:
  whatever they contribute can also be expressed with their own pieces);
- keep the full dictionary and forbid the single split "whole word" explicitly (require the first piece to be a
  proper prefix, or count pieces).

**Cost.** Word break on a word of length `L` examines O(L²) substrings, each hashed in O(L); the limits (10⁴
words of length ≤ 30, total length ≤ 10⁵) make this comfortable. A **trie** of the words speeds up the inner
step: walk the trie from each reachable position instead of hashing every substring.

**Top-down or bottom-up.** The memoised DFS over start positions is the same recurrence; it explores only
positions that are actually reachable.

## Approaches

### 1. Sort by length; test each word with word-break DP against the shorter words

**Complexity.** O(n log n) to sort; each word costs up to O(L²) set lookups.

**Choose it when** asked this question.

<!-- code: sorted_word_break -->

### 2. Depth-first search with a memo per start position; the dictionary is all words

**Complexity.** The same bound; no sorting.

**Choose it when** you prefer the recursive formulation.

<!-- code: dfs_memo -->

## The general form

*Segment a string into dictionary words:*

| Problem | Question | Tool |
|---|---|---|
| 139 Word Break | can it be done | DP over prefixes |
| 140 Word Break II | list all ways | DP / DFS + memo of lists |
| 472 Concatenated Words | which words are built from others | word break per word, shorter words first |
| 2707 Extra Characters in a String | fewest leftover characters | DP with a "skip one character" option |
| 1048 Longest String Chain, 720 Longest Word in Dictionary | words built letter by letter | sort by length + set / trie |

## Edge cases

- A word used twice as a piece (`"abab"` from `"ab"`).
- Pieces that are themselves concatenated words.
- A prefix that matches a word although the rest cannot be completed (the search must try other cuts).
- No concatenated word at all.

## Related problems

- 139 Word Break, 140 Word Break II, 208 Implement Trie, 1048 Longest String Chain.
