## The task

Arrange the numbers `1 … n` so that the absolute differences between neighbours take **exactly `k` distinct
values** (`1 ≤ k < n`). Any valid arrangement is accepted.

## Background

A **constructive** problem: no search, only a pattern that provably has the property. Start from the two
extremes.

```text
k = 1:      1 2 3 4 5 …            every difference is 1
k = n − 1:  1 n 2 n−1 3 …          differences n−1, n−2, …, 1: all distinct (the "zigzag")
```

**Combine them.** A zigzag over `k + 1` consecutive numbers produces exactly the differences `k, k − 1, …, 1`:
`k` distinct values. The remaining numbers are appended in ascending order, which adds only differences of 1
(already present), plus one junction difference that must also be a value already used:

- **zigzag first:** `1, k+1, 2, k, …` uses the numbers `1 … k + 1` and ends near the middle of that range; the
  next number is `k + 2`, and the junction difference is at most `k`, so it is one of the values already
  present. Then `k + 2, k + 3, …, n`.
- **ascending first:** `1, 2, …, n − k − 1`, then the zigzag over `n − k … n` starting from its low end: the
  junction difference is 1.

Both give exactly `k` distinct differences.

**Checking a constructive answer.** Many outputs are valid, so the tests verify the *property* (a permutation
of `1 … n` with exactly `k` distinct neighbouring differences) instead of comparing with one expected array.

**How to find such constructions.** Solve the extreme cases, then look for a way to glue them. The same habit
works for 932 (beautiful array), 1359, 2375 and other "build any valid arrangement" problems.

## Approaches

### 1. Interleave 1, k+1, 2, k, ... to make the differences k, k-1, ..., 1; then continue ascending

**Complexity.** O(n) time.

<!-- code: zigzag_then_ascending -->

### 2. Ascend first (differences of 1), then zigzag over the last k + 1 numbers

**Complexity.** O(n) time.

<!-- code: ascending_then_zigzag -->

## The general form

*Construct a permutation with a prescribed property from a simple pattern:*

- 667 Beautiful Arrangement II (k distinct differences: zigzag + run).
- 932 Beautiful Array (no arithmetic triple: odds then evens, recursively).
- 942 DI String Match (low/high pointers driven by the string).
- 484 Find Permutation, 2375 Construct Smallest Number From DI String (reverse runs).
- 280 / 324 Wiggle Sort.

## Edge cases

- `k = 1` (sorted order).
- `k = n − 1` (the full zigzag).
- `n = 2`.
- The junction between the zigzag and the ascending part (no new difference may appear).

## Related problems

- 526 Beautiful Arrangement, 942 DI String Match, 932 Beautiful Array, 324 Wiggle Sort II.
