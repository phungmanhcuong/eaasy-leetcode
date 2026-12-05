## The task

Find the longest subarray that starts with an even number, switches between even and odd at every step, and has every
number at most `threshold`.

## Background

**One pass.** Keep the length of the good run ending at the current number:

- Too big: the run is broken (0).
- Parity differs from the previous number and a run is going: extend it.
- Otherwise a new run starts here, but only if this number is even.

## Approaches

### 1. Walk once, keeping the length of the current good run: it can start at an even number within the threshold, and continues while parity alternates and numbers stay within the threshold

**Complexity.** O(n).

<!-- code: grow_run -->

## The general form

*Longest run with a local rule: one pass, reset when the rule breaks.*

- 2760 Longest Even Odd Subarray With Threshold.
- 2765 Longest Alternating Subarray.

## Edge cases

- No even number within the threshold (0).

## Related problems

- 2765.
