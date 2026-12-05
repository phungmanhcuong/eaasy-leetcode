## The task

A *cryptarithm*: each letter stands for a different digit, and the words must add up to the result, like
`SEND + MORE = MONEY`. Numbers have no leading zeros (a single-letter word may be 0). Decide whether a valid
assignment exists.

## Background

**Turn the equation into one weighted sum.** Every letter contributes its digit times its place value
(1, 10, 100, …) in each word where it appears. Move the result to the left side with a minus sign:

```text
weight(letter) = Σ place values in the words − Σ place values in the result
equation holds  ⇔  Σ weight(letter) · digit(letter) = 0
```

For `SEND + MORE = MONEY`, the letter M has weight `1000 − 10000 = −9000`, and so on.

**Backtracking over letters.** Assign distinct digits to the letters one at a time, keeping the running sum.
With at most 10 letters there are at most 10! assignments, so pruning matters:

- **Bound:** if the running sum is larger (in absolute value) than 9 × (sum of the remaining |weights|), the
  remaining letters can never bring it back to zero: stop this branch.
- **Order:** try letters with large weights first, so the bound cuts early.
- **Leading zeros:** the first letter of any word longer than one letter cannot be 0.

**Alternative.** Solve column by column from the right with carries (like adding by hand): more code, also
very fast.

**Related backtracking puzzles:** 37 (sudoku), 51 (N-queens), 1240.

## Approaches

### 1. Give every letter a weight (its place values in the words minus in the result); find distinct digits making the weighted sum zero, pruning when the rest cannot cancel the sum

**Complexity.** Exponential in the number of letters (at most 10), fast with the bound.

<!-- code: weights_backtracking -->

## The general form

*Assign distinct values to variables under one linear equation: backtracking with a bound on what is left.*

- 1307 Verbal Arithmetic Puzzle.
- 37 Sudoku Solver.
- 1240 Tiling a Rectangle with the Fewest Squares.

## Edge cases

- Single-letter words (may be 0).
- A leading letter that would have to be 0.
- A result too short to be the sum.

## Related problems

- 37, 51, 1240.
