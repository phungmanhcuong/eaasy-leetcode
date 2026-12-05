## The task

A *good* subarray must contain index `k`. Its score is (its smallest value) × (its length). Return the best
score.

## Background

**Grow the subarray outward from `k`.** For every possible minimum, we want the subarray to be as long as
possible. Growing toward the **larger** neighbour each time lowers the minimum as slowly as possible, so for each
length we get the best possible minimum. Check the score after each step.

This is the "largest rectangle" idea from [problem 84](../0084-largest-rectangle-in-histogram/README.md), but
anchored at index `k`.

## Approaches

### 1. Start with just index k; repeatedly extend toward the neighbour with the larger value, tracking the smallest value so far and the best min * length

**Complexity.** O(n) time, O(1) space.

<!-- code: expand_from_k -->

## The general form

*Best "minimum × length" containing a fixed point: grow outward, always toward the larger side.*

- 1793 Maximum Score of a Good Subarray.
- 84 Largest Rectangle in Histogram.

## Edge cases

- `k` at either end.
- One number.

## Related problems

- 84.
