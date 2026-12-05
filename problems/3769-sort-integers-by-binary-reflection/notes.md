## The task

A number's *reflection* is the number you get by reversing its binary form. Sort the numbers by reflection, and by the number itself on a tie.

## Background

**A two-part sort key:** (reflection, number).

## Approaches

### 1. Sort by the number you get from reversing the binary form, and by the number itself on a tie

**Complexity.** O(n log n).

<!-- code: sort_by_reflection -->

## The general form

*Custom sort: build the key, sort by it.*

- 3769 Sort Integers by Binary Reflection.
- 1356 Sort Integers by The Number of 1 Bits.

## Edge cases

- Different numbers with the same reflection (like 3 and 6).

## Related problems

- 1356.
