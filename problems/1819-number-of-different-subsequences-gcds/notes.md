## The task

Count how many different numbers appear as the GCD of some non-empty subsequence of `nums`.

## Background

**Ask the question the other way round: for each candidate `g`, can some subsequence have GCD `g`?** Any such
subsequence only uses multiples of `g`. Taking **all** multiples of `g` that are present can only make the GCD
smaller or equal, and it stays a multiple of `g`. So `g` works exactly when the GCD of all present multiples of
`g` is `g` itself.

**Size.** Checking multiples of every `g` up to `max` costs `max/1 + max/2 + max/3 + …` ≈ `max · log max`
steps (2 · 10⁵ · 12).

## Approaches

### 1. A value g is a subsequence GCD exactly when the GCD of all present multiples of g equals g; check every g up to the largest number

**Complexity.** O(max · log max) time, O(max) space.

<!-- code: multiples_gcd -->

## The general form

*"Which values can be the GCD?": for each candidate, combine all its present multiples.*

- 1819 Number of Different Subsequences GCDs.
- 1627 Graph Connectivity With Threshold.

## Edge cases

- One number (only itself).

## Related problems

- 1627.
