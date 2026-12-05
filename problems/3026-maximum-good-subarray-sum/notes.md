## The task

A subarray is *good* if its first and last numbers differ by exactly `k`. Return the largest sum of a good subarray, or 0 if there is
none.

## Background

**Prefix sums.** The sum from `i` to `j` is `prefix[j + 1] − prefix[i]`. To make it large for a fixed end `j`, we want the smallest
`prefix[i]` among starts `i` whose value is `nums[j] − k` or `nums[j] + k`.

**Remember the best start per value.** For each value, keep the smallest prefix sum seen just before one of its copies. Each end then
needs two lookups.

## Approaches

### 1. A good subarray starts with value v and ends with v + k or v - k; with prefix sums, for each value keep the smallest prefix sum just before one of its copies; each end then looks up the best start

**Complexity.** O(n).

<!-- code: best_start_by_value -->

## The general form

*Best subarray sum with a condition on its ends: prefix sums plus a map of the best start for each key.*

- 3026 Maximum Good Subarray Sum.
- 325 Maximum Size Subarray Sum Equals k.

## Edge cases

- No good subarray (0).
- All sums negative.

## Related problems

- 325.
