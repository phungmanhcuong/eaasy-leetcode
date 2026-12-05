## The task

Decide whether a non-negative integer `c` can be written as `a² + b²` with integers `a` and `b` (zero allowed).

## Background

**Two pointers on a monotone sum.** Both `a` and `b` lie between 0 and `√c`. Start with `a = 0` and
`b = ⌊√c⌋` and compare `a² + b²` with `c`:

```text
equal       → found
too small   → a += 1      (increasing a is the only way to grow the sum without revisiting discarded pairs)
too large   → b −= 1
```

This is problem 167 (two-sum on a sorted array) applied to the implicit sorted sequence of squares
0, 1, 4, 9, …: each step discards one value of `a` or one value of `b` for good. O(√c) steps: about 46 000 for
the largest input.

**Alternatives of the same cost:** for each `a`, test whether `c − a²` is a perfect square (with an integer
square root); or a hash set of squares.

**Overflow.** `a² + b²` can exceed the signed 32-bit range when `c` is near 2³¹: compute in 64 bits. A
floating-point `sqrt` should be corrected by an integer check.

**What number theory says (Fermat's two-square theorem).** A positive integer is a sum of two squares
**if and only if every prime factor of the form 4k + 3 occurs to an even power** in its factorisation.

```text
45 = 3² · 5        → 3 appears twice (even): yes   (45 = 36 + 9)
12 = 2² · 3        → 3 appears once (odd):   no
```

Trial division up to `√c` gives the factorisation in O(√c). The theorem is not something to derive in an
interview; it explains the pattern in the answers and provides an independent check of the search.

## Approaches

### 1. Two pointers a from 0 and b from sqrt(c), moving by comparing a^2 + b^2 with c

**Complexity.** O(√c) time, O(1) space.

**Choose it when** asked this question.

<!-- code: two_pointers -->

### 2. Fermat: every prime of the form 4k + 3 must divide c an even number of times

**Complexity.** O(√c) time for the trial division.

**Choose it when** the mathematical characterisation is wanted.

<!-- code: fermat_theorem -->

## The general form

*Two pointers from both ends over a sorted (possibly implicit) sequence, steering by a comparison:*

- 633 Sum of Square Numbers (the squares).
- 167 Two Sum II (a sorted array).
- 240 Search a 2D Matrix II (the staircase walk is the same argument in two dimensions).
- 1237 Find Positive Integer Solution for a Given Equation (a monotone function of two arguments).
- 279 Perfect Squares, 367 Valid Perfect Square (other questions about squares).

## Edge cases

- 0 (0² + 0²) and perfect squares (the other term is 0).
- Numbers near 2³¹ (overflow of the sum).
- `a = b` (allowed: 2 = 1 + 1).

## Related problems

- 167 Two Sum II - Input Array Is Sorted, 367 Valid Perfect Square, 279 Perfect Squares, 240.
