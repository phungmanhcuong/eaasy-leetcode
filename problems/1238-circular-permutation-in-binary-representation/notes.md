## The task

Return a permutation of `0 … 2ⁿ − 1` that starts with `start`, in which every two consecutive numbers (and
also the last and the first) differ in exactly one bit.

## Background

**The reflected Gray code.** `g(i) = i XOR (i >> 1)` lists all `n`-bit numbers so that consecutive ones
differ in a single bit, and `g(2ⁿ − 1) = 100…0` differs from `g(0) = 0` in one bit too: the sequence is a
**cycle** (a Hamiltonian cycle of the hypercube). See 89.

**Moving the start.** XOR with a fixed value is a bijection on `n`-bit numbers that **preserves bit
differences**: `(a ^ s) ^ (b ^ s) = a ^ b`. So `g(i) ^ start` is still a one-bit-step cycle, and its first
element is `0 ^ start = start`.

**Alternative.** Generate the Gray code and rotate it so that it begins at `start`: equally valid, since
the sequence is cyclic.

**Checking.** Many answers exist: the tests check the permutation, the first element and every step
(including the wrap-around).

## Approaches

### 1. The Gray code i ^ (i >> 1) changes one bit per step and is cyclic; XOR every element with start

**Complexity.** O(2ⁿ) time.

<!-- code: gray_code_xor_start -->

## The general form

*Gray codes and one-bit-step sequences:*

- 1238 Circular Permutation in Binary Representation.
- 89 Gray Code.
- 753 Cracking the Safe (de Bruijn sequence).
- 1611 Minimum One Bit Operations to Make Integers Zero (inverse Gray code).

## Edge cases

- `n = 1`.
- `start = 0` (the plain Gray code).
- `start = 2ⁿ − 1`.

## Related problems

- 89 Gray Code, 1611, 753.
