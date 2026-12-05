## The task

Word `a` is a *predecessor* of word `b` if inserting exactly one letter anywhere in `a` gives `b`. Return
the length of the longest chain of words (from the given list) in which each word is a predecessor of the
next.

## Background

**A longest path in a DAG.** Edges go from a word to the words one letter longer that contain it; lengths
strictly increase, so there are no cycles. Processing the words **in order of length** is a topological
order, and

```text
chain[w] = 1 + max( chain[p] for predecessors p of w that are in the list )
```

**Find predecessors by deletion, not by comparison.** Comparing every pair of words is O(n² · L). Instead,
for a word of length `L` generate its `L` possible predecessors (delete each letter in turn) and look them
up in a hash map: O(L²) per word (L candidates of length L), O(n · L²) overall. With n ≤ 1000 and L ≤ 16
that is tiny.

**"Generate neighbours and look them up" vs. "compare all pairs"** is the standard trade when the
neighbourhood of an item is small: 127 (word ladder: change one letter), 720 (longest word built one letter
at a time), 1554, 2301.

**Top-down alternative.** Memoised DFS from each word downward by deletions: the same states, no sorting
needed.

## Approaches

### 1. Process the words by increasing length; a word's chain is one longer than the best chain of any word obtained by deleting one letter

**Complexity.** O(n · L²) time, O(n · L) space.

<!-- code: dp_by_deleting_a_letter -->

## The general form

See the table in [problem 1027](../1027-longest-arithmetic-subsequence/README.md): longest chains.

- 1048 Longest String Chain (predecessor = delete one letter).
- 720 Longest Word in Dictionary (predecessor = drop the last letter).
- 127 Word Ladder (neighbours = change one letter; shortest path).
- 368 Largest Divisible Subset, 354 Russian Doll Envelopes.
- 329 Longest Increasing Path in a Matrix (longest path in a DAG).

## Edge cases

- No two words related (1).
- Words of equal length (never chained).
- A missing intermediate length.
- Same letters in a different order (not a predecessor).

## Related problems

- 720, 127 Word Ladder, 300 Longest Increasing Subsequence.
