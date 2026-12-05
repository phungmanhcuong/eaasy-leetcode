## The task

Same as [problem 3218](../3218-minimum-cost-for-cutting-cake-i/README.md), with up to 10⁵ cuts each way.

## Background

**The same greedy.** Sorting both lists and merging them from the most expensive end is O(m log m + n log n). Only the total needs a 64-bit
number now.

## Approaches

### 1. Same greedy as 3218: always make the most expensive remaining cut, paying its price times the number of pieces it crosses

**Complexity.** O(m log m + n log n).

<!-- code: expensive_cuts_first -->

## The general form

See [problem 3218](../3218-minimum-cost-for-cutting-cake-i/README.md).

- 3219 Minimum Cost for Cutting Cake II.
- 3218 Minimum Cost for Cutting Cake I.

## Edge cases

- Totals above 32 bits.

## Related problems

- 3218.
