## The task

A move replaces one of three numbers with the sum of the other two. Return the smallest possible range (largest − smallest).

## Background

**After one move.** Replacing `a` with `b + c` gives `b, c, b + c`. The largest is `b + c` and the smallest is the smaller of `b` and `c`, so the range is
the larger of `b` and `c`.

**More moves never help.** After any move the numbers are `p, q, p + q` (with `p ≤ q`), and the range is `q`. Each next move gives either the same numbers
or a range of `p + q`, never less than `q`. So the answer is the best of "no move" and the three single moves.

## Approaches

### 1. After any move the three numbers look like p, q, p + q, and every further move keeps the range at least q; so the best is either no move, or a single move, which leaves a range equal to the larger of the two numbers kept

**Complexity.** O(1).

<!-- code: one_move_at_most -->

## The general form

*Repeated operations: look at the shape after one move, and show later moves cannot do better.*

- 4117 Minimum Range After Sum Operations.
- 1033 Moving Stones Until Consecutive.

## Edge cases

- All equal (0).

## Related problems

- 1033.
