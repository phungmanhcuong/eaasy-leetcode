## The task

Given a list of lowercase words, return the largest value of `len(a) · len(b)` over pairs of words that have
**no letter in common**, or 0 if there is no such pair.

## Background

All pairs must be examined in the worst case (n ≤ 1000: half a million pairs), so the work per pair decides the
running time. Testing "no common letter" by comparing the words costs up to 26 or more steps; the point of the
problem is to make that test **one machine operation**.

**A set of letters is a 26-bit number.** Give each word a mask in which bit `k` is set when the word contains
the `k`-th letter:

```text
"abcw"  →  …0100 0000 0000 0000 0000 0111          "xtfn"  →  bits f, n, t, x
"abcw" & "xtfn" = 0      →  disjoint
```

Then

| Set operation | Bit operation |
|---|---|
| intersection | `a & b` |
| union | `a \| b` |
| disjoint? | `(a & b) == 0` |
| is `a` a subset of `b`? | `(a & b) == a` |
| add letter `k` | `a \| (1 << k)` |
| size | number of set bits |

Building the masks costs O(total length); each pair then costs O(1).

**Fewer candidates.** Words with the **same letter set** are interchangeable for the test, and only the longest
of them can be in the best pair. Keeping a map *mask → longest length* shrinks the quadratic part to the number
of distinct letter sets, which helps when many words use the same letters.

## Approaches

### 1. One 26-bit mask per word; two words share no letter when the masks AND to zero

**Complexity.** O(L) for the masks (L = total length) plus O(n²) pair tests; O(n) space.

**Choose it when** asked this question.

<!-- code: bitmasks -->

### 2. Keep only the longest word of each letter set, then compare the sets

**Complexity.** O(L + d²) for `d` distinct letter sets (d ≤ n).

**Choose it when** the input has many words over few letter sets.

<!-- code: best_per_mask -->

## The general form

*Represent a small set as the bits of an integer so that set tests become single operations:*

- 318 Maximum Product of Word Lengths (disjoint sets).
- 1178 Number of Valid Words for Each Puzzle (enumerate the sub-masks of a puzzle).
- 1239 Maximum Length of a Concatenated String with Unique Characters (masks + backtracking).
- 2135 Count Words Obtained After Adding a Letter (mask with one bit removed, looked up in a set).
- 78 Subsets, 847 Shortest Path Visiting All Nodes, 698: a mask as "which elements are used" in a search or DP.

## Edge cases

- No valid pair (the answer is 0).
- Words with repeated letters (the mask ignores the repeats, the length does not).
- Two words with the same letters.
- The longest word overlapping with everything.

## Related problems

- 1178 Number of Valid Words for Each Puzzle, 1239, 2135, 136 Single Number.
