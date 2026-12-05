## The task

Bags sit on a number line. Each segment `[l, r, c]` means every bag from `l` to `r` holds `c` coins; segments do not overlap and other bags are
empty. Pick `k` bags in a row. Return the most coins.

## Background

**Where can the best window be?** Slide a window. Its total only changes when one of its ends crosses a segment edge. So some best window either
starts at a segment's left end or ends at a segment's right end.

**Windows that start at a left end.** Sort the segments. With two pointers, keep the coins of the segments fully inside the window, plus the part
of the one segment cut by the window's end.

**Windows that end at a right end.** Flip the number line (`x → −x`). Now they start at a left end, so the same code handles them.

## Approaches

### 1. A best window can always be moved until it starts at a segment's left end or ends at a segment's right end; check windows starting at every left end with two pointers, then do the same on the mirrored line for windows ending at every right end

**Complexity.** O(n log n).

<!-- code: start_or_end_at_edge -->

## The general form

*Best fixed-length window over piecewise-constant values: only windows aligned to an edge need checking.*

- 3413 Maximum Coins From K Consecutive Bags.
- 2271 Maximum White Tiles Covered by a Carpet.

## Edge cases

- One segment longer than `k`.

## Related problems

- 2271.
