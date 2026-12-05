## The task

A sequence of length `n` starts at `s`, zigzags strictly (up, down, up, … or down, up, down, …), and neighbours differ by at most `m`. Return the
largest value any valid sequence can reach.

## Background

**Climb as fast as possible.** Every step up should be as big as allowed (`m`), and every step down as small as allowed (1). Then the highest point is
reached on the last step up.

**Two ways to start.**

- Up first: after an odd number `t` of steps (ending on a step up) the value is `s + ((t + 1)/2) · m − (t − 1)/2`.
- Down first: after an even number `t` of steps (ending on a step up) the value is `s + (t/2) · (m − 1)`.

Use the largest such `t` that fits in `n − 1` steps for each, and take the larger result (or `s` itself when `n = 1`). Values reach about 5 · 10¹³, so
use 64-bit integers.

## Approaches

### 1. Go up by m and down by just 1 in turn; try starting with a step up and starting with a step down, stop each on its last step up, and take the larger peak

**Complexity.** O(1).

<!-- code: up_big_down_small -->

## The general form

*Extreme value of a constrained walk: take the biggest allowed step up and the smallest allowed step down.*

- 3993 Maximum Value of an Alternating Sequence.
- 1846 Maximum Element After Decreasing and Rearranging.

## Edge cases

- `n = 1` (just `s`).
- `m = 1` (the sequence can only reach `s + 1`).

## Related problems

- 1846.
