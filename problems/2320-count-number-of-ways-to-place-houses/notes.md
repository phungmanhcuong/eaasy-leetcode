## The task

A street has `n` plots on each side. Place houses so that no two houses are next to each other **on the same side** (houses
facing each other across the street are fine). Count the ways, modulo 10⁹ + 7.

## Background

**The two sides do not affect each other.** Count the ways for one side and square it.

**One side.** Track two numbers as you walk along the plots: ways where the last plot is empty, and ways where it has a
house. A house may only follow an empty plot. This is the Fibonacci pattern.

## Approaches

### 1. The two sides of the street do not affect each other; one side with no two houses next to each other has a Fibonacci-like count (empty or house at each plot); the answer is that count squared

**Complexity.** O(n).

<!-- code: one_side_squared -->

## The general form

See [problem 198](../0198-house-robber/README.md): "no two neighbours" choices give Fibonacci counts; independent parts
multiply.

- 2320 Count Number of Ways to Place Houses.
- 70 Climbing Stairs.

## Edge cases

- One plot per side (4).

## Related problems

- 70.
