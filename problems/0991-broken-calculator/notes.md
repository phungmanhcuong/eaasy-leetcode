## The task

A calculator shows `startValue` and has two buttons: **double** and **subtract 1**. Return the minimum number
of presses needed to show `target`.

## Background

**Forwards, the choice is unclear** (double now or decrement first?). **Backwards, it is forced.** Reverse the
operations and walk from `target` to `startValue` with

```text
halve (only if even)        add 1
```

While `target > startValue`:

- **odd** → the only possible reverse step is `+1`;
- **even** → halve. Adding 1 first is never better: to halve after two `+1` steps costs
  `(t + 2) / 2 = t/2 + 1` in three moves, while "halve, then +1" reaches the same number in two.

Once `target ≤ startValue`, halving is useless: add 1 the remaining `startValue − target` times.

**In forward terms:** decrements are best made **before** doublings (each early decrement is worth two, four,
… late ones); the backward walk finds the right moments automatically.

**Cost.** Each halving is preceded by at most one increment: O(log target).

**Why BFS is not the answer.** The values go up to 10⁹; the state space is too large, and the structure makes
a greedy proof possible.

**The technique "start from the target, where the moves are forced"** also solves 780 (reaching points:
subtract the smaller from the larger), 1558, 2139 (minimum moves to reach target score), 397 (integer
replacement, with a twist at 3).

## Approaches

### 1. Go from target down to start: halve when even, add one when odd; finish with additions

**Complexity.** O(log target) time, O(1) space.

<!-- code: backwards_greedy -->

## The general form

*Shortest sequence of arithmetic operations: reverse them and act greedily from the target.*

- 991 Broken Calculator (×2, −1).
- 2139 Minimum Moves to Reach Target Score (+1, ×2 with a limit).
- 780 Reaching Points ((x, y) → (x + y, y) or (x, x + y)).
- 397 Integer Replacement, 1342 Number of Steps to Reduce a Number to Zero.
- 964 Least Operators to Express Number.

## Edge cases

- `startValue ≥ target` (only decrements).
- `startValue == target` (0).
- Odd targets (an increment in the backward walk first).
- Cases where decrementing before doubling is required (`3 → 4`).

## Related problems

- 2139, 780 Reaching Points, 397 Integer Replacement.
