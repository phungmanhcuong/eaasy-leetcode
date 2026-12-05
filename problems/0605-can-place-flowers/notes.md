## The task

A flowerbed is an array of 0 (empty) and 1 (planted); no two planted plots are adjacent. Decide whether `n` new
flowers can be planted without creating adjacent flowers.

## Background

**The question is "how many more fit?"**: compute the maximum number of additional flowers and compare with
`n`.

**Greedy: plant at the first possible plot.** Scan left to right; a plot is usable when it and both its
neighbours are empty (a missing neighbour at either end counts as empty). Plant there at once.

*Why planting as early as possible is optimal (exchange argument):* consider the leftmost usable plot `p`. Any
optimal arrangement either uses `p`, or uses `p + 1` (it cannot use anything further left, and if it used
neither, adding `p` would improve it). Replacing `p + 1` by `p` keeps the arrangement valid and frees more room
to the right. So some optimal arrangement uses `p`: take it and continue.

**The same count from run lengths.** Between two existing flowers, a run of `L` empty plots can take
`⌊(L − 1) / 2⌋` new flowers (the two plots next to the flowers are unusable; of the remaining `L − 2`, every
other one can be used: `⌈(L − 2) / 2⌉`). A run that touches a border has a free side; treating the bed as if
one extra empty plot stood before it and after it makes the same formula apply everywhere.

**Details.** The border cases (`i == 0`, `i == n − 1`) must be handled before reading a neighbour. The loop can
stop as soon as enough flowers are placed. The input should not be modified unless that is acceptable: work on
a copy or use the counting version.

## Approaches

### 1. Plant at the first empty plot whose neighbours are empty, and move on

**Complexity.** O(n) time; O(1) extra if the input may be modified (a copy is made here).

**Choose it when** asked this question.

<!-- code: greedy_scan -->

### 2. Count the runs of empty plots: a run of length L holds (L - 1) / 2 flowers

**Complexity.** O(n) time, O(1) space, read-only.

**Choose it when** the bed must not be changed; the virtual border plots remove the special cases.

<!-- code: count_zero_runs -->

## The general form

*Place as many items as possible with a minimum spacing:* greedy from one end.

- 605 Can Place Flowers (spacing 1 on a line).
- 849 Maximize Distance to Closest Person, 855 Exam Room (the best single place).
- 1552 Magnetic Force Between Two Balls (largest spacing for k items: binary search + this greedy).
- 198 House Robber (weights instead of counts: DP replaces the greedy).
- 435 Non-overlapping Intervals (the interval version of "take the earliest that fits").

## Edge cases

- A bed of one plot.
- Runs of empty plots at either end (one free side).
- `n = 0` (always possible).
- Even and odd run lengths.

## Related problems

- 849 Maximize Distance to Closest Person, 198 House Robber, 1552, 435 Non-overlapping Intervals.
