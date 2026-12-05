## The task

`nums` is a pile; `nums[0]` is on top. One move either removes the top number, or puts back one number removed earlier
(on top). After exactly `k` moves, return the largest possible top number, or −1 if the pile must be empty.

## Background

**Two ways to end.**

- Remove `k − 1` numbers, then put the biggest of them back: any of the first `k − 1` numbers can end on top.
- Remove exactly `k` numbers: `nums[k]` is on top (if it exists).

Note that `nums[k − 1]` can never be on top: to put it back you need one more move.

**Special cases.** With one number, you can only alternate between removing and putting it back, so an odd `k` leaves
the pile empty. With `k = 0`, the top stays.

## Approaches

### 1. With k moves you can end with any of the first k - 1 numbers on top (remove more, then put the best back), or nums[k] (remove exactly k); special cases: one number, and k = 0

**Complexity.** O(min(n, k)).

<!-- code: cases -->

## The general form

*Puzzles with a fixed number of moves: work out which end states are reachable, then pick the best.*

- 2202 Maximize the Topmost Element After K Moves.
- 1033 Moving Stones Until Consecutive.

## Edge cases

- One number.
- `k = 0`, `k = 1`.
- `k` larger than the pile.

## Related problems

- 1033.
