## The task

For each query `[l, r]` on a digit string, join the non-zero digits of `s[l..r]` into a number `x`, and return `x` times their digit sum, modulo
10⁹ + 7.

## Background

**Prefix numbers, like a rolling hash.** For every prefix, keep the number formed by its non-zero digits (mod 10⁹ + 7), how many non-zero digits it
has, and their sum. The range's number is the longer prefix's number minus the shorter one's, shifted left by the number of non-zero digits in the
range: `val[r] − val[l] · 10^(cnt[r] − cnt[l])`.

## Approaches

### 1. Keep, for every prefix, the number formed by its non-zero digits (mod 10^9 + 7), how many non-zero digits it has, and their sum; a range's number is prefix[r] - prefix[l] * 10^(count difference), like a rolling hash

**Complexity.** O(n + q).

<!-- code: prefix_numbers -->

## The general form

*Numbers formed by substrings, for many queries: prefix values plus powers of 10 (a rolling hash).*

- 3756 Concatenate Non-Zero Digits and Multiply by Sum II.
- 3754 Concatenate Non-Zero Digits and Multiply by Sum I.

## Edge cases

- A range of only zeros (0).

## Related problems

- 3754.
