## The task

An exam has several question types; type `i` has `count` questions worth `marks` points each. Questions of the same type
are identical, so only how many of each type you solve matters. Count the ways to score exactly `target`, modulo
10⁹ + 7.

## Background

**A knapsack with limited copies.** Go through the types one by one. `ways[t]` = the ways to score `t` with the types seen
so far. For a new type, try solving 0, 1, 2, … of it (up to its count) and add the ways for the rest of the score.

## Approaches

### 1. ways[t] = ways to score exactly t points; for each question type, try solving 0, 1, ..., count of them (each worth marks), building a new table from the old one

**Complexity.** O(target · total count).

<!-- code: bounded_knapsack -->

## The general form

See [problem 518](../0518-coin-change-ii/README.md): count the ways to reach a total; with limited copies, loop over how
many of each item to use.

- 2585 Number of Ways to Earn Points.
- 518 Coin Change II.

## Edge cases

- The target cannot be reached (0).

## Related problems

- 518.
