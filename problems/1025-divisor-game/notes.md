## The task

A number `n` is on the board. Players alternate (Alice first): choose `x` with `0 < x < n` and `n % x == 0`,
and replace `n` by `n − x`. A player who cannot move loses. Does Alice win with optimal play?

## Background

**Game DP (the generic method).** A position is **winning** if some move leads to a **losing** position, and
losing if every move leads to a winning one (or there is no move):

```text
wins[1] = false
wins[m] = any(not wins[m − x] for proper divisors x of m)
```

Computing the table for small `m` shows the pattern `F T F T F T …`: a hint that an invariant exists.

**The parity argument.**

- **Odd `n`:** all divisors of an odd number are odd, so `n − x` is **even**: an odd position always hands
  the opponent an even number.
- **Even `n`:** choose `x = 1`: the opponent gets an **odd** number.

So the player with an even number can keep the opponent on odd numbers forever. Odd numbers decrease to 1,
where there is no move: the player stuck with odd numbers loses. **Alice wins iff `n` is even.**

**How such results are found.** Compute the DP for small inputs, guess the pattern, prove it by an
invariant ("from a winning class you can move into the losing class; from the losing class every move goes
to the winning class"). The same workflow solves 292 (Nim game: multiples of 4), 1908, 877 (stone game), 810
(XOR game).

## Approaches

### 1. Alice wins exactly when n is even

**Complexity.** O(1).

**Choose it when** the invariant has been proved.

<!-- code: parity -->

### 2. DP over n: a position wins if some divisor move leads to a losing position

**Complexity.** O(n √n) time (Java) / O(n²) (the short Python form), O(n) space.

**Choose it when** discovering or checking the pattern.

<!-- code: game_dp -->

## The general form

See the table in [problem 913](../0913-cat-and-mouse/README.md): two-player games.

- 1025 Divisor Game (parity).
- 292 Nim Game (n mod 4), 1908 Game of Nim.
- 877 Stone Game, 486 Predict the Winner (interval DP when no invariant exists).
- 1510 Stone Game IV (the same win / lose DP with square moves).

## Edge cases

- `n = 1` (Alice cannot move).
- `n = 2` (Alice takes 1 and wins).
- Odd composites (still losing).

## Related problems

- 292 Nim Game, 1510 Stone Game IV, 877 Stone Game.
