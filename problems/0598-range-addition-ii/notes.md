## The task

An `m × n` matrix starts with zeros. Each operation `[a, b]` adds 1 to every cell in the first `a` rows and
first `b` columns. After all operations, return **how many cells hold the maximum value**.

## Background

**Do not build the matrix.** It can have 1.6·10⁹ cells; the answer comes from the shape of the operations.

**Every operation covers a rectangle anchored at the top-left corner.** Such rectangles are **nested** in a
simple way: the cell `(0, 0)` is in all of them, so the maximum value is the number of operations, and the
cells that reach it are exactly those covered by **every** operation. The intersection of top-left-anchored
rectangles is again one:

```text
rows = min over operations of a          cols = min over operations of b
answer = rows · cols
```

With no operations every cell is 0, which is the maximum: the answer is `m · n` (start the minima at `m` and
`n`).

**The idea in general:** the intersection of intervals `[0, a_i)` is `[0, min a_i)`; in several dimensions take
the minimum per coordinate. For arbitrary rectangles one would intersect by `max` of the lower bounds and `min`
of the upper bounds (problems 223, 836).

Contrast with problem 370 (Range Addition), where the ranges are arbitrary and the values themselves are
wanted: there a **difference array** does the work.

## Approaches

### 1. The cells incremented by every operation form the rectangle min(a) x min(b)

**Complexity.** O(number of operations), O(1) space.

<!-- code: min_bounds -->

## The general form

*Range updates summarised without applying them:*

- 598 Range Addition II (anchored rectangles: intersection by minima).
- 370 Range Addition, 1109 Corporate Flight Bookings (difference array, then one prefix-sum pass).
- 2536 Increment Submatrices by One (2-D difference array).
- 836 Rectangle Overlap, 223 Rectangle Area (intersection of general rectangles).
- 1893 Check if All the Integers in a Range Are Covered.

## Edge cases

- No operations (all cells are maximal).
- Operations whose minima come from different operations.
- The largest matrix (count only; the product fits in 32 bits here).

## Related problems

- 370 Range Addition, 2536 Increment Submatrices by One, 836 Rectangle Overlap, 1109.
