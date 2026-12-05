## The task

Three stones lie at distinct positions on a line. A move takes a stone at an **end** and puts it on a free
position strictly between the two ends. The game stops when the stones are consecutive. Return the minimum
and maximum number of moves.

## Background

Sort the positions: `x < y < z`. Only the two gaps matter.

**Maximum.** Each move shrinks the span `z − x` by at least 1, and it is possible to shrink it by exactly 1
every time (step the end stone inward one cell at a time, jumping over the middle stone when necessary). The
game ends when the span is 2:

```text
max = (z − x − 2)        the number of free cells between the ends
```

**Minimum (three cases).**

| Situation | Moves |
|---|---|
| `z − x = 2` (consecutive already) | 0 |
| some gap is small: `y − x ≤ 2` or `z − y ≤ 2` | 1 |
| otherwise | 2 |

Why 1 in the middle case: if two stones are **adjacent** (difference 1), move the third next to them; if two
stones are **one cell apart** (difference 2), drop the third stone into the hole between them.
Otherwise two moves always suffice: put `x` at `y − 1` and `z` at `y + 1`.

**Technique.** Small "game on a line" questions usually reduce to a case analysis on the sorted gaps; the
care is in the boundary cases (gap exactly 1 or 2). The general version with `n` stones is
[problem 1040](../1040-moving-stones-until-consecutive-ii/README.md) (sliding window).

## Approaches

### 1. Sort the three positions; the maximum is the number of free cells between the ends, the minimum is 0, 1 or 2 depending on the gaps

**Complexity.** O(1).

<!-- code: gap_analysis -->

## The general form

*Moves on a line decided by the gaps between sorted positions:*

- 1033 Moving Stones Until Consecutive (three stones).
- 1040 Moving Stones Until Consecutive II (n stones).
- 2009 Minimum Number of Operations to Make Array Continuous (window of length n).
- 1217 Minimum Cost to Move Chips to The Same Position (parity).
- 462 Minimum Moves to Equal Array Elements II.

## Edge cases

- Already consecutive (`[0, 0]`).
- A hole of exactly one cell between two stones (minimum 1).
- Unsorted arguments.

## Related problems

- 1040, 2009, 1217.
