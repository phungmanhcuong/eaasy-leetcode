## The task

Return the first `numRows` rows of Pascal's triangle: each row starts and ends with 1, and every other number is
the sum of the two numbers directly above it.

## Background

**The triangle of binomial coefficients.** The number in row `r`, position `c` (both from 0) is

```text
C(r, c) = r! / (c! (r − c)!)        "the number of ways to choose c things out of r"
```

and the rule "sum of the two above" is Pascal's identity

```text
C(r, c) = C(r − 1, c − 1) + C(r − 1, c)
```

with a one-line reason: to choose `c` of `r` things, either the last thing is chosen (choose `c − 1` of the
others) or it is not (choose `c` of the others).

**Why it matters here.** The triangle is the simplest two-dimensional dynamic-programming table: a cell from its
upper and upper-left neighbours. The same table, turned by 45°, counted the grid paths of problem 62; it gives
the coefficients of `(a + b)ʳ`; each row sums to `2ʳ`; and it is how binomial coefficients are computed without
factorials (which overflow) and under a modulus (where division is not available).

**Computing along a row.** Neighbours in a row are related by
`C(r, c + 1) = C(r, c) · (r − c) / (c + 1)`: a whole row in O(r) from nothing but its index. Multiply before
dividing; the product is always divisible.

## Approaches

### 1. Each row from the row above

**Complexity.** 1 + 2 + … + n cells: O(n²) time.

**Choose it when** asked this question.

<!-- code: row_from_previous -->

### 2. Each row from the binomial formula

**Complexity.** O(n²) as well; each row is independent of the others.

**Choose it when** single rows or single entries are needed (problem 119), or to show the closed form.

<!-- code: binomials -->

## The general form

*A triangular table where each cell depends on the row above:*

- 118 / 119 Pascal's Triangle: sum of two.
- 120 Triangle: minimum path sum, the same neighbours with `min`.
- 62 Unique Paths: the triangle as a grid.
- 799 Champagne Tower: each cell passes half its overflow to the two below.
- Binomials modulo a prime for counting problems (1569, 2400): this table, or factorials with modular inverses.

## Edge cases

- One row; two rows (no inner cells).
- The values grow fast: row 30 already holds 155 117 520; the limit here is 30 rows, within 32 bits.

## Related problems

- 119 Pascal's Triangle II, 120 Triangle, 62 Unique Paths, 799 Champagne Tower.
