## The task

`n` is given in binary as `s`. One operation replaces `x` with the number of 1 bits in `x`. A positive number is *k-reducible* if at most `k`
operations bring it to 1. Count the k-reducible numbers below `n`, modulo 10⁹ + 7.

## Background

**Only the number of 1 bits matters.** After one operation, `x` becomes `c` = its count of 1 bits, which is at most about 800. For each `c`, work
out how many more operations bring it to 1. Then `x` is good when `1 + steps[c] ≤ k` (the number 1 itself needs 0 operations and is counted
with `c = 1`).

**Count numbers below `n` with exactly `c` ones.** Walk the bits of `s`. At each 1, we may put a 0 instead; then every later bit is free, so
there are `C(rest, c − ones so far)` such numbers.

## Approaches

### 1. One operation turns x into its number of 1 bits, so x is k-reducible when its 1-bit count c needs at most k - 1 more steps to reach 1; count the numbers below n with each c by walking the bits of s (binomial coefficients), and add up the good c

**Complexity.** O(L²) for `L` bits.

<!-- code: popcount_count -->

## The general form

*Count numbers below a bound by their number of 1 bits: walk the bound's bits, use binomial coefficients.*

- 3352 Count K-Reducible Numbers Less Than N.
- 2376 Count Special Integers.

## Edge cases

- `n = 1` (nothing below it).

## Related problems

- 2376.
