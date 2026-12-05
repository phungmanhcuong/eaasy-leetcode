## The task

`n` bulbs are on. Four buttons flip: (1) all bulbs, (2) the even-numbered ones, (3) the odd-numbered ones,
(4) bulbs `1, 4, 7, …` (`3k + 1`). Exactly `presses` button presses are made. How many different final states
are possible?

## Background

A problem that looks like a search over `4^presses` sequences and collapses to a constant once three
observations are made. The method (shrink the state space with algebra) matters more than the final table.

**1. Order does not matter, and pressing twice cancels.** Each button is a fixed XOR mask. The result depends
only on **which buttons are pressed an odd number of times**: one of 16 subsets.

**2. Which subsets are reachable with exactly `presses` presses?** A subset with `c` buttons needs `c` presses;
spare presses must be wasted in pairs (press something twice). So the subset is reachable iff `c ≤ presses` and
`presses − c` is even.

**3. The bulbs are periodic.** Buttons 1-3 have period 2, button 4 has period 3: the flip pattern of bulb `i`
depends on `i mod 6`. The first 6 bulbs determine everything; in fact the first 3 do (bulbs 4-6 are determined
by bulbs 1-3). So `n` can be capped.

**Counting.** Enumerate the reachable subsets, compute the state of the first `min(n, 6)` bulbs for each, and
count distinct states (different subsets can coincide: buttons 1 + 2 equal button 3). That is the second
approach; working the cases out by hand gives the table used by the first:

| n | presses = 0 | 1 | 2 | ≥ 3 |
|---|---|---|---|---|
| 1 | 1 | 2 | 2 | 2 |
| 2 | 1 | 3 | 4 | 4 |
| ≥ 3 | 1 | 4 | 7 | 8 |

**Linear algebra view.** The buttons are vectors over GF(2); since `b₁ + b₂ + b₃ = 0` they span a space of
dimension 3: at most 8 states, reached in full once there are enough presses of both parities.

## Approaches

### 1. Only the first three bulbs and min(presses, 3) matter: a table of cases

**Complexity.** O(1).

**Choose it when** you can justify the table.

<!-- code: case_analysis -->

### 2. Enumerate the 16 subsets of buttons with the right parity on the first six bulbs

**Complexity.** O(1): 16 subsets × 6 bulbs.

**Choose it when** you want the computer to do the case analysis; it is also the check of the table.

<!-- code: enumerate_button_subsets -->

## The general form

*Toggle problems: every operation is an XOR mask, so only parities matter.*

- 672 Bulb Switcher II (four fixed masks).
- 319 Bulb Switcher (bulb i is toggled once per divisor: squares stay on).
- 1529 Minimum Suffix Flips, 995 Minimum Number of K Consecutive Bit Flips (greedy left to right with a parity
  counter).
- 1284 Minimum Number of Flips to Convert Binary Matrix to Zero Matrix (subsets of cells: each pressed 0 or 1
  times).
- 2128 Remove All Ones With Row and Column Flips.

## Edge cases

- No presses (1 state).
- One or two bulbs (several buttons act identically).
- One press (4 buttons, at most 4 states).
- Large `n` and `presses` (8).

## Related problems

- 319 Bulb Switcher, 1284, 995 Minimum Number of K Consecutive Bit Flips, 1375.
