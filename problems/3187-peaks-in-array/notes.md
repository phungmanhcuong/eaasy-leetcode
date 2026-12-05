## The task

A *peak* is a number bigger than both neighbours. Queries either change one number, or ask how many peaks are in `nums[l..r]`. The first and
last numbers of the range never count as peaks.

## Background

**Mark the peaks, count with a Fenwick tree.** Keep a 1 at each peak position. A range count is a difference of two prefix sums. The ends of
the range are left out, so count positions `l + 1 … r − 1`.

**An update is local.** Changing `nums[i]` can only change whether `i − 1`, `i` or `i + 1` is a peak. Recheck those three.

## Approaches

### 1. Mark each position that is a peak; a Fenwick tree counts the marks in a range; an update can only change the peak status of the changed position and its two neighbours, so recheck those three

**Complexity.** O((n + q) log n).

<!-- code: peak_flags -->

## The general form

*Count positions with a local property, with updates: flags in a Fenwick tree; an update rechecks only its neighbourhood.*

- 3187 Peaks in Array.
- 2951 Find the Peaks.

## Edge cases

- A range of length 1 or 2 (no room for a peak).

## Related problems

- 2951.
