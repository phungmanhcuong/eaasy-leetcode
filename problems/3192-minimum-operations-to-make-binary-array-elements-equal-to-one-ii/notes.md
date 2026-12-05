## The task

One operation flips every number from some index to the end. Return the fewest operations to make everything 1.

## Background

**Fix from the left.** Each flip affects everything after it, so keep track of how many flips happened so far (only odd or even matters).
When the real value at a position is 0, flip from there.

## Approaches

### 1. Flipping a suffix changes everything after it; walk left to right remembering whether the current value is flipped; each time the real value is 0, flip from here

**Complexity.** O(n).

<!-- code: count_switches -->

## The general form

*Suffix flips: track the flip parity instead of really flipping.*

- 3192 Minimum Operations to Make Binary Array Elements Equal to One II.
- 1529 Minimum Suffix Flips.

## Edge cases

- Starts with 1s.

## Related problems

- 1529.
