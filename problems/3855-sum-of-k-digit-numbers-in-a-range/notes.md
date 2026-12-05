## The task

Form every `k`-digit string whose digits all come from `l..r` (leading zeros allowed). Return the sum of their values, modulo 10⁹ + 7.

## Background

**Each position on its own.** With `m = r − l + 1` allowed digits, each position holds each digit in exactly `m^(k−1)` of the numbers. So one
position adds `(l + … + r) · m^(k−1)` times its place value.

**All positions.** The place values add up to `1 + 10 + … + 10^(k−1) = (10^k − 1)/9`. Division mod a prime uses the inverse of 9 (Fermat). Fast
powers handle `k` up to 10⁹.

## Approaches

### 1. Each of the k positions holds every allowed digit equally often (m^(k-1) times each, with m allowed digits); so the total is (digit sum) * m^(k-1) * 111...1 (k ones), all mod 10^9 + 7

**Complexity.** O(log k).

<!-- code: per_position_sum -->

## The general form

*Sum over all combinations: count how often each piece appears in each position.*

- 3855 Sum of K-Digit Numbers in a Range.
- 1922 Count Good Numbers.

## Edge cases

- Only the digit 0 (sum 0).

## Related problems

- 1922.
