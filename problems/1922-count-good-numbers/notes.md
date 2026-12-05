## The task

A digit string is *good* if digits at even positions (from 0) are even and digits at odd positions are prime
(2, 3, 5, 7). Count good strings of length `n` (leading zeros allowed), modulo 10⁹ + 7. `n` can be 10¹⁵.

## Background

**Each position is independent.** Even positions have 5 choices, odd positions 4. So the count is
`5^(even positions) · 4^(odd positions)`.

**`n` is huge**, so use fast modular power (square-and-multiply): O(log n).

## Approaches

### 1. Even positions have 5 choices (even digits) and odd positions 4 (prime digits); the answer is 5^(even positions) * 4^(odd positions) with fast modular power

**Complexity.** O(log n).

<!-- code: power_count -->

## The general form

*Independent choices per position: multiply; huge exponents need fast power.*

- 1922 Count Good Numbers.
- 50 Pow(x, n).

## Edge cases

- `n = 1` (5).
- Huge `n`.

## Related problems

- 50.
