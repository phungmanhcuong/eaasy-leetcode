## The task

Given a matrix of integers (negative values allowed) and a number `k`, return the largest sum of a rectangle
that is **no larger than `k`**. Such a rectangle is guaranteed to exist.

## Background

Two reductions, each a standard technique.

**Reduction 1: from rectangles to subarrays.** Fix the top row and the bottom row of the rectangle. Collapse
the rows in between into one array of **column sums**; a rectangle between these rows is then a contiguous
**subarray** of that array. Moving the bottom row down by one just adds one more row to the column sums. This
"fix two rows, solve a 1-D problem" step is how most maximum-rectangle-sum problems are solved (the unbounded
version applies Kadane's algorithm to each column-sum array).

**Reduction 2: the best subarray sum not exceeding k.** Kadane (problem 53) does not apply: the cap `k` makes a
locally best choice useless. Use prefix sums: a subarray sum is `P[j] − P[i]`, and for the current `P[j]` we
want

```text
P[j] − P[i] ≤ k     ⟺     P[i] ≥ P[j] − k
```

and among those the **smallest** `P[i]` (it gives the largest sum). That is a **ceiling query** on the set of
earlier prefix sums: an ordered set (`TreeSet.ceiling`, or a sorted list with `bisect_left`). Problem 560 asked
for equality and used a hash map; an inequality needs order (compare problem 327).

**Cost.** O(m²) row pairs, each with an O(n log n) scan: O(m²·n log n). The follow-up ("many more rows than
columns") is answered by fixing pairs of **columns** instead, so that the squared factor is the smaller
dimension.

**Early exit.** A sum equal to `k` cannot be beaten: return at once.

## Approaches

### 1. Fix a pair of rows; on the column sums find the best subarray sum <= k with a sorted set of prefix sums

**Complexity.** O(m²·n log n) time with a balanced tree; O(n) space. (The Python list insertion is O(n) per
element, which is acceptable for n ≤ 100.)

**Choose it when** asked this question.

<!-- code: rows_then_sorted_prefix -->

### 2. 2-D prefix sums and all rectangles

**Complexity.** O(m²·n²) rectangles, each in O(1): too slow for the full limits in Python (marked slow); it is
the reference for the tests.

<!-- code: all_rectangles -->

## The general form

*Optimise over all sub-rectangles by fixing two rows and solving a 1-D problem on the column sums:*

| Problem | The 1-D problem |
|---|---|
| maximum sum rectangle | Kadane (53) |
| 363 Max Sum of Rectangle No Larger Than K | best subarray sum ≤ k: ordered set of prefix sums |
| 1074 Number of Submatrices That Sum to Target | subarray sum equals k: hash map (560) |
| 85 Maximal Rectangle | largest rectangle in a histogram (84), one row at a time |
| 1504 Count Submatrices With All Ones | histogram heights + monotonic stack |

## Edge cases

- All values negative (the answer is negative; do not initialise the best with 0).
- A single cell.
- `k` larger than every rectangle sum (the unconstrained maximum).
- A rectangle whose sum equals `k` exactly.

## Related problems

- 53 Maximum Subarray, 304 Range Sum Query 2D - Immutable, 327 Count of Range Sum, 1074.
