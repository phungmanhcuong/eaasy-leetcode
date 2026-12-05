## The task

One operation removes the first three numbers (or all, if fewer remain). Return the fewest operations until all remaining numbers are different.

## Background

**What is left is a suffix.** Scan from the right while the numbers stay different. The first repeat found, at index `i`, must be removed, so at least
`i + 1` numbers go: `i / 3 + 1` operations. This is the same idea as
[problem 3396](../3396-minimum-number-of-operations-to-make-elements-in-array-distinct/README.md).

## Approaches

### 1. Scan from the right while the numbers stay different; the first repeat found, at index i, must be removed, which takes i / 3 + 1 removals of three

**Complexity.** O(n).

<!-- code: last_repeat -->

## The general form

*"Shortest prefix to remove so the rest is distinct": find the longest distinct suffix.*

- 3779 Minimum Number of Operations to Have Distinct Elements.
- 3396 Minimum Number of Operations to Make Elements in Array Distinct.

## Edge cases

- Already distinct (0).

## Related problems

- 3396.
