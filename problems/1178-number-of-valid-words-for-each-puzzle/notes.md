## The task

A word is *valid* for a puzzle (a string of 7 distinct letters) if it contains the puzzle's **first letter**
and **every letter of the word occurs in the puzzle**. For each puzzle count the valid words (up to 10⁵
words, 10⁴ puzzles).

## Background

**Only the set of letters of a word matters.** Represent it as a 26-bit mask. Validity becomes:

```text
first-letter bit ∈ wordMask      and      wordMask ⊆ puzzleMask
```

**Pairwise checking is too slow** (10⁹ pairs). Turn the loop around:

1. **Group the words by mask** in a hash map `mask → count`.
2. A puzzle has only 7 letters, so it has `2⁷ = 128` subsets; those containing the first letter are
   `2⁶ = 64`. For each puzzle, **enumerate these 64 masks** and add up the counts.

Total work: O(words · length + puzzles · 64).

**Submask enumeration.**

```text
sub = rest
loop:  use (sub | first);   if sub == 0: stop;   sub = (sub − 1) & rest
```

`(sub − 1) & rest` steps to the next smaller submask of `rest`; the loop visits each exactly once
(see [problem 982](../0982-triples-with-bitwise-and-equal-to-zero/README.md)).

**Which side to enumerate.** The subsets of the *small* object (the 7-letter puzzle), looked up in a hash
of the *many* objects (the words). The alternative, a trie of sorted word letter sets searched by each
puzzle, has the same flavour.

## Approaches

### 1. Count the words by their letter set; for each puzzle enumerate the subsets of its letters that contain the first letter

**Complexity.** O(total word length + puzzles · 2⁶) time.

<!-- code: submasks_of_puzzle -->

## The general form

*Subset relations between small letter sets: bit masks, hash counts, submask enumeration.*

- 1178 Number of Valid Words for Each Puzzle.
- 982 Triples with Bitwise AND Equal To Zero.
- 2135 Count Words Obtained After Adding a Letter (masks with one bit removed).
- 318 Maximum Product of Word Lengths (disjoint masks).
- 1239 Maximum Length of a Concatenated String with Unique Characters.

## Edge cases

- Words with repeated letters (the mask ignores multiplicity).
- Words with more than 7 distinct letters (never valid).
- Words lacking the puzzle's first letter.
- Identical words (each counted).

## Related problems

- 982, 2135, 318, 78 Subsets.
