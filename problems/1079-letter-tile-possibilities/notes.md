## The task

Each tile shows a letter. Count the distinct **non-empty sequences** of letters that can be formed with
some or all of the tiles (`n ≤ 7`).

## Background

**Sequences of a multiset.** Tiles with the same letter are interchangeable, so sequences must be counted
by their **letters**, not by which physical tiles were used.

**Backtrack on letter counts, not on tiles.** Keep `count[letter]`. To extend the current sequence, choose a
**letter** that still has tiles left (each distinct letter once per position), use one, recurse, and put it
back:

```text
extend():  total = 0
           for each letter with count > 0:
               count -= 1;  total += 1 + extend();  count += 1
           return total
```

Each branch corresponds to a distinct next letter, so no sequence is generated twice: no set, no sorting,
no "skip duplicates" condition. This is the cleanest way to enumerate permutations of a multiset (compare
47, where the same effect is obtained by sorting and skipping equal neighbours).

**Brute force for comparison.** Generate all arrangements of all lengths over the tile *positions* and
deduplicate with a set: at most `Σ P(7, k) = 13,699` strings, perfectly fine at this size.

**Closed form.** For a chosen multiset of letters with multiplicities `c₁, c₂, …` and total `k`, the number
of arrangements is the multinomial `k! / (c₁! c₂! …)`; summing over all sub-multisets (a small DP over
letters and lengths) gives the count without any enumeration, which matters for larger `n`.

## Approaches

### 1. Backtrack over the counts of each letter: every choice of a next letter is one new sequence plus all its extensions

**Complexity.** Proportional to the number of sequences; O(n) recursion depth.

**Choose it when** asked this question.

<!-- code: counts_backtracking -->

### 2. Generate the arrangements of every length and collect them in a set

**Complexity.** Up to `Σ P(n, k)` strings stored.

<!-- code: set_of_permutations -->

## The general form

*Enumerate or count arrangements of a multiset without duplicates: branch on distinct values with
remaining counts.*

- 1079 Letter Tile Possibilities (all lengths).
- 47 Permutations II (full length).
- 90 Subsets II, 40 Combination Sum II (subsets with duplicates).
- 996 Number of Squareful Arrays (with an adjacency condition).
- 267 Palindrome Permutation II.

## Edge cases

- One tile (1).
- All tiles equal (`n` sequences: one per length).
- All tiles different (`Σ P(n, k)`).

## Related problems

- 47 Permutations II, 90 Subsets II, 46 Permutations.
