## The task

A die is rolled `n` times; face `i` may not appear **more than `rollMax[i]` times in a row**. Count the
possible sequences modulo 10⁹ + 7.

## Background

**What the future needs to know.** Whether the next roll is allowed depends on the **last face** and on
**how long its current run is**. That is the natural state:

```text
count[length][face][run]:   a different face g → (g, 1);   the same face → (face, run + 1) if run < rollMax
```

`6 · 15` states per length with 6 transitions each: tiny.

**A slimmer formulation: sum over the length of the final run.** Let `ways[i][f]` be the number of valid
sequences of length `i` ending with face `f`, and `total[i]` their sum. A sequence ending with `f` ends
with a maximal run of exactly `k` copies (`1 ≤ k ≤ rollMax[f]`), preceded by a valid sequence of length
`i − k` that does **not** end with `f`:

```text
ways[i][f] = Σ_{k=1}^{min(rollMax[f], i)}  ( total[i − k] − ways[i − k][f] )          total[0] = 1
```

The empty sequence (`total[0] = 1`, `ways[0][f] = 0`) serves as "nothing before the run".

**Modular subtraction.** Add the modulus before reducing in fixed-width arithmetic.

**Sanity checks.** With all limits ≥ `n`: `6ⁿ`. With all limits 1: `6 · 5ⁿ⁻¹`.

**Run-limited counting** also appears in 552 (at most two consecutive `L`), 600 (no consecutive ones), 1155
(dice with a target sum), 2466, 2320.

## Approaches

### 1. ways[i][f] = sum over run lengths k of (all sequences of length i - k that do not end with f)

**Complexity.** O(n · 6 · 15) time, O(n · 6) space.

**Choose it when** asked this question.

<!-- code: dp_runs_by_subtraction -->

### 2. Explicit state (length, last face, current run length)

**Complexity.** O(n · 6 · 15 · 6) time, O(6 · 15) space.

**Choose it when** deriving the DP directly from "what must be remembered".

<!-- code: dp_face_and_run -->

## The general form

*Count sequences with a bound on the length of runs: state (last symbol, run length), or sum over the last
run.*

- 1223 Dice Roll Simulation.
- 552 Student Attendance Record II.
- 600 Non-negative Integers without Consecutive Ones.
- 1155 Number of Dice Rolls With Target Sum.
- 2320 Count Number of Ways to Place Houses.

## Edge cases

- `n = 1` (6).
- Limits of 1 (no two equal neighbours).
- Limits larger than `n` (no restriction).
- Different limits per face.

## Related problems

- 552, 1155, 935.
