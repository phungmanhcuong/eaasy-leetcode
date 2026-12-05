## The task

Points are sorted by `x`. Find the largest value of `y_i + y_j + |x_i − x_j|` over pairs `i < j` with
`|x_i − x_j| ≤ k`. (At least one such pair exists.)

## Background

**Get rid of the absolute value.** Since the points are sorted and `i < j`, `|x_i − x_j| = x_j − x_i`. So

```text
value = (y_i − x_i) + (y_j + x_j)
```

The two parts are separate: for each point `j`, we want the earlier point `i` (within distance `k`) with the
largest `y_i − x_i`.

**That is a sliding-window maximum.** As `j` moves right, the window of allowed partners moves right too.
A monotonic deque keeps the candidates ordered by `y − x` (largest at the front) and drops points that are
too far to the left. Each point enters and leaves once: O(n).

**A heap also works** (largest `y − x` on top, removing too-far points when they reach the top):
O(n log n).

**Related:** 239 (sliding window maximum), 1425, 1014 (best sightseeing pair: the same rewrite without a
distance limit).

## Approaches

### 1. For i < j the value is (y_i - x_i) + (y_j + x_j); keep a deque of earlier points within distance k ordered by y - x, so the best partner is at its front

**Complexity.** O(n) time and space.

<!-- code: deque_of_y_minus_x -->

## The general form

*Pair scores of the form f(i) + g(j): split the formula, then keep the best f(i) in the allowed window.*

- 1499 Max Value of Equation.
- 1014 Best Sightseeing Pair.
- 239 Sliding Window Maximum.

## Edge cases

- The best partner is not the nearest one.
- Points just out of range.
- Negative values.

## Related problems

- 1014, 239.
