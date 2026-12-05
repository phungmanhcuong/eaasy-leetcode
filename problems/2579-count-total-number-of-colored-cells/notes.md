## The task

At minute 1 one cell of an infinite grid is coloured. Each later minute, every uncoloured cell next to a coloured one gets
coloured. How many cells are coloured after `n` minutes?

## Background

**The shape is a diamond.** Minute `k` (for `k ≥ 2`) adds a ring of `4(k − 1)` cells. So the total is
`1 + 4 · (1 + 2 + … + (n − 1)) = 1 + 2n(n − 1)`. It can pass 32 bits.

## Approaches

### 1. After n minutes the coloured cells form a diamond: 1 + 4 * (1 + 2 + ... + (n - 1)) = 2n(n - 1) + 1

**Complexity.** O(1).

<!-- code: diamond_formula -->

## The general form

*Growing shapes: count what each step adds, then sum the series.*

- 2579 Count Total Number of Colored Cells.
- 2481 Minimum Cuts to Divide a Circle.

## Edge cases

- `n = 1` (1).

## Related problems

- 2481.
