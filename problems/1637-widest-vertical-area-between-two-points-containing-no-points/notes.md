## The task

Return the widest vertical strip (infinitely tall) between two points that has no point strictly inside it.

## Background

**Only the x-coordinates matter**, since the strip is infinitely tall. Sort them; the answer is the largest
gap between neighbours.

## Approaches

### 1. Only x matters; sort the x values and return the largest gap between neighbours

**Complexity.** O(n log n).

<!-- code: sorted_x_gaps -->

## The general form

*Largest empty gap: sort and compare neighbours.*

- 1637 Widest Vertical Area Between Two Points Containing No Points.
- 164 Maximum Gap.
- 1465 Maximum Area of a Piece of Cake.

## Edge cases

- Points sharing the same x (gap 0).

## Related problems

- 164, 1465.
