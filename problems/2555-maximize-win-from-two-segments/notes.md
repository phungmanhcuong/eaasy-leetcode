## The task

Prizes lie at sorted positions on a line (several can share a position). Choose two segments, each of length `k`, and
collect every prize inside either one. Return the most prizes.

## Background

**The second segment, with a window.** Slide a window over the prizes so that each window spans at most `k`; this is the
segment that ends at the current prize.

**The first segment comes entirely before it.** Keep `best[i]` = the most prizes one segment can collect using only the
first `i` prizes. Then for the window `left..right`, the best pair is `window size + best[left]`. Overlapping segments
never help more than this.

## Approaches

### 1. Slide a window of length k over the sorted prizes; best[i] = the most prizes in one window ending before position i; for each window, add the best window that ends before it starts

**Complexity.** O(n).

<!-- code: two_windows -->

## The general form

*Two non-overlapping windows: for each window, add the best window that ends before it.*

- 2555 Maximize Win From Two Segments.
- 1031 Maximum Sum of Two Non-Overlapping Subarrays.

## Edge cases

- `k = 0` (only prizes at one position per segment).

## Related problems

- 1031.
