## The task

Count the cut points that split the array into a non-empty left and right part where `left sum − right sum` is even.

## Background

**The cut does not matter.** `left − right = total − 2 · right`, and `2 · right` is even. So the difference is even exactly when the total is
even. Then all `n − 1` cut points work; otherwise none does.

## Approaches

### 1. left - right = total - 2 * right, so the difference is even exactly when the total is even; then every one of the n - 1 cut points works, otherwise none does

**Complexity.** O(n).

<!-- code: total_parity -->

## The general form

*Parity questions: write the quantity in terms of something fixed plus an even part.*

- 3432 Count Partitions with Even Sum Difference.
- 1217 Minimum Cost to Move Chips to The Same Position.

## Edge cases

- Two numbers.

## Related problems

- 1217.
