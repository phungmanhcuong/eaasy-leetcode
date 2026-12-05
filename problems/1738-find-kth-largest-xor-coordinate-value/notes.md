## The task

The value of a cell `(a, b)` is the XOR of every number in the rectangle from `(0, 0)` to `(a, b)`. Return the
`k`-th largest value over all cells.

## Background

**Like 2-D prefix sums, but with XOR.** For sums: `P[i][j] = P[i−1][j] + P[i][j−1] − P[i−1][j−1] + cell`. With
XOR, "subtracting" is the same as XOR-ing again, so:

```text
P[i][j] = P[i−1][j] XOR P[i][j−1] XOR P[i−1][j−1] XOR cell
```

(The overlap appears in both earlier rectangles; XOR-ing it a third time leaves it in exactly once.)

**Then pick the `k`-th largest:** sort all values, or keep a heap of size `k`.

## Approaches

### 1. Build the 2-D prefix XOR (each cell = XOR of the rectangle from the top-left corner), collect all values, sort, take the k-th largest

**Complexity.** O(m · n · log(m · n)).

<!-- code: prefix_xor_then_sort -->

## The general form

*Rectangle totals from the corner: 2-D prefix sums (or XORs).*

- 1738 Find Kth Largest XOR Coordinate Value.
- 304 Range Sum Query 2D - Immutable.
- 1310 XOR Queries of a Subarray.

## Edge cases

- `k` equal to the number of cells (the smallest value).

## Related problems

- 304, 1310.
