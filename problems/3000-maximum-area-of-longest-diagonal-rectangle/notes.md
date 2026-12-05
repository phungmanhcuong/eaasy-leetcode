## The task

Return the area of the rectangle with the longest diagonal. If several have the same diagonal, return the largest area among them.

## Background

**No square roots needed.** A longer diagonal has a larger `length² + width²`, so compare those whole numbers instead.

## Approaches

### 1. Compare diagonals by their squared length (no square roots needed); keep the rectangle with the longest diagonal, and on a tie the larger area

**Complexity.** O(n).

<!-- code: longest_diagonal -->

## The general form

*Compare distances by their squares to stay with whole numbers.*

- 3000 Maximum Area of Longest Diagonal Rectangle.
- 1037 Valid Boomerang.

## Edge cases

- A tie on the diagonal.

## Related problems

- 1037.
