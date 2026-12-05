## The task

Count the numbers from 0 to `n` whose binary form (without leading zeros) reads the same both ways.

## Background

**A palindrome is fixed by its first half.** For length `l`, the first bit is 1 and the rest of the first `⌈l/2⌉` bits are free: `2^(⌈l/2⌉ − 1)`
palindromes.

- Every length shorter than `n`'s is fully below `n`.
- For `n`'s own length, every first half smaller than `n`'s first half gives a smaller palindrome. `n`'s own first half gives one more, if its
  palindrome is not above `n`.

Add 1 for the number 0.

## Approaches

### 1. A binary palindrome is fixed by its first half; shorter lengths are all below n (2^(half - 1) each), and for n's own length count the halves up to n's half, minus one if that last palindrome is above n; add 1 for the number 0

**Complexity.** O(log n).

<!-- code: by_length_and_half -->

## The general form

*Count palindromes up to n: count by length, then compare first halves at n's own length.*

- 3677 Count Binary Palindromic Numbers.
- 906 Super Palindromes.

## Edge cases

- `n = 0` (1).

## Related problems

- 906.
