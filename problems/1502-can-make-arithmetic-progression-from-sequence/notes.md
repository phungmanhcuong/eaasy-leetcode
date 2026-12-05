## The task

Can the numbers be put in an order where each number is the previous one plus the same fixed step (an
*arithmetic sequence*, like 1, 3, 5, 7)?

## Background

**If such an order exists, it is the sorted order** (or its reverse). So sort, then check that every gap
between neighbours equals the first gap.

**Without sorting (O(n)):** the step must be `(max − min) / (n − 1)`; then every number must land on a
different slot `min + k · step`.

## Approaches

### 1. Sort the numbers; they form an arithmetic sequence exactly when every gap between neighbours is the same

**Complexity.** O(n log n).

<!-- code: sort_and_check -->

## The general form

*"Can these be arranged into a pattern?": sort, then check the pattern.*

- 1502 Can Make Arithmetic Progression From Sequence.
- 1630 Arithmetic Subarrays.

## Edge cases

- Two numbers (always yes).
- All equal (step 0).

## Related problems

- 1630.
