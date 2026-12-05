## The task

Numbers `1, 2, …, n` arrive in order. With only "Push" (take the next number onto a stack) and "Pop" (remove
the top), make the stack equal to `target` (an increasing list). Return the operations.

## Background

**Each number either stays or goes.** Numbers in `target` are pushed and kept. Numbers in between are pushed
and popped at once. Stop after the last target number.

## Approaches

### 1. Read 1, 2, 3, …: push every number; if it is not in the target, pop it right away; stop after the last target number

**Complexity.** O(n).

<!-- code: push_pop_extra -->

## The general form

*Simulate stack operations from a stream.*

- 1441 Build an Array With Stack Operations.
- 946 Validate Stack Sequences.

## Edge cases

- Target equal to `1 … m` (no pops).
- Target starting late.

## Related problems

- 946.
