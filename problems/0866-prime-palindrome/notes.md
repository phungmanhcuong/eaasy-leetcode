## The task

Return the smallest **prime palindrome** greater than or equal to `n` (`n ≤ 10⁸`; the answer is below
2 · 10⁸).

## Background

**Palindromes are rare: generate them instead of searching for them.** Below 10⁹ there are only about 10⁵
palindromes (a palindrome is determined by its left half). Testing each for primality by trial division
(up to √x ≈ 14 000 steps) is far cheaper than testing every integer.

**The number-theoretic shortcut: even-length palindromes are multiples of 11.** In a palindrome with an even
number of digits, the alternating digit sum is 0 (each digit appears once in an odd and once in an even
position), and a number is divisible by 11 exactly when its alternating digit sum is. So the only prime
palindrome of even length is **11** itself. Consequences:

- only **odd-length** palindromes need to be generated (after handling `n ≤ 11`);
- a scan over all integers can **jump over** the whole 8-digit range (10⁷ … 10⁸).

**Generating odd-length palindromes in increasing order.** Count a "left half including the middle digit"
upwards from 10: `10 → 101`, `11 → 111`, …, `99 → 999`, `100 → 10001`, … Mirroring all but the last digit of
the half gives the palindrome; increasing halves give increasing palindromes, including across lengths.

**Check the cheaper condition first.** In the scanning version, "is a palindrome" costs a few digit operations
while "is prime" costs thousands: test the palindrome first, so the expensive test runs only on the rare
candidates.

**Primality by trial division** up to `√x` is enough here; for many or larger tests use a sieve of the small
primes or Miller-Rabin.

## Approaches

### 1. Generate odd-length palindromes in increasing order from their left halves and test each for primality

**Complexity.** About 2 · 10⁴ palindromes up to the largest answer, each tested in O(√x).

**Choose it when** asked this question.

<!-- code: build_odd_palindromes -->

### 2. Scan upwards testing palindrome and prime, jumping over the eight-digit range

**Complexity.** Proportional to the distance to the answer (short thanks to the jump).

**Choose it when** a direct solution is acceptable.

<!-- code: scan_and_skip -->

## The general form

*Search a sparse structured set by generating its members:*

- 866 Prime Palindrome (palindromes from halves).
- 906 Super Palindromes (palindromes whose squares are palindromes).
- 564 Find the Closest Palindrome (candidates from the left half ± 1).
- 479 Largest Palindrome Product, 2081 Sum of k-Mirror Numbers.
- 204 Count Primes (sieve when primes are the dense side).

## Edge cases

- `n ≤ 11` (the small primes, and 11 as the only even-length case).
- `n` inside an even-length range (the answer has the next odd length).
- `n` itself a prime palindrome.

## Related problems

- 906 Super Palindromes, 564 Find the Closest Palindrome, 204 Count Primes, 9 Palindrome Number.
