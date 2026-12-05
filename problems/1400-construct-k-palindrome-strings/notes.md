## The task

Can you use **all** the letters of `s` to build exactly `k` non-empty palindromes?

## Background

**Two limits.**

- **At most `len(s)` palindromes:** each needs at least one letter.
- **At least as many palindromes as there are letters with an odd count:** in a palindrome, every letter
  appears an even number of times except possibly **one** letter in the middle. So each letter with an odd
  count needs its own palindrome to sit in the middle of.

**These two limits are also enough.** Start with one palindrome per odd letter (each odd letter in a middle),
spread the paired letters around them; if more palindromes are needed, break pairs off into new small
palindromes (a single letter or a pair like `aa` is a palindrome). Every `k` between the two limits works.

**Related:** 409 (longest palindrome from letters), 266, 1177.

## Approaches

### 1. Possible iff k is at most the length and at least the number of letters with an odd count

**Complexity.** O(n) time, O(1) space.

<!-- code: odd_count_bounds -->

## The general form

*Palindromes from a bag of letters: count the letters with odd counts.*

- 1400 Construct K Palindrome Strings.
- 409 Longest Palindrome.
- 266 Palindrome Permutation.
- 1177 Can Make Palindrome from Substring.

## Edge cases

- `k` larger than the string.
- `k` equal to the length (one letter each).
- Every letter with an odd count.

## Related problems

- 409, 266, 1177.
