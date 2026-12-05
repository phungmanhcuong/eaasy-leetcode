## The task

Return the start indices of all substrings of `s` that are anagrams of `p`.

## Background

**An anagram is a multiset.** Two strings are anagrams exactly when their letter counts are equal (problem
242). An anagram of `p` inside `s` is a window of **length exactly `len(p)`** whose counts equal those of `p`.

**A fixed-size sliding window.** Slide a window of length `m = len(p)` across `s`. Moving it one step changes
the counts by **one letter in and one letter out**: O(1) per step instead of recounting `m` letters.

**Comparing the counts.** Two levels of refinement:

- compare the two 26-entry arrays at every position: O(26) per step, simple and fast enough;
- keep a single array of **balances** (window count minus needed count) together with the number of letters
  whose balance is non-zero. A step touches two balances and adjusts that number accordingly; the window is an
  anagram exactly when it is 0. This makes each step O(1) regardless of the alphabet size, which matters for
  large alphabets (Unicode text, problem 76 with arbitrary characters).

**The bookkeeping rule** for the "unbalanced" counter: it changes only when a balance **becomes zero** or
**stops being zero**. Wrapping the update in a helper that reports this transition removes the usual
before/after mistakes.

This is the template for every *fixed-length window compared with a pattern's multiset*: problem 567 asks
whether such a window exists, problem 30 does it with words instead of letters, and problem 76 lets the window
grow and shrink (containment instead of equality).

## Approaches

### 1. Fixed window with a balance per letter and a count of unbalanced letters

**Complexity.** O(n) time, O(alphabet) space.

**Choose it when** asked this question.

<!-- code: window_mismatch_counter -->

### 2. Fixed window, comparing the two count arrays at every position

**Complexity.** O(26·n) time.

**Choose it when** a shorter version is preferred; the alphabet is small.

<!-- code: window_compare_counts -->

## The general form

See the multiset table in [problem 383](../0383-ransom-note/README.md). *Windows compared with a multiset:*

| Problem | Window | Condition |
|---|---|---|
| 438 Find All Anagrams in a String | fixed length | counts equal: list all |
| 567 Permutation in String | fixed length | counts equal: does one exist |
| 30 Substring with Concatenation of All Words | fixed length, word-sized steps | word counts equal |
| 76 Minimum Window Substring | variable | counts contain the pattern's: shortest |
| 1456 Maximum Number of Vowels in a Substring of Given Length | fixed length | a simple running count |

## Edge cases

- `p` longer than `s`.
- Overlapping matches.
- Repeated letters in `p` (multiplicities must match).
- A match in the last window.

## Related problems

- 567 Permutation in String, 242 Valid Anagram, 76 Minimum Window Substring, 30.
