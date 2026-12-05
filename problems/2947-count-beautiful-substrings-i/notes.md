## The task

A substring is *beautiful* if it has as many vowels as consonants, and (vowels × consonants) is divisible by `k`. Count the beautiful
substrings.

## Background

**The string is short** (at most 1000 letters), so check every substring. Fix the start and grow the end, keeping the vowel count.
For the big version, see [problem 2949](../2949-count-beautiful-substrings-ii/README.md).

## Approaches

### 1. Fix the start, grow the end, and count vowels and consonants as you go; count the substrings with equal counts and (vowels * consonants) % k == 0

**Complexity.** O(n²).

<!-- code: all_substrings -->

## The general form

*Count substrings with a condition on letter counts: fix the start, grow the end.*

- 2947 Count Beautiful Substrings I.
- 2949 Count Beautiful Substrings II.

## Edge cases

- No vowels (0).

## Related problems

- 2949.
