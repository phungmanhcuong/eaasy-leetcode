## The task

Each operation removes the last number of the array and keeps it. Return the fewest operations to collect all of `1, 2, …, k`.

## Background

**Just take numbers from the end** and remember which of `1 … k` you have. Stop as soon as none is missing.

## Approaches

### 1. Take numbers from the end one by one; stop as soon as every value from 1 to k has been seen; the answer is how many were taken

**Complexity.** O(n).

<!-- code: from_the_end -->

## The general form

*Collect a set of values from one end: walk and tick them off.*

- 2869 Minimum Operations to Collect Elements.
- 1347 Minimum Number of Steps to Make Two Strings Anagram.

## Edge cases

- `k` equal to the array length (take everything).

## Related problems

- 1347.
