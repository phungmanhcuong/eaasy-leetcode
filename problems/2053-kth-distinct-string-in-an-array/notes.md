## The task

A string is *distinct* if it appears exactly once in the array. Return the `k`-th distinct string in array order, or
`""` if there are fewer than `k`.

## Background

**Count first, then walk in order** and pick the `k`-th string with count 1.

## Approaches

### 1. Count every string; walk the array in order and return the k-th one whose count is 1

**Complexity.** O(n).

<!-- code: count_then_scan -->

## The general form

*"Appears exactly once, in order": count, then scan.*

- 2053 Kth Distinct String in an Array.
- 387 First Unique Character in a String.

## Edge cases

- Fewer than `k` distinct strings (`""`).

## Related problems

- 387.
