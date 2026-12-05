## The task

`mapping[d]` gives a new digit for each digit `d`. A number's mapped value replaces each of its digits. Sort the numbers
by their mapped values; numbers with equal mapped values keep their original order.

## Background

**Sort by a computed key.** Compute each number's mapped value once. The sort must be *stable* (keep ties in order):
Python's sort is; in Java, sort with the original index as a tie-breaker.

**The number 0** has one digit, so it maps to `mapping[0]`.

## Approaches

### 1. Compute each number's mapped value by replacing every digit; sort by that value, keeping equal ones in their original order

**Complexity.** O(n log n).

<!-- code: sort_by_mapped -->

## The general form

*Sort by a derived value: compute the key once per item, sort stably.*

- 2191 Sort the Jumbled Numbers.
- 1356 Sort Integers by The Number of 1 Bits.

## Edge cases

- The number 0.
- Equal mapped values.

## Related problems

- 1356.
