## The task

Take the AND of every window of `k` numbers. Find a positive `y` that shares at least one 1-bit with every window AND, using as few 1-bits as possible.
Return that count, or −1.

## Background

**Window ANDs.** For each bit, count how many numbers in the window lack it; the AND has the bit exactly when that count is 0. If some window AND is 0,
no `y` works.

**What `y` must do.** `y` fails exactly when some window AND fits inside the bits `y` does not have. Numbers are below 2¹⁷, so mark every window AND, then
spread the marks to all supersets (a "sum over subsets" pass, 17 · 2¹⁷ steps). Then `y` works when the set of bits it lacks is not marked. Try every `y`
and keep the fewest 1-bits.

## Approaches

### 1. Compute every window's AND with bit counts; y must share a bit with each of them, so if any is 0 the answer is -1; otherwise mark which bit sets contain some window's AND entirely (a sum over subsets) and find the smallest set of bits whose complement contains none

**Complexity.** O(17 · n + 17 · 2¹⁷).

<!-- code: hit_every_window -->

## The general form

*"Hit every set with as few bits as possible" over a small bit range: mark the sets, spread over supersets, then test every candidate.*

- 4119 Minimum Set Bits in a Valid Integer.
- 1178 Number of Valid Words for Each Puzzle.

## Edge cases

- A window AND of 0 (−1).

## Related problems

- 1178.
