## The task

Look at every substring of a digit string as a number (leading zeros are fine). Take the different prime numbers among them and return the sum of
the three largest (or of all of them, if there are fewer).

## Background

**Few substrings.** At most 10 digits means at most 55 substrings. Check each number by trial division up to its square root (at most about
10⁵ steps). A set removes repeats.

## Approaches

### 1. The string has at most 10 digits, so turn every substring into a number, keep the different primes in a set (checking by trial division), and add the three largest

**Complexity.** O(n² · √V).

<!-- code: distinct_primes -->

## The general form

*Small input: try every substring, then filter.*

- 3556 Sum of Largest Prime Substrings.
- 204 Count Primes.

## Edge cases

- The same prime from different substrings (counted once).
- No primes (0).

## Related problems

- 204.
