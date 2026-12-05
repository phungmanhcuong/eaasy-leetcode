## The task

For each query `[left, right, k]`: the substring `s[left..right]` may be **rearranged freely** and at most
`k` of its letters may be **replaced**. Can it be made a palindrome?

## Background

**Palindromes by rearrangement depend only on parities.** A multiset of letters can be arranged into a
palindrome iff at most one letter has an odd count. With `d` letters of odd count:

- one replacement turns one odd letter into another odd letter, making **two** counts even;
- so `⌊d / 2⌋` replacements are necessary and sufficient (if `d` is odd, one letter stays in the middle).

```text
answer = (d / 2 ≤ k)
```

**Parities over a range: prefix XOR.** Only the parity of each letter's count matters: 26 bits. Let
`prefix[i]` be the mask of parities in `s[0..i)`. Then the parity mask of `s[left..right]` is

```text
prefix[right + 1] XOR prefix[left]
```

and `d` is its number of set bits. O(1) per query after an O(n) pass.

**Why XOR works as a "range difference".** XOR is addition modulo 2 on each bit; prefix XOR is to parity
what prefix sums are to counts.

**Parity masks elsewhere.** 1371 (longest substring with even vowel counts: first occurrence of each mask),
1915 (wonderful substrings: masks differing in at most one bit), 1542 (longest awesome substring), 1457
(pseudo-palindromic paths in a tree), 266.

## Approaches

### 1. Prefix XOR masks of letter parities; a substring needs (number of letters with odd count) / 2 replacements

**Complexity.** O(n + q) time, O(n) space.

<!-- code: prefix_parity_masks -->

## The general form

*Palindrome-by-rearrangement questions: bit mask of count parities; ranges by prefix XOR.*

- 1177 Can Make Palindrome from Substring (queries).
- 1915 Number of Wonderful Substrings, 1542 Find Longest Awesome Substring.
- 1371 Find the Longest Substring Containing Vowels in Even Counts.
- 266 Palindrome Permutation, 409 Longest Palindrome.

## Edge cases

- A single character (always possible).
- Exactly one odd letter (no replacement needed).
- `k` larger than the substring allows (still true).
- Even number of odd letters (`d / 2` replacements, nothing left over).

## Related problems

- 1915, 1542, 1371, 266.
