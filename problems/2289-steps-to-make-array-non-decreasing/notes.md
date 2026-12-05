## The task

In one step, remove every number that is smaller than the number right before it (all at the same time). Return how
many steps until nothing changes.

## Background

**Who removes a number?** The nearest **bigger** number on its left. But smaller numbers sitting between them must be
removed first, because the bigger number only becomes its neighbour after that.

**A decreasing stack with step counts.** Go left to right. For a new number `x`, pop every number on the stack that is
not bigger than `x`; those are between `x` and its remover, and `x` can only be removed after the slowest of them. So
`x` is removed at `(the largest popped step) + 1`. If nothing bigger is left on the stack, `x` is never removed (step 0).
The answer is the largest step.

## Approaches

### 1. Each number is removed by the nearest bigger number on its left; keep a decreasing stack of (number, step when it is removed); a new number is removed one step after the slowest smaller number it clears from the stack

**Complexity.** O(n).

<!-- code: stack_with_steps -->

## The general form

*Chain reactions to the left: a monotonic stack that also carries timing.*

- 2289 Steps to Make Array Non-decreasing.
- 739 Daily Temperatures.

## Edge cases

- Already non-decreasing (0).
- A long increasing run after a big number (one removal per step).

## Related problems

- 739.
