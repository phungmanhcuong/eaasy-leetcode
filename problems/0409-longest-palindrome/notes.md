## The task

Given a string of upper- and lower-case letters, return the length of the longest palindrome that can be
**built from its letters** (any order, each letter used at most as often as it occurs). Case matters.

## Background

**What a palindrome looks like as a multiset.** Positions `i` and `n − 1 − i` hold the same letter: letters are
used in **pairs**, except possibly one letter in the middle of an odd-length palindrome. So:

```text
length = 2 · (number of pairs available)  +  (1 if any letter is left over)
```

A letter occurring `c` times supplies `⌊c / 2⌋` pairs. Letters with an **odd** count are not wasted: all but one
of their copies are used (`aaa` contributes one pair, and the third `a` can be the centre). The classic mistake
is to use only the even counts plus one odd count.

**"Is anything left over?"** is simply "is the total of the pairs smaller than the length of the string?".

This is a counting question, not a construction: the order of the letters in the input is irrelevant, and the
palindrome itself is never built. The same parity argument answers the reverse question, *can the letters be
arranged into a palindrome at all?* (problem 266): yes exactly when at most one letter has an odd count.

**One pass with a set.** Keep the set of letters seen an odd number of times so far. When a letter arrives that
is already in the set, a pair is complete: remove it and add 2. At the end a non-empty set provides the centre.
This is the toggle idea of problem 136 / 391.

## Approaches

### 1. Use every pair of equal letters, plus one single letter for the centre

**Complexity.** O(n) time, O(1) space (a table for the alphabet).

**Choose it when** asked this question.

<!-- code: count_pairs -->

### 2. Toggle letters in a set: each completed pair adds 2

**Complexity.** O(n) time, O(1) space (at most 52 letters).

**Choose it when** you want a single pass without a second loop over the counts.

<!-- code: odd_set -->

## The general form

*Palindromes from a multiset of letters: count the pairs and the odd counts.*

- 409 Longest Palindrome (longest that can be built).
- 266 Palindrome Permutation (can all letters be used? at most one odd count).
- 1400 Construct K Palindrome Strings (between `number of odd counts` and `n` palindromes are possible).
- 2131 Longest Palindrome by Concatenating Two Letter Words (pairs of words, one symmetric word in the centre).
- 1177 Can Make Palindrome from Substring (odd counts in a range, by prefix parity masks).

## Edge cases

- All letters different (length 1).
- Only even counts (no centre).
- Several odd counts (each gives its pairs; only one centre in total).
- Upper and lower case are different letters.

## Related problems

- 266 Palindrome Permutation, 1400 Construct K Palindrome Strings, 2131, 5 Longest Palindromic Substring.
