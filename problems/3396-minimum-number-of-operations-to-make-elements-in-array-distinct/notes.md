## The task

One operation removes the first 3 numbers (or all of them if fewer are left). Return the fewest operations until all remaining numbers are
different.

## Background

**What is left is always a suffix.** Scan from the right while the numbers stay different. The first repeat found, at index `i`, must be
removed, so the operations must remove at least `i + 1` numbers: `i / 3 + 1` operations.

## Approaches

### 1. Scan from the right and find the last index whose value appears again later; everything up to and including it must be removed, which takes (index / 3) + 1 operations

**Complexity.** O(n).

<!-- code: last_repeat -->

## The general form

*"Shortest prefix to remove so the rest is distinct": find the longest distinct suffix from the right.*

- 3396 Minimum Number of Operations to Make Elements in Array Distinct.
- 3 Longest Substring Without Repeating Characters.

## Edge cases

- Already distinct (0).

## Related problems

- 3.
