## The task

In an `n × n` matrix whose rows and columns are each sorted in ascending order, return the k-th smallest
element (counting duplicates). The follow-up asks for memory better than O(n²).

## Background

**Merging the rows.** Each row is sorted, so the matrix is n sorted lists; popping k times from a k-way merge
(problem 23, problem 373) gives the answer in O(k log n). Since k can be n², this is O(n² log n) in the worst
case: fine, and it ignores the fact that the **columns** are sorted too.

**Binary search on the value.** Search the *answer's value* rather than its position. For a candidate value `v`
define

```text
count(v) = number of entries ≤ v
```

`count` is non-decreasing in `v`, and the k-th smallest element is the **smallest `v` with `count(v) ≥ k`**:
a lower-bound binary search between the smallest entry (top-left) and the largest (bottom-right).

*Why the result is an element of the matrix,* although midpoints usually are not: let `x` be the true k-th
smallest. For any `v < x`, `count(v) < k`; and `count(x) ≥ k`. So the smallest value satisfying the predicate
is exactly `x`.

**Counting in O(n): the staircase.** Start at the bottom-left corner (as in problem 240). If the cell is `≤ v`,
then the whole column above it is too: add `row + 1` and move right. Otherwise move up. The boundary between
"≤ v" and "> v" is a staircase, traced in at most 2n steps.

Total: O(n · log(max − min)), with O(1) extra memory: about 32 counting passes for 32-bit values.

**Midpoint with negative numbers.** `(lo + hi) / 2` in Java truncates towards zero, which for a negative sum
rounds **up** and can loop forever with `hi = mid`; `lo + (hi − lo) / 2` always rounds towards `lo`. Python's
`//` floors, so it is safe.

## Approaches

### 1. Binary search on the value, counting entries <= mid along a staircase

**Complexity.** O(n log(max − min)) time, O(1) space.

**Choose it when** the follow-up is asked, or `k` is large.

<!-- code: binary_search_value -->

### 2. Merge the sorted rows with a min-heap, k pops

**Complexity.** O(min(n, k) + k log n) time, O(n) space.

**Choose it when** `k` is small, or only the rows are sorted.

<!-- code: heap_merge_rows -->

## The general form

See the table in [problem 373](../0373-find-k-pairs-with-smallest-sums/README.md). *k-th smallest of an implicit
or structured collection by binary search on the value plus a counting function:*

- 378 Kth Smallest Element in a Sorted Matrix (staircase count).
- 668 Kth Smallest Number in Multiplication Table (count per row by division).
- 719 Find K-th Smallest Pair Distance (count with a sliding window).
- 1439 / 2040 (counts by two pointers over sorted arrays).
- 287 Find the Duplicate Number (count ≤ mid against mid).

## Edge cases

- k = 1 and k = n².
- Duplicates around the k-th position.
- Negative values (the midpoint rounding).
- A 1 × 1 matrix.

## Related problems

- 240 Search a 2D Matrix II, 373 Find K Pairs with Smallest Sums, 668, 719.
