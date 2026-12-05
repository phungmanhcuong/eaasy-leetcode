## The task

Given a list of **distinct** words, return all ordered pairs of different indices `(i, j)` such that
`words[i] + words[j]` is a palindrome.

## Background

**Brute force** tests all n² ordered pairs, each in O(k) for word length k: with n = 5000 and k = 300 that is
billions of character comparisons. The better solution turns "find a partner" into a **dictionary lookup**.

**What must the partner look like?** Suppose `a + b` is a palindrome and `a` is the longer word (or equal). Then

```text
a = [ reverse(b) ][ middle ]        b          →   the middle part must itself be a palindrome
```

`a` begins with the reverse of `b`, and whatever is left of `a` in the middle reads the same both ways. The
symmetric case: when `b` is longer, `b` ends with the reverse of `a` and the remainder at the front of `b` is a
palindrome.

**So: cut every word in every possible place.** For a word `w = left + right`:

- if `left` is a palindrome, then `reverse(right) + w` is a palindrome: look up `reverse(right)` among the
  words; if found at index `j`, record `(j, i)`;
- if `right` is a palindrome, then `w + reverse(left)` is a palindrome: look up `reverse(left)`; record
  `(i, j)`.

Each word contributes `k + 1` cuts, each with an O(k) palindrome test and an O(k) lookup: O(n·k²) in total,
independent of n². Storing the **reversed** words as keys lets the lookup use the plain substring.

**The duplicate trap.** Two words that are exact reverses of each other (`"abcd"`, `"dcba"`) would be reported
twice per ordered pair: once with the empty palindrome on the left (cut = 0) and once with the empty palindrome
on the right (cut = length), from each word's side. Allowing the empty remainder on **one side only** (here:
skip `cut == length` in the second test) reports each ordered pair exactly once.

**Other traps.** A word must not pair with itself (`j != i`): a palindromic word is its own reverse. The **empty
word** pairs with every palindromic word on both sides; the cut loop handles it without special code.

**A trie of reversed words** achieves the same bound and avoids building substrings; the hash map version is the
one to write first.

## Approaches

### 1. For each word and each cut: one side is a palindrome and the reverse of the other side is a word

**Complexity.** O(n·k²) time, O(n·k) space for the map.

**Choose it when** asked this question.

<!-- code: hash_split -->

### 2. Check every ordered pair

**Complexity.** O(n²·k): correct, and too slow for the full limits (marked slow). It is the reference for the
tests.

<!-- code: brute_force -->

## The general form

*Find pairs whose combination has a property, by computing for each item what its partner must be and looking
it up:*

- 1 Two Sum (partner = target − x).
- 336 Palindrome Pairs (partner = reverse of one side, when the other side is a palindrome).
- 2131 Longest Palindrome by Concatenating Two Letter Words (partner = the reversed word, with counts).
- 1065 / 139-style dictionary matching of prefixes, 212 Word Search II (a trie when many prefixes are tested).
- 214 Shortest Palindrome (the longest palindromic prefix of one string).

## Edge cases

- The empty word.
- A word and its exact reverse (each ordered pair once).
- A palindromic word (not with itself).
- Partners shorter than the word, on either side.

## Related problems

- 5 Longest Palindromic Substring, 214 Shortest Palindrome, 2131, 131 Palindrome Partitioning.
