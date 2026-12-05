## The task

Count the non-empty subsets whose bitwise OR is as large as possible.

## Background

**The largest OR is the OR of everything** (OR only adds bits). With at most 16 numbers, try all 2¹⁶ subsets and
count those that reach it.

## Approaches

### 1. The best OR is the OR of everything; count the subsets (at most 2^16) that reach it

**Complexity.** O(2ⁿ · n).

<!-- code: all_subsets -->

## The general form

*Few items: try every subset.*

- 2044 Count Number of Maximum Bitwise-OR Subsets.
- 1863 Sum of All Subset XOR Totals.

## Edge cases

- All equal numbers (every non-empty subset).

## Related problems

- 1863.
