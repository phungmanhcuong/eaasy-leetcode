## The task

Return the indexes of the peaks: numbers strictly bigger than both neighbours. The first and last numbers are never peaks.

## Background

**Compare each inner number with its two neighbours.** Equal neighbours do not count as smaller.

## Approaches

### 1. A peak is strictly bigger than both neighbours; the first and last numbers are never peaks

**Complexity.** O(n).

<!-- code: check_neighbours -->

## The general form

*Local maximums: compare with neighbours.*

- 2951 Find the Peaks.
- 162 Find Peak Element.

## Edge cases

- A flat top (`4, 4`) is not a peak.

## Related problems

- 162.
