## The task

Return the length of the longest subarray whose numbers, taken together, have at most `k` different prime factors (0 if even single numbers fail).

## Background

**Adding numbers only adds primes.** A longer window can only have more different primes, so a sliding window works: move the right end, and shrink
from the left while there are more than `k` different primes.

**Tracking primes.** For each prime, count how many numbers in the window have it; a prime leaves when its count drops to 0. A smallest-factor sieve
gives every number's primes quickly (at most 6 different primes per number below 10⁵).

## Approaches

### 1. Find each number's prime factors with a smallest-factor sieve; slide a window, counting how many numbers in it have each prime, and shrink from the left while more than k different primes are present

**Complexity.** O(V log log V + 6n).

<!-- code: window_of_primes -->

## The general form

*Longest window whose "set of features" stays small: sliding window with counts per feature.*

- 4032 Longest Subarray With at Most K Distinct Prime Factors.
- 340 Longest Substring with At Most K Distinct Characters (paid; not in this repo).

## Edge cases

- A single number with more than `k` primes (the window is empty there).

## Related problems

- 904.
