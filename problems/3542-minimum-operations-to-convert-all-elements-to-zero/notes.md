## The task

One operation picks a subarray and sets every copy of its smallest number to 0. Return the fewest operations that make every number 0.

## Background

**When can two equal numbers share one operation?** When every number between them is at least as big (and not 0). Then one subarray covering both
has them as its minimum.

**Increasing stack.** Walk left to right, keeping the values that could still share an operation with later copies. A smaller number (or a 0)
blocks every bigger value before it, so pop those. A positive value then needs a new operation, unless the same value is already on top of the
stack.

## Approaches

### 1. Keep an increasing stack of values still waiting to be cleared; a smaller number (or a 0) ends every bigger value before it; a value needs a new operation unless the same value is already on top of the stack

**Complexity.** O(n).

<!-- code: increasing_stack -->

## The general form

*"Equal values can be handled together unless something smaller sits between them": a monotonic stack.*

- 3542 Minimum Operations to Convert All Elements to Zero.
- 1526 Minimum Number of Increments on Subarrays to Form a Target Array.

## Edge cases

- Zeros (nothing to do, and they split the array).

## Related problems

- 1526.
