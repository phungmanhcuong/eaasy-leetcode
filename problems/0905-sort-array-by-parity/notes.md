## The task

Move all even numbers of an array before all odd numbers. Any arrangement satisfying this is accepted.

## Background

**Partitioning by a predicate** (here: "is even"). The operation at the heart of quicksort, in its two classic
forms.

**Two pointers from both ends (Hoare style).** `lo` skips elements that already belong on the left (even),
`hi` skips elements that belong on the right (odd); when both stop, an odd value sits on the left and an even
one on the right: swap them. O(n), in place, not stable.

**One read pointer and one write pointer (Lomuto style).** Scan left to right and swap every even element into
the next slot of a growing even prefix. Also in place; it keeps the evens in their original order.

**Two passes into a new array.** Evens first, then odds: O(n) extra memory, **stable** for both groups, three
lines.

| Variant | Extra space | Keeps relative order |
|---|---|---|
| ends inward | O(1) | no |
| read / write pointers | O(1) | of the selected group |
| two passes, new array | O(n) | yes |

**Checking.** Many outputs are valid; the tests verify that the result is a permutation of the input whose
parities are non-decreasing.

**Where the partition step is used.** 75 (three groups: the Dutch flag), 283 (move zeroes), 27 (remove
element), 215 (quickselect), 922 (even values at even indices).

## Approaches

### 1. Pointers from both ends: swap an odd number on the left with an even number on the right

**Complexity.** O(n) time, O(1) extra space.

**Choose it when** asked this question.

<!-- code: two_pointers_swap -->

### 2. Build a new array: all even values, then all odd values (keeps the relative order)

**Complexity.** O(n) time, O(n) space.

**Choose it when** the original order within each group should be kept.

<!-- code: evens_then_odds -->

## The general form

*Partition an array by a predicate:*

- 905 Sort Array By Parity (two groups).
- 922 Sort Array By Parity II (parity must match the index).
- 75 Sort Colors (three groups).
- 283 Move Zeroes, 27 Remove Element (stable for the kept group).
- 2161 Partition Array According to Given Pivot (stable three-way).

## Edge cases

- All even or all odd (nothing moves).
- A single element.
- Zero (even).

## Related problems

- 922 Sort Array By Parity II, 75 Sort Colors, 283 Move Zeroes.
