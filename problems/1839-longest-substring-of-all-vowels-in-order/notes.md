## The task

A substring is *beautiful* if it contains all five vowels and they appear in order: all `a`s, then all `e`s, then
`i`, `o`, `u`. Return the longest beautiful substring's length, or 0.

## Background

**The vowels are in alphabetical order**, so "in order" means the letters never go backwards. Scan once:

- if the letter is smaller than the previous one, a new run starts;
- otherwise the run grows, and if the letter is bigger, one more kind of vowel has appeared.

A run counts once it has all 5 kinds. (A skipped vowel, like `a → i`, still increases the count by only 1, so such
runs never reach 5.)

## Approaches

### 1. Scan once; extend the current run while letters do not go backwards in a-e-i-o-u, counting distinct vowels; a run counts when it has all 5

**Complexity.** O(n) time, O(1) space.

<!-- code: ordered_run -->

## The general form

*Longest run with an ordering rule: one scan, reset when the rule breaks.*

- 1839 Longest Substring Of All Vowels in Order.
- 1800 Maximum Ascending Subarray Sum.

## Edge cases

- A vowel skipped (never beautiful).

## Related problems

- 1800.
