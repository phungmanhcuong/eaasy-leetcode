## The task

Eight prison cells in a row are occupied (1) or vacant (0). Each day a cell becomes occupied if its two
neighbours are **both occupied or both vacant**, otherwise vacant; the first and last cells have only one
neighbour and become vacant. Return the state after `n` days (`n` up to 10⁹).

## Background

**A deterministic process on a finite state space must cycle.** After day 1 the end cells are 0, so at most
`2⁶ = 64` states occur. Simulating 10⁹ days is unnecessary: detect the repetition and **skip whole cycles**.

**Cycle detection with a map.** Remember for each state the number of days that were left when it appeared.
When a state shows up again with `n` days left, having first been seen with `before` days left, the period is
`before − n`, and the remaining days can be reduced modulo the period:

```text
n %= before − n
```

Then simulate the few leftover days.

**The first state may lie outside the cycle.** The initial configuration can have occupied end cells, which
never recur: the sequence is "tail, then cycle" in general (a ρ shape). The map-based method handles this
automatically, because it only fast-forwards when a state is **actually** repeated.

**This rule's period is 14 (or a divisor: 1, 7) from day 1 on**, which gives the short solution: simulate
`(n − 1) mod 14 + 1` days. The `− 1 … + 1` keeps at least one day, so the tail (day 0 → day 1) is always
stepped through. Knowing the constant is brittle knowledge; the detection method is the one that
generalises.

**Bit tricks.** With the row as an 8-bit mask, one day is `~((s << 1) ^ (s >> 1)) & 0b01111110`: XOR of the
two neighbours is 0 exactly when they are equal.

**Where the same idea applies.** Any "state after a huge number of steps" question with a small state space:
1040-style simulations, 466, linked-list cycles (142), 202 (happy number), 2127.

## Approaches

### 1. Simulate day by day, remembering when each state was seen; once a state repeats, skip whole cycles

**Complexity.** At most 64 + 1 simulated states before the fast-forward.

**Choose it when** asked this question.

<!-- code: detect_cycle -->

### 2. Use the known period: simulate only (n - 1) mod 14 + 1 days

**Complexity.** At most 14 steps.

**Choose it when** the period has been established (it holds for this rule with 8 cells).

<!-- code: period_fourteen -->

## The general form

*Iterating a function on a finite set: tail + cycle; reduce the step count modulo the cycle length.*

- 957 Prison Cells After N Days.
- 202 Happy Number, 142 Linked List Cycle II (Floyd's algorithm).
- 466 Count The Repetitions (cycle in the matching state).
- 1806 Minimum Number of Operations to Reinitialize a Permutation.
- 289 Game of Life (the same kind of neighbour rule, one step).

## Edge cases

- `n` smaller than the cycle length (plain simulation).
- An initial state with occupied end cells (not part of the cycle).
- Multiples of the period.
- States with period 1.

## Related problems

- 202 Happy Number, 142 Linked List Cycle II, 289 Game of Life.
