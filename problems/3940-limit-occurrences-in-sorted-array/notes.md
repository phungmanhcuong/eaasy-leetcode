## The task

The array is sorted. Keep at most `k` copies of each number, in order, and return the result.

## Background

**Look `k` places back.** Write the answer over the start of the array. Equal numbers sit together, so `x` already has `k` copies kept exactly when
the answer's element `k` places back is also `x`. This uses no extra space.

## Approaches

### 1. The array is sorted, so equal numbers sit together; keep a number only if fewer than k copies of it have been kept so far (comparing with the element k places back in the output)

**Complexity.** O(n) time, O(1) extra space.

<!-- code: keep_first_k -->

## The general form

*Limit duplicates in a sorted array: compare with the element `k` places back in the output.*

- 3940 Limit Occurrences in Sorted Array.
- 80 Remove Duplicates from Sorted Array II.

## Edge cases

- `k = 1` (plain de-duplication).

## Related problems

- 26, 80.
