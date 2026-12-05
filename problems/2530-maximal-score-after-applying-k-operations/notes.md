## The task

Do exactly `k` operations: pick a number, add it to your score, and replace it with a third of itself rounded up. Return
the largest score.

## Background

**Always take the largest number.** Taking a smaller one now never helps, because the largest number stays at least as
large as anything a smaller one could become. A max-heap gives the largest each time. The score can pass 32 bits.

## Approaches

### 1. Each time take the largest number (a max-heap), add it to the score and put back a third of it, rounded up

**Complexity.** O(n + k log n).

<!-- code: take_largest -->

## The general form

*"Repeatedly take the biggest and shrink it": a max-heap.*

- 2530 Maximal Score After Applying K Operations.
- 1962 Remove Stones to Minimize the Total.

## Edge cases

- Scores above 32 bits.

## Related problems

- 1962.
