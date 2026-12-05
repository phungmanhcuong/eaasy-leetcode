## The task

An alien language uses the 26 lowercase letters in a different order, given as a string. Decide whether a
list of words is sorted lexicographically in that order.

## Background

**A list is sorted iff every adjacent pair is in order** (the order relation is transitive), so only
`n − 1` comparisons are needed.

**Lexicographic comparison of two words `a`, `b`:**

1. find the first position where they differ; the ranks of those two letters decide;
2. if no position differs within the shorter length, the **shorter word must come first** (`"app"` before
   `"apple"`).

The second rule is the part that is usually forgotten.

**Ranks.** Precompute `rank[letter] = position in order` once: each letter comparison is then O(1).

**Translate and reuse the built-in comparison.** Mapping each alien letter to the letter (or number) of its
rank turns the alien order into the ordinary one; the language's own string / list comparison then applies
both rules correctly.

**The inverse problem** is 269 (alien dictionary): given a sorted word list, *recover* the order. The same
"first differing letter of adjacent words" gives one edge `x → y` per pair, and a topological sort produces
the alphabet; the prefix rule there is a validity check.

## Approaches

### 1. Map each letter to its rank; every adjacent pair of words must be in order (first differing letter, or prefix rule)

**Complexity.** O(total letters) time, O(1) space.

**Choose it when** asked this question.

<!-- code: compare_neighbours -->

### 2. Translate every word into its list of ranks and let the built-in comparison check the order

**Complexity.** O(total letters) time and space.

<!-- code: translate_and_compare -->

## The general form

*Ordering by a custom alphabet or rank table:*

- 953 Verifying an Alien Dictionary (check).
- 269 Alien Dictionary (derive the order: topological sort).
- 791 Custom Sort String, 1122 Relative Sort Array (sort by rank).
- 14 Longest Common Prefix (the prefix scan).
- 1370-style custom orders.

## Edge cases

- A word followed by its proper prefix (false).
- Equal adjacent words (fine).
- One word.
- A violation only in the last pair.

## Related problems

- 269 Alien Dictionary, 791 Custom Sort String, 1122.
