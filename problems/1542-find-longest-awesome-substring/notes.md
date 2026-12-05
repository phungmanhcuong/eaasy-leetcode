## The task

A substring is *awesome* if its digits can be rearranged into a palindrome. Return the length of the
longest awesome substring.

## Background

**When can digits form a palindrome?** When at most one digit appears an odd number of times.

**Parity masks over prefixes** (as in
[problem 1371](../1371-find-the-longest-substring-containing-vowels-in-even-counts/README.md)). Keep a 10-bit
mask: bit `d` says whether digit `d` has appeared an odd number of times so far. For a substring between two
prefixes, the digits with odd counts are exactly the bits where the two masks **differ**.

So a substring ending here is awesome when the earlier mask is

- **equal** to the current one (all counts even), or
- **one bit different** (exactly one odd count): try all 10 bits.

For the longest substring, use the **earliest** prefix with each mask.

**Related:** 1371, 1915 (count such substrings), 1177.

## Approaches

### 1. A 10-bit mask of digit parities; a substring can be rearranged into a palindrome when its two end masks are equal or differ in one bit; remember the first index of each mask

**Complexity.** O(10 · n) time, O(1024) space.

<!-- code: parity_mask_one_bit -->

## The general form

See [problem 1371](../1371-find-the-longest-substring-containing-vowels-in-even-counts/README.md): parity
masks over prefixes; "at most one odd" means "differ in at most one bit".

- 1542 Find Longest Awesome Substring.
- 1915 Number of Wonderful Substrings.
- 1371 Find the Longest Substring Containing Vowels in Even Counts.

## Edge cases

- One digit (1).
- The whole string works.

## Related problems

- 1915, 1371.
