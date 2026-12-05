## The task

Return the smallest positive multiple of `k` that is not in `nums`.

## Background

**Try the multiples in order.** At most `n` of them can be in the array, so the search stops quickly.

## Approaches

### 1. Put the numbers in a set and try k, 2k, 3k, ... until one is missing (at most n + 1 tries)

**Complexity.** O(n).

<!-- code: first_missing_multiple -->

## The general form

*"Smallest missing value of a kind": a set and a short scan.*

- 3718 Smallest Missing Multiple of K.
- 41 First Missing Positive.

## Edge cases

- `k` itself is missing.

## Related problems

- 3678.
