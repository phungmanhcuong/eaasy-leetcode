## The task

A *cornered path* in a grid of positive numbers goes straight in one direction, then may turn once (90°) and go straight
again, never revisiting a cell. Return the most trailing zeros the product of a cornered path can have.

## Background

**Trailing zeros come from pairs of 2 and 5.** So only count, for each cell, its factors of 2 and of 5. A product has
`min(total 2s, total 5s)` trailing zeros.

**Longer is never worse.** Every number is at least 1, so adding cells only adds factors. A best path therefore runs from
its corner all the way to the grid's edges.

**Try every corner.** At each cell there are four shapes: up or down, combined with left or right (a straight line is the
special case where one arm is empty). Prefix sums along rows and columns give each arm's 2s and 5s in O(1). Count the
corner cell only once.

## Approaches

### 1. Trailing zeros of a product = min(factors of 2, factors of 5); paths only gain factors when longer, so a best path runs to the grid edges; with row and column prefix sums of 2s and 5s, try every corner cell with each of the 4 turn shapes

**Complexity.** O(m · n).

<!-- code: corner_prefix_sums -->

## The general form

*Trailing zeros of products: count 2s and 5s; prefix sums price whole lines.*

- 2245 Maximum Trailing Zeros in a Cornered Path.
- 172 Factorial Trailing Zeroes.

## Edge cases

- One cell.
- No factor 5 anywhere (0).

## Related problems

- 172.
