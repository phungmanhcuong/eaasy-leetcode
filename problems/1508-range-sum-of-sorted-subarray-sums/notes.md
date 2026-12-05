## The task

Compute the sum of every non-empty subarray, sort these `n(n+1)/2` sums, and return the total of the sums at
positions `left` to `right` (counting from 1), modulo 10⁹ + 7.

## Background

**With `n ≤ 1000` there are at most 500,500 sums**: few enough to list and sort. Build them with a running
total from each start.

**For much bigger inputs:** binary search on a value `x` and count how many subarray sums are `≤ x` (two
pointers, since all numbers are positive), plus their total. Then the answer is
`total of the smallest right sums − total of the smallest left − 1 sums`.

**Related:** 719 (k-th smallest pair distance), 378, 1918.

## Approaches

### 1. List all n(n+1)/2 subarray sums, sort them, add up positions left..right

**Complexity.** O(n² log n) time, O(n²) space.

<!-- code: all_sums_sorted -->

## The general form

*k-th smallest among many derived values: list them if few; otherwise binary search on the value and count.*

- 1508 Range Sum of Sorted Subarray Sums.
- 719 Find K-th Smallest Pair Distance.

## Edge cases

- `left = right`.
- The full range.

## Related problems

- 719.
