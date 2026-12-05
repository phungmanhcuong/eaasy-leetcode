## The task

White tiles come in ranges `[l, r]` (not overlapping). Place one carpet of length `carpetLen` anywhere. Return the most
white tiles it can cover.

## Background

**Start the carpet where a range starts.** If a carpet starts in a gap or in the middle of a range, sliding it right
until its start meets a range start never loses tiles. So only those starts need trying.

**Sliding window over ranges.** As the carpet's start moves right, the ranges fully under it change like a window. Keep
the total of the fully covered ranges, and add the part of the next range that the carpet reaches.

## Approaches

### 1. Sort the tile ranges; a best carpet can start where a range starts; slide over the ranges: whole ranges inside the carpet add fully, the last one only partly

**Complexity.** O(n log n).

<!-- code: start_at_tile_start -->

## The general form

*Best placement of a fixed-length window over intervals: try starts at interval starts, slide with two pointers.*

- 2271 Maximum White Tiles Covered by a Carpet.
- 2106 Maximum Fruits Harvested After at Most K Steps.

## Edge cases

- A carpet shorter than one range.
- Ranges given out of order.

## Related problems

- 2106.
