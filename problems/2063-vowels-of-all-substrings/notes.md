## The task

Add up the number of vowels over every substring of `word`.

## Background

**Count per letter instead of per substring.** A letter at index `i` is inside every substring that starts at or
before `i` (`i + 1` choices) and ends at or after `i` (`n − i` choices). So each vowel adds `(i + 1) · (n − i)`. The
total can exceed 32 bits.

## Approaches

### 1. A vowel at index i is inside (i + 1) * (n - i) substrings; add that for every vowel

**Complexity.** O(n).

<!-- code: contribution -->

## The general form

*Sums over all substrings: count how many substrings each position belongs to.*

- 2063 Vowels of All Substrings.
- 828 Count Unique Characters of All Substrings of a Given String.
- 1588 Sum of All Odd Length Subarrays.

## Edge cases

- No vowels (0).

## Related problems

- 828, 1588.
