## The task

For every `i` from 0 to `n`, return the number of 1 bits in the binary representation of `i`. The follow-up
asks for O(n) in total, in one pass, without a built-in bit-count function.

## Background

Counting the bits of each number separately (problem 191) costs O(log i) per number: O(n log n) in total. The
numbers are consecutive, so each answer can **reuse the answer of a smaller number** that differs in one known
bit: a dynamic program indexed by the number itself.

Three relations, each O(1) per number:

```text
bits(i) = bits(i >> 1) + (i & 1)          drop the last bit: the rest is a smaller number
bits(i) = bits(i & (i − 1)) + 1           clear the lowest set bit (problem 191's trick)
bits(i) = bits(i − p) + 1                 p = the highest power of two ≤ i: drop the leading bit
```

All three refer to a strictly smaller index, so filling the array from 0 upwards works.

**Seeing the pattern.** Writing the answers in blocks of doubling size shows the third relation: each block is
the whole sequence so far with 1 added (the new leading bit):

```text
0 | 1 | 1 2 | 1 2 2 3 | 1 2 2 3 2 3 3 4 | …
```

**The idea to keep:** when answers are needed for *all* values in a range, look for a recurrence between them
before computing each one from scratch. The same thinking gives the sieve for primes (204), Pascal's triangle
(118) and many "for every i from 0 to n" tasks.

## Approaches

### 1. bits(i) = bits(i >> 1) + (i & 1)

**Complexity.** O(n) time; no extra space besides the result.

**Choose it when** asked this question.

<!-- code: dp_shift -->

### 2. bits(i) = bits(i & (i - 1)) + 1

**Complexity.** O(n) time.

**Choose it when** you have just explained `i & (i − 1)` for problem 191.

<!-- code: dp_clear_lowest -->

## The general form

See the bit-trick list in [problem 191](../0191-number-of-1-bits/README.md). DP over the integers with a bit
relation:

- 338 Counting Bits.
- 1310-style prefix XOR tables, 1611 Minimum One Bit Operations (recurrence on the highest bit).
- 89 Gray Code (the reflected construction block by block).
- Subset DPs: `dp[mask]` computed from `dp[mask without one bit]` (78, 698, 847).

## Edge cases

- n = 0 (the result is `[0]`).
- Powers of two (the count drops back to 1).

## Related problems

- 191 Number of 1 Bits, 231 Power of Two, 89 Gray Code, 461 Hamming Distance.
