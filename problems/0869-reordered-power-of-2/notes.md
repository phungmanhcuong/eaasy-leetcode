## The task

Decide whether the digits of `n` can be reordered (without a leading zero) to form a **power of two**.

## Background

**Turn "some permutation equals X" into "the same multiset of digits as X".** Two numbers are rearrangements
of each other iff their digit multisets are equal: compare a **canonical signature**, such as the sorted digit
string or a count per digit (the anagram test of problem 242).

**The candidate set is tiny.** There are only 30 powers of two up to 10⁹. Compute the signature of `n` once
and compare with the signature of each power: about 30 small comparisons.

**Leading zeros take care of themselves.** A power of two never starts with 0, and equal multisets imply equal
lengths, so any match is a legitimate rearrangement of all the digits of `n`.

**The brute force** generates all permutations of the digits (up to 10! = 3.6 million) and tests each with the
single-bit trick `x & (x − 1) == 0`: correct, slow, and a useful oracle.

**The pattern.** *When one side of a "can it be rearranged into …" question ranges over a small, enumerable
set, canonicalise both sides and compare.* 49 (group anagrams), 2284-style signatures, 1296; with a huge
target set one would instead generate arrangements with pruning.

## Approaches

### 1. Compare the sorted digits of n with the sorted digits of every power of two

**Complexity.** About 30 comparisons of strings of at most 10 digits.

**Choose it when** asked this question.

<!-- code: digit_signature -->

### 2. Try every arrangement of the digits and test for a power of two

**Complexity.** O(d! · d) for `d` digits (marked slow).

<!-- code: try_permutations -->

## The general form

*Equality up to rearrangement: compare canonical forms.*

- 869 Reordered Power of 2 (sorted digits against 30 targets).
- 242 Valid Anagram, 49 Group Anagrams.
- 438 Find All Anagrams in a String, 567 Permutation in String (the same test over a sliding window).
- 1128 Number of Equivalent Domino Pairs (sorted pair).
- 2094 Finding 3-Digit Even Numbers (enumerate targets, check digit availability).

## Edge cases

- Numbers containing zeros (a zero can never lead).
- Numbers that already are powers of two.
- The largest input (10 digits).

## Related problems

- 242 Valid Anagram, 49 Group Anagrams, 231 Power of Two.
