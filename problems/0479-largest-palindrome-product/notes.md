## The task

Return the largest palindrome that is the product of two `n`-digit numbers, modulo 1337 (1 ≤ n ≤ 8).

## Background

**Search the candidates, not the factor pairs.** There are about 10²ⁿ pairs of factors and only about 10ⁿ
palindromes with 2n digits. So enumerate **palindromes in decreasing order** and test each for a factorisation
into two n-digit numbers: the first hit is the answer.

A 2n-digit palindrome is determined by its **left half**: write an n-digit number followed by its mirror image.
Decreasing left halves give decreasing palindromes. To test a palindrome `P`, try divisors `x` from the largest
n-digit number down to `√P` (the larger factor of a pair is at least the square root). This is simple and works
up to n = 6 or 7 in Java; for n = 8 it becomes heavy, and in Python it is too slow.

**A faster search by algebra.** Write the two factors as distances below the power of ten `T = 10ⁿ`:

```text
(T − x)(T − y) = T·(T − (x + y)) + x·y
```

If `x·y < T`, this number has left half `T − (x + y)` and right half `x·y`. Let `a = x + y`. For the product
to be a palindrome, the right half must be the mirror image of the left half:

```text
upper = T − a,     lower = reverse(upper),     and we need  x + y = a,  x·y = lower
```

Two numbers with a given sum and product are the roots of `t² − a·t + lower = 0`; they are integers exactly when
the discriminant `a² − 4·lower` is a perfect square. A **smaller `a` means a larger palindrome**, so try
`a = 2, 3, 4, …` and stop at the first perfect square. Only a few thousand values of `a` are needed even for
n = 8.

The perfect-square test must be exact: use an integer square root (or correct a floating-point root by ±1).

**n = 1 is special:** products of two one-digit numbers have at most two digits, and no two-digit palindrome
(11, 22, …, 99) is such a product, so the answer is the one-digit palindrome 9 = 3 × 3. The half-and-mirror
construction does not cover it: return 9 directly.

**Sizes.** The palindrome has up to 16 digits: it fits in 64 bits (below 9.2·10¹⁸), and the modulo is taken at
the end.

## Approaches

### 1. Write the factors as 10^n - x and 10^n - y; search x + y upwards and test a discriminant

**Complexity.** A few thousand iterations for every n ≤ 8.

**Choose it when** the simple search is too slow; derive the identity first.

<!-- code: offsets_from_power_of_ten -->

### 2. Build palindromes from the largest left half down and look for an n-digit divisor

**Complexity.** Up to 10ⁿ palindromes, each with up to about 10ⁿ trial divisions (the divisor runs from 10ⁿ − 1 down to the square root of a 2n-digit number), so O(10²ⁿ) in the worst case; before the square-root bound stops
the loop. In practice the answer is found early: LeetCode accepts it (81 ms in Java, 2.4 s in Python). The local tests still skip n = 7 and n = 8 for it, to keep the test run short.

**Choose it when** explaining the idea; it is the natural solution.

<!-- code: palindromes_descending -->

## The general form

*Search over a structured, much smaller candidate set, in the order of the objective:*

- 479 Largest Palindrome Product (palindromes by their left half, descending).
- 564 Find the Closest Palindrome, 866 Prime Palindrome, 906 Super Palindromes (generate palindromes from
  halves).
- 2081 Sum of k-Mirror Numbers (palindromes in increasing order, tested in another base).
- 1362 Closest Divisors (search divisors downwards from the square root).

## Edge cases

- n = 1 (the answer 9 has one digit).
- Large n (64-bit products; an exact square test).

## Related problems

- 564 Find the Closest Palindrome, 866 Prime Palindrome, 906 Super Palindromes, 9 Palindrome Number.
