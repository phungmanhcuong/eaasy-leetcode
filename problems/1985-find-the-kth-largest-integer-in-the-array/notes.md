## The task

The numbers are given as strings (up to 100 digits, no leading zeros). Return the `k`-th largest (counting
duplicates).

## Background

**Compare without converting.** For numbers without leading zeros, the longer one is bigger; equal lengths compare
digit by digit, like words. Sort with that rule and take the `k`-th from the end.

## Approaches

### 1. Numbers without leading zeros compare by length first, then digit by digit; sort that way and take the k-th from the end

**Complexity.** O(n log n · L).

<!-- code: sort_by_length_then_text -->

## The general form

*Huge numbers as strings: compare by length, then by text.*

- 1985 Find the Kth Largest Integer in the Array.
- 215 Kth Largest Element in an Array.

## Edge cases

- Duplicates (they count separately).

## Related problems

- 215.
