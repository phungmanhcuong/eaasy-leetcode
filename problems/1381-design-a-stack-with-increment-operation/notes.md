## The task

Design a stack with a maximum size and an extra operation: `increment(k, val)` adds `val` to the **bottom `k`**
elements (or all of them if there are fewer).

## Background

**Adding to `k` elements every time is slow.** Instead, write the increment in **one place**: at the highest
position it reaches. Read it as "everything from here down gets `val` more".

**Pay it out when popping.** When the top element is popped, add its pending amount to the result, and
**pass the pending amount down** to the element below (which was covered by the same increments). Every
operation becomes O(1).

This is the same idea as a difference array (1109): record changes at the boundary, apply them when you
actually look at the value.

**Related:** 155 (min stack), 1109 (difference array), 716.

## Approaches

### 1. Store each increment at the top affected position only; when popping, pass that amount down to the element below

**Complexity.** O(1) per operation, O(maxSize) space.

<!-- code: lazy_increments -->

## The general form

*Delay work: record a change once, apply it when the value is read.*

- 1381 Design a Stack With Increment Operation.
- 1109 Corporate Flight Bookings (difference array).
- 155 Min Stack.

## Edge cases

- Pop from an empty stack (−1).
- Push when full (ignored).
- `k` larger than the stack.
- Increments that overlap.

## Related problems

- 155, 1109.
