## The task

The numbers 1 … n are written in a row. Repeatedly: remove the first number and every other number going left
to right; then do the same going right to left; alternate until one number remains. Return it.

## Background

`n` goes up to 10⁹: simulating the list is impossible. Each sweep **halves** the list, so there are only about
30 sweeps; the task is to describe the list after each sweep with a few numbers.

**The remaining numbers always form an arithmetic progression.** Removing every other element of a progression
leaves a progression with twice the step. So the whole list is described by three values: its **first element**
(`head`), its **step**, and its **count**.

Per sweep: the step doubles and the count halves (integer division). The only question is whether the head is
removed:

- sweeping **from the left**: always (the sweep starts with it);
- sweeping **from the right**: the removed elements are the last, the third from last, …; the head is among
  them exactly when the count is **odd**.

If the head is removed, the new head is the old second element: `head += step` (the old step).

```text
n = 9:   1 2 3 4 5 6 7 8 9     head 1, step 1, count 9
 →       2 4 6 8                head 2, step 2, count 4      (from the left: head moves)
 ←       2 6                    head 2, step 4, count 2      (from the right, even count: head stays)
 →       6                      head 6, step 8, count 1
```

**A recurrence by symmetry.** Let `f(k)` be the answer for `1 … k` starting from the left. After the first
sweep the survivors are `2, 4, …, 2·⌊n/2⌋`, that is `2 × (1 … m)` with `m = ⌊n/2⌋`, and the next sweep runs from
the **right**. A process on `1 … m` starting from the right is the mirror image of the one starting from the
left: position `p` corresponds to `m + 1 − p`. Hence

```text
f(1) = 1,      f(n) = 2 · ( ⌊n/2⌋ + 1 − f(⌊n/2⌋) )
```

This is the style of the Josephus problem (1823): relabel the survivors so that the smaller instance looks like
the original one.

## Approaches

### 1. Track the first remaining number, the step and the count

**Complexity.** O(log n) time, O(1) space.

**Choose it when** asked this question; it follows the process directly.

<!-- code: track_head -->

### 2. Recurrence: f(n) = 2 * (n/2 + 1 - f(n/2))

**Complexity.** O(log n) time and recursion depth.

**Choose it when** you can explain the mirror argument.

<!-- code: mirror_recurrence -->

## The general form

*Elimination processes too large to simulate:* find a compact description of the survivors, or a recurrence
between sizes.

- 390 Elimination Game (progression: head, step, count).
- 1823 Find the Winner of the Circular Game (Josephus: `f(n) = (f(n−1) + k) mod n`).
- 319 Bulb Switcher (what happens to each item: parity of divisors).
- 1680 / 779 K-th Symbol in Grammar (halve the index, track a flip).
- 2156-style "every other element" processes (track parity of the count per round).

## Edge cases

- n = 1.
- Counts that are odd on a right-to-left sweep (the head moves).
- The largest n (about 30 sweeps; no overflow: the head never exceeds n).

## Related problems

- 1823 Find the Winner of the Circular Game, 319 Bulb Switcher, 779 K-th Symbol in Grammar, 292 Nim Game.
