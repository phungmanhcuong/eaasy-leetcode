## The task

A pointer starts at index 0 of an array of length `arrLen`. Each step it moves left, moves right, or stays,
and it may never leave the array. Count the ways to be back at index 0 after exactly `steps` steps (modulo
10⁹ + 7).

## Background

**Count walks step by step.** Let `ways[p]` be the number of walks of the current length that end at
position `p`. After one more step, position `p` can be reached by staying at `p`, or by moving from `p − 1`
or `p + 1`:

```text
next[p] = ways[p] + ways[p − 1] + ways[p + 1]        (only for positions inside the array)
```

**The array can be huge (10⁶), but most of it is useless.** To come back to 0, the pointer can go at most
`steps / 2` cells away (half the steps out, half back). So only the first `min(arrLen, steps / 2 + 1)`
positions matter. That cut turns 500 · 10⁶ work into 500 · 251.

**Lesson.** Before building a DP table, ask which states can actually affect the answer. Here: positions
reachable **and** able to return.

**Related walk-counting problems:** 935 (knight dialer), 576 (out of boundary paths), 688 (knight
probability), 1220.

## Approaches

### 1. DP over steps: ways to be at each position; positions beyond steps / 2 can never return, so they are cut off

**Complexity.** O(steps · min(steps, arrLen)) time, O(min(steps, arrLen)) space.

<!-- code: dp_capped_positions -->

## The general form

*Count walks of a fixed length: DP over (steps, position), keeping only the positions that matter.*

- 1269 Number of Ways to Stay in the Same Place After Some Steps.
- 576 Out of Boundary Paths.
- 935 Knight Dialer.
- 688 Knight Probability in Chessboard.

## Edge cases

- `arrLen = 1` (the pointer can only stay: 1 way).
- A huge array with few steps.
- Large step counts (the modulus).

## Related problems

- 576, 935, 688.
