## The task

The array is `[x1, …, xn, y1, …, yn]`. Return `[x1, y1, x2, y2, …, xn, yn]`.

## Background

**Read both halves together.** Position `i` of the first half and position `i + n` of the second half go
next to each other.

## Approaches

### 1. Take x1, y1, x2, y2, … by reading index i and index i + n together

**Complexity.** O(n).

<!-- code: interleave -->

## The general form

*Merge two lists by alternating.*

- 1470 Shuffle the Array.
- 1768 Merge Strings Alternately.

## Edge cases

- `n = 1`.

## Related problems

- 1768.
