## The task

Same as [problem 2865](../2865-beautiful-towers-i/README.md), but with up to 10⁵ towers: build a mountain of towers within
the height limits and return the largest total height.

## Background

**Split at the peak.** For a peak at `i`, the total is (best left side ending at `i`) + (best right side starting at `i`) −
`heights[i]` (the peak is in both).

**Left side with a monotonic stack.** If tower `i` is at full height, the towers to its left are cut down to `heights[i]` until
we reach a limit `j` that is already smaller. From there on, the left side is the same as the best left side ending at `j`.
So:

```text
left[i] = left[j] + heights[i] * (i - j)
```

A stack of increasing limits finds `j` in O(1) on average. The right side works the same way, from the other end.

## Approaches

### 1. left[i] = best total of a non-decreasing run ending at i; a monotonic stack finds the last smaller limit j, so left[i] = left[j] + heights[i] * (i - j); do the same from the right and combine at each peak

**Complexity.** O(n).

<!-- code: stack_sides -->

## The general form

*"Running minimum from every start" for all starts at once: a monotonic stack with sums.*

- 2866 Beautiful Towers II.
- 907 Sum of Subarray Minimums.

## Edge cases

- Totals above 32 bits.

## Related problems

- 2865, 907.
