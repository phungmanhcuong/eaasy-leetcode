## The task

Return (sum of peaks) − (sum of valleys). A peak is bigger than both neighbours; a valley is smaller than both. The first and last numbers never count.

## Background

**One pass** over the inside positions, comparing each number with its two neighbours.

## Approaches

### 1. Check every inside index against its two neighbours; add peaks and subtract valleys

**Complexity.** O(n).

<!-- code: peaks_minus_valleys -->

## The general form

*Local shape tests: compare each element with its neighbours.*

- 4088 Difference Between Peaks and Valleys.
- 2210 Count Hills and Valleys in an Array.

## Edge cases

- Equal neighbours (neither peak nor valley).

## Related problems

- 2210.
