## The task

There are `n` stones. Alice and Bob take turns, Alice first; on a turn a player removes a **square number** of
stones (1, 4, 9, …). A player who cannot move loses. Does Alice win if both play perfectly?

## Background

**Winning and losing positions.** A position is winning if **some** move leads to a losing position for the
opponent; it is losing if **every** move leads to a winning position for the opponent. With 0 stones you
cannot move, so 0 is losing.

Fill `win[1], win[2], …` in order:

```text
win[i] = true if win[i − j²] is false for some j with j² ≤ i
```

**Size.** For `n = 10⁵` each position tries at most 316 squares: about 3 · 10⁷ quick steps (fewer, because
the loop stops at the first winning move).

**Related game DPs:** 292 (Nim), 877, 1406, 1140.

## Approaches

### 1. win[i] is true if some square j*j <= i leaves the opponent in a losing position win[i - j*j] = false

**Complexity.** O(n · √n) time, O(n) space.

<!-- code: win_table -->

## The general form

*Two-player games with perfect play: a position wins if some move reaches a losing position.*

- 1510 Stone Game IV.
- 292 Nim Game.
- 1406 Stone Game III.

## Edge cases

- `n` itself a square (win at once).
- Small losing positions: 2, 5, 7, ….

## Related problems

- 292, 1406.
