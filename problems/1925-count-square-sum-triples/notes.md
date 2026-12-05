## The task

Count the triples `(a, b, c)` with `1 ≤ a, b, c ≤ n` and `a² + b² = c²`.

## Background

**Try every pair `(a, b)`** and check whether `a² + b²` is a perfect square no bigger than `n²`. Order matters:
`(3, 4, 5)` and `(4, 3, 5)` are different triples.

## Approaches

### 1. For every pair a, b check whether a^2 + b^2 is a perfect square c^2 with c <= n

**Complexity.** O(n²).

<!-- code: all_pairs -->

## The general form

*Small searches: try every pair, check the condition.*

- 1925 Count Square Sum Triples.
- 633 Sum of Square Numbers.

## Edge cases

- `n < 5` (0).

## Related problems

- 633.
