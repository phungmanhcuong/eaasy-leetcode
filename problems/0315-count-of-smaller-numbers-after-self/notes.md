## The task

For each element of an array, count how many elements **to its right** are **strictly smaller** than it.

## Background

The total of all these counts is the number of **inversions** of the array (pairs `i < j` with
`nums[i] > nums[j]`), the classic measure of unsortedness. Checking all pairs is O(n²); with n = 10⁵ an
O(n log n) method is needed. There are two standard ones, and both are worth knowing.

**1. Count during merge sort.** Merge sort compares elements of the left half with elements of the right half
exactly in the merge step, and at that moment both halves are sorted. When a left element `x` is about to be
placed, the right-half elements already placed are precisely those **smaller than `x`**; and every right-half
element stood to the right of `x` in the original array. So `x` gains "number of right elements already merged"
to its count. Deeper levels of the recursion handle pairs inside each half.

Since counts are per **original position**, sort an array of *indices* by value, so that each element can still
be identified after it moves.

**2. A Fenwick tree over the values.** Scan the array from the right, keeping a multiset of the values seen so
far. For the current value `v` the answer is "how many seen values are < v", then `v` is added. A Fenwick tree
(problem 307) indexed by **value** does both in O(log V): `prefix(v − 1)` and `add(v, 1)`.

Values may be negative or huge, and a tree needs indices `1 … size`:

- shift them when the range is small and known (here −10⁴ … 10⁴);
- in general use **coordinate compression**: sort the distinct values and replace each by its rank. Only the
  relative order matters, so nothing is lost.

**A sorted list with binary search** has the same logic as approach 2 with a simpler container: the position
returned by `bisect_left` *is* the number of smaller values. Searching is O(log n) but inserting shifts
elements, O(n) per step: quadratic in the worst case, although fast in practice for 10⁵ elements because the
shift is a block move.

## Approaches

### 1. Merge sort on indices, counting during the merge

**Complexity.** O(n log n) time, O(n) space.

**Choose it when** asked this question; it needs no assumption about the values.

<!-- code: merge_sort -->

### 2. Scan from the right with a Fenwick tree over the values

**Complexity.** O(n log V) time for V distinct (or compressed) values, O(V) space.

**Choose it when** you have a Fenwick tree at hand; the method extends to other "count earlier elements in a
value range" questions.

<!-- code: fenwick_tree -->

### 3. Scan from the right, inserting into a sorted list

**Complexity.** O(n log n) comparisons and O(n²) element moves in the worst case. Measured: 10⁵ rising numbers take 2.5 s in Python, too slow for LeetCode; use approach 1 or 2 there.

**Choose it when** a short solution is wanted; state its worst case.

<!-- code: sorted_insert -->

## The general form

*Count pairs (i, j), i < j, whose values satisfy an order condition:* merge-sort counting, or a Fenwick tree /
order-statistics structure over the values.

| Problem | Condition on the pair |
|---|---|
| 315 Count of Smaller Numbers After Self | `nums[j] < nums[i]`, per element |
| inversions (total), 1649 Create Sorted Array through Instructions | `nums[i] > nums[j]` |
| 493 Reverse Pairs | `nums[i] > 2·nums[j]` |
| 327 Count of Range Sum | `lower ≤ prefix[j] − prefix[i] ≤ upper` |
| 2426 Number of Pairs Satisfying Inequality | `a[i] − a[j] ≤ diff` after a transformation |
| 1365 How Many Numbers Are Smaller Than the Current Number | no position condition: just sort or count |

## Edge cases

- Equal values (they are not "smaller").
- A single element.
- Strictly decreasing input (the largest counts).
- Negative values (shift or compress before indexing a tree).

## Related problems

- 493 Reverse Pairs, 327 Count of Range Sum, 307 Range Sum Query - Mutable, 912 Sort an Array.
