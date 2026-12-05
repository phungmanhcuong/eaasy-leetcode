## The task

Decide whether some **permutation of `s1`** occurs as a contiguous substring of `s2`.

## Background

The yes/no version of [problem 438](../0438-find-all-anagrams-in-a-string/README.md) (which lists every
position). Read its background; the essentials:

**A permutation of `s1` is any string with the same letter counts.** So the question is whether some window of
`s2` of length `len(s1)` has **exactly** the letter counts of `s1`.

**A fixed-size sliding window** updates the counts in O(1) per step: one letter enters on the right, one leaves
on the left.

**Comparing the counts.** Either compare two 26-entry arrays at every step (O(26) each), or maintain the
difference array together with the **number of letters whose difference is non-zero**; the window matches when
that number is 0, and each step adjusts it in O(1).

Generating the permutations of `s1` (up to `m!`) and searching for each is the trap this problem is named
after; the multiset view makes the permutations irrelevant.

**Related formulation: the shrinking window.** Another common solution lets a variable window grow and shrinks
it whenever some letter's count exceeds what `s1` allows; a window that reaches length `len(s1)` without any
excess must match exactly. It is the "at most" form of the same counts.

## Approaches

### 1. Fixed window with a balance per letter and a count of unbalanced letters

**Complexity.** O(n) time, O(alphabet) space.

**Choose it when** asked this question.

<!-- code: window_balance -->

### 2. Fixed window, comparing the two count arrays at every position

**Complexity.** O(26·n) time.

**Choose it when** a shorter version is preferred.

<!-- code: window_compare_counts -->

## The general form

See the window table in [problem 438](../0438-find-all-anagrams-in-a-string/README.md).

## Edge cases

- `s1` longer than `s2`.
- A match in the first or in the last window.
- Repeated letters in `s1` (multiplicities must match).
- The right letters present but never adjacent.

## Related problems

- 438 Find All Anagrams in a String, 76 Minimum Window Substring, 242 Valid Anagram, 30.
