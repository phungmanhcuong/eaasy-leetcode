## The task

Find two indexes `i` and `j` (they may be equal) with `|i − j| ≥ indexDifference` and `|nums[i] − nums[j]| ≥ valueDifference`.
Return any such pair, or `[-1, -1]`.

## Background

**The array is tiny** (at most 100 numbers), so try every pair. For the big version, see
[problem 2905](../2905-find-indices-with-index-and-value-difference-ii/README.md).

**Checking.** Any valid pair is accepted.

## Approaches

### 1. The array is tiny, so try every pair of indexes and return the first one that is far enough apart in both index and value

**Complexity.** O(n²).

<!-- code: all_pairs -->

## The general form

*Small input: try every pair.*

- 2903 Find Indices With Index and Value Difference I.
- 2905 Find Indices With Index and Value Difference II.

## Edge cases

- Both limits 0 (`[0, 0]` works).

## Related problems

- 2905.
