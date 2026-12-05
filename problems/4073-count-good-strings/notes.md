## The task

A string of `a`s and `b`s is *good* if it is one letter repeated an odd number of times, or two good strings joined where the letters at the join differ.
Count the good strings of length `n` (up to 10¹⁵), modulo 10⁹ + 7.

## Background

**Good = every run is odd.** A *run* is a block of equal letters. Joining two good strings with different letters at the join keeps their runs separate,
so all runs stay odd. And any string whose runs are all odd can be cut between runs into single-letter good strings.

**Counting.** Choose the first letter (2 ways); after that the letters alternate run by run, so a string is just a way to write `n` as a sum of odd
numbers in order. The number of such ways is the Fibonacci number `F(n)` (1, 1, 2, 3, 5, … for n = 1, 2, 3, …). So the answer is `2 · F(n)`.

**Huge n.** Fast doubling computes `F(n)` mod a prime in O(log n): `F(2m) = F(m) · (2F(m + 1) − F(m))` and `F(2m + 1) = F(m)² + F(m + 1)²`.

## Approaches

### 1. Good strings are exactly the strings whose runs of equal letters all have odd length; choosing the first letter (2 ways) and splitting n into odd run lengths (Fibonacci F(n) ways) gives 2 * F(n), computed mod 10^9 + 7 with fast doubling

**Complexity.** O(log n).

<!-- code: runs_are_odd -->

## The general form

*Recursive definitions of "good": find the simple shape they describe, then count that shape.*

- 4073 Count Good Strings.
- 509 Fibonacci Number.

## Edge cases

- `n = 1` (`"a"` and `"b"`).

## Related problems

- 509, 70.
