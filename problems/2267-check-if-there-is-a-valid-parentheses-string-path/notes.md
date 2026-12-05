## The task

A grid holds `(` and `)`. Is there a path from the top-left to the bottom-right, moving only right or down, whose
brackets form a valid bracket string?

## Background

**A bracket string is valid** when its *balance* (opens minus closes) never drops below 0 and ends at 0.

**Different paths reach a cell with different balances.** So for each cell keep the **set** of balances some path can
have there. Each cell's set comes from the sets of the cell above and the cell to the left, shifted by its own bracket;
balances below 0 are dropped. The answer is whether 0 is in the bottom-right set.

**Quick rejections.** A path has `m + n − 1` cells; if that is odd, it cannot balance. The first bracket must be `(` and
the last `)`.

## Approaches

### 1. For each cell, keep every possible balance (open minus close brackets) of a path from the top-left to it, never below 0; the answer is whether balance 0 is possible at the bottom-right

**Complexity.** O(m · n · (m + n)).

<!-- code: balance_sets -->

## The general form

*Grid paths with a running counter: keep the set of reachable counter values per cell.*

- 2267 Check if There Is a Valid Parentheses String Path.
- 20 Valid Parentheses.

## Edge cases

- An odd path length.
- One row.

## Related problems

- 20.
