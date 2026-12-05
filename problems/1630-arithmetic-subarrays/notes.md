## The task

For each query `[l, r]`, can the numbers `nums[l..r]` be rearranged into an arithmetic sequence (equal steps)?

## Background

**This is [problem 1502](../1502-can-make-arithmetic-progression-from-sequence/README.md) for each query.**
Sort the piece and check that every gap is the same. With at most 500 numbers and 500 queries, that is fast
enough.

**Without sorting (O(n) per query):** the step must be `(max − min) / (length − 1)`, and every number must
land on its own slot `min + k · step`.

## Approaches

### 1. For each query, sort the piece and check that all gaps are equal

**Complexity.** O(q · n log n).

<!-- code: sort_each_query -->

## The general form

See [problem 1502](../1502-can-make-arithmetic-progression-from-sequence/README.md).

- 1630 Arithmetic Subarrays.
- 1502 Can Make Arithmetic Progression From Sequence.

## Edge cases

- Pieces of length 2 (always true).
- Repeated values.

## Related problems

- 1502.
