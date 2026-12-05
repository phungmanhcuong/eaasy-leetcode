## The task

You may swap two numbers if their greatest common divisor is more than 1, as often as you like. Can the array be
sorted?

## Background

**Swaps chain into groups.** Two numbers sharing a prime factor can swap; and swapping through middlemen lets any two
numbers of a connected group trade places. So numbers form groups, and inside a group any order is possible.

**Build the groups through primes.** Joining every pair of numbers is too slow. Instead, join each number with each
of its **prime factors** (a smallest-prime-factor sieve finds them fast): numbers with a common prime meet at that
prime.

**Check.** Sort a copy. Each position's current value and its sorted value must be in the same group.

**Related:** 952 (largest component by common factor), 1627, 1722.

## Approaches

### 1. Numbers sharing a prime factor can swap, and swaps chain; join each number with its prime factors (smallest-prime-factor sieve); the array can be sorted when every position's value and its sorted value are in the same group

**Complexity.** O(max · log log max + n log n).

<!-- code: union_primes -->

## The general form

*Repeated swaps under a rule: connected groups can be rearranged freely; compare with the sorted order.*

- 1998 GCD Sort of an Array.
- 952 Largest Component Size by Common Factor.
- 1722 Minimize Hamming Distance After Swap Operations.

## Edge cases

- A prime that appears only once and is out of place (false).
- Already sorted.

## Related problems

- 952, 1722.
