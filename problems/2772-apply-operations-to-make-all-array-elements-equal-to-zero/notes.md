## The task

One operation lowers every number in some window of length `k` by 1. Can you make all numbers 0?

## Background

**The first non-zero number decides.** Look at the leftmost index still above 0. Only windows **starting** there can still
lower it (windows starting earlier have been decided already). So exactly that many windows must start there.

**Tracking the windows.** Keep the total lowering that earlier windows apply to the current index (`active`), and record where
each batch of windows ends (a difference array). It fails if a value would be lowered below 0, or if a window would run past
the end.

## Approaches

### 1. Go left to right; the first element still above 0 must be lowered by windows starting there; track how much earlier windows already lower each position with a difference array; fail if a value goes below 0 or a window would pass the end

**Complexity.** O(n).

<!-- code: running_decrease -->

## The general form

*Fixed-length range operations: greedy from the left with a difference array.*

- 2772 Apply Operations to Make All Array Elements Equal to Zero.
- 995 Minimum Number of K Consecutive Bit Flips.

## Edge cases

- `k = 1` (always true).

## Related problems

- 995.
