## The task

Walk from the top-left to the bottom-right cell of a grid, moving only right or down. Among all paths,
find the largest **product** of the numbers on the path. Return it modulo 10⁹ + 7, or −1 if it is negative.

## Background

**A negative number flips the best and the worst.** Multiplying the smallest (most negative) product by a
negative number can give the largest one. So keep two numbers for each cell: the **largest** and the
**smallest** product of any path that reaches it.

For a cell with value `v`, both come from the cells above and to the left: multiply each of their largest and
smallest products by `v`, and keep the biggest and the smallest results.

**No modulus until the end.** The modulus would break the comparisons. With values from −4 to 4 on at most 30
cells, products stay below 4²⁹ ≈ 2.9 · 10¹⁷, which fits in 64 bits.

This is the grid version of [problem 152](../0152-maximum-product-subarray/README.md).

## Approaches

### 1. For each cell keep the largest and the smallest product of a path reaching it; a negative number swaps their roles

**Complexity.** O(m · n) time and space.

<!-- code: max_min_grid -->

## The general form

See [problem 152](../0152-maximum-product-subarray/README.md): products with negative numbers need both the
largest and the smallest value.

- 1594 Maximum Non Negative Product in a Matrix.
- 152 Maximum Product Subarray.
- 64 Minimum Path Sum.

## Edge cases

- Every path negative (−1).
- A zero on the path (0 beats any negative).

## Related problems

- 152, 64.
