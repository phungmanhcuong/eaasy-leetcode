## The task

Count the ways to tile a `2 × n` board with 2 × 1 dominoes and L-shaped trominoes (both may be rotated),
modulo 10⁹ + 7.

## Background

**Tiling DPs work column by column with a "profile".** With dominoes only (the Fibonacci tiling), the boundary
between "done" and "not done" is always a straight vertical line. A tromino leaves **one cell sticking out**
into the next column, so the state must record the shape of the boundary.

**Two states.**

```text
full[i]     ways to cover exactly the first i columns
partial[i]  ways to cover the first i columns plus one cell of column i + 1   (for one fixed row;
            the mirror image has the same count)
```

**Transitions** (what the last piece can be):

```text
full[i]    = full[i−1]            a vertical domino
           + full[i−2]            two horizontal dominoes
           + 2 · partial[i−1]     a tromino that fills the gap (upper or lower variant)

partial[i] = full[i−1]            a tromino placed on a full board   (covers column i and one cell beyond)
           + partial[i−1]         a horizontal domino laid next to the protruding cell
```

Base: `full[0] = full[1] = 1`, `partial[0] = 0` (so `partial[1] = 1`).

**Collapsing to one recurrence.** Eliminating `partial` gives

```text
f(n) = 2 · f(n − 1) + f(n − 3)          f(0) = 1, f(1) = 1, f(2) = 2
```

(1, 1, 2, 5, 11, 24, 53, 117, …). It is compact but opaque; the two-state DP is the derivation, and the method
that carries over to other boards.

**The general technique: profile (broken-line) DP.** For a board `k × n`, the state is the bitmask of cells of
the frontier column that are already covered: 2ᵏ states (problem 1931 for colourings, classic domino tilings of
`3 × n` and `4 × n`). Here `k = 2` and symmetry reduces the masks to two states.

**Large n.** A linear recurrence can be evaluated in O(log n) by fast matrix exponentiation.

## Approaches

### 1. DP with two states per column: fully covered, and covered with one cell sticking out

**Complexity.** O(n) time, O(1) space.

**Choose it when** asked this question; the states can be explained.

<!-- code: full_and_partial_states -->

### 2. The collapsed recurrence f(n) = 2 f(n-1) + f(n-3)

**Complexity.** O(n) time, O(1) space.

**Choose it when** the recurrence is known or has been derived.

<!-- code: single_recurrence -->

## The general form

*Count tilings / fillings column by column with the frontier shape as state:*

- 790 Domino and Tromino Tiling (full / partial).
- 70 Climbing Stairs, 509 Fibonacci (dominoes only on a 2 × n board).
- 1411 Number of Ways to Paint N × 3 Grid (two pattern classes per row).
- 1931 Painting a Grid With Three Different Colors (column masks).
- 2147 Number of Ways to Divide a Long Corridor.

## Edge cases

- `n = 1` (one vertical domino) and `n = 2` (two tilings, no tromino fits).
- `n = 3` (the first trominoes: 5).
- Large `n` (the modulus).

## Related problems

- 70 Climbing Stairs, 1411 Number of Ways to Paint N × 3 Grid, 1931, 509.
