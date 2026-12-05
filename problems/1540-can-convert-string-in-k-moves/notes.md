## The task

In move `i` (for `i = 1, 2, …, k`) you may pick one position you have not picked before and shift its letter
`i` times forward in the alphabet (z wraps to a), or do nothing. Can you turn `s` into `t`?

## Background

**Each position needs a fixed shift `d`** between 1 and 25 (or none). Move `i` shifts by `i mod 26`, so the
moves that shift by `d` are `d, d + 26, d + 52, …`.

**Positions with the same `d` compete.** The first one uses move `d`, the second move `d + 26`, the third
`d + 52`, and so on. Each move can be used once. So for every `d`, the `c`-th position needing it needs move
`d + 26 · (c − 1)`, which must be at most `k`.

## Approaches

### 1. Each position needs a shift d (1..25); the c-th position with the same d must use move d + 26 * (c - 1); check that is at most k

**Complexity.** O(n) time, O(26) space.

<!-- code: shift_counts -->

## The general form

*Resources that repeat every m steps: the c-th user of the same kind waits c − 1 full cycles.*

- 1540 Can Convert String in K Moves.
- 621 Task Scheduler.

## Edge cases

- Different lengths (false).
- Many positions needing the same shift.
- Wrapping around from z to a.

## Related problems

- 621.
