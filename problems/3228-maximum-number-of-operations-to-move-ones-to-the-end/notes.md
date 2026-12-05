## The task

One operation picks a `1` that is followed by a `0` and slides it right until it hits another `1` or the end. Return the **most**
operations.

## Background

**Count jumps over blocks of 0s.** Every `1` must eventually slide over every block of 0s to its right, one block per operation (it stops at
the next `1`). To get the most operations, move the `1`s from the left first, so they stop at every block.

So each block of 0s that has `1`s before it adds the number of those `1`s.

## Approaches

### 1. Each block of 0s that has 1s before it costs one operation per 1 before it (every such 1 must jump over that block once); walk once, adding the number of 1s seen at the start of each such block

**Complexity.** O(n).

<!-- code: ones_before_gaps -->

## The general form

*Count moves past gaps: for each gap, count the items that must cross it.*

- 3228 Maximum Number of Operations to Move Ones to the End.
- 2938 Separate Black and White Balls.

## Edge cases

- No 1 before any 0 (0).

## Related problems

- 2938.
