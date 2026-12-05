## The task

Count the subarrays that contain at least two primes, where the largest prime minus the smallest prime inside is at most `k`.

## Background

**Fix the right end `r`.** Two rules limit the start:

- The primes inside must be close: there is a leftmost allowed start. As `r` moves right, it only moves right too. Two monotonic deques over the
  prime positions give the largest and smallest prime; when they differ by more than `k`, the older of the two leaves and the start moves past it.
- There must be two primes: the start can be at most the position of the second-to-last prime.

Every start between those two limits works.

## Approaches

### 1. For each right end, the primes inside must differ by at most k, which gives a leftmost allowed start (found with two monotonic deques over the primes); the subarray also needs two primes, so the start can be at most the second-to-last prime; count the starts in between

**Complexity.** O(n + V log log V).

<!-- code: window_of_primes -->

## The general form

*Count subarrays with a spread rule on some of their items: a sliding window over those items, plus a "needs at least two" limit.*

- 3589 Count Prime-Gap Balanced Subarrays.
- 2762 Continuous Subarrays.

## Edge cases

- Fewer than two primes (0).

## Related problems

- 2762.
