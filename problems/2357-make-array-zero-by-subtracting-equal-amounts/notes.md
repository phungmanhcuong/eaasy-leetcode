## The task

One operation picks `x` = the smallest non-zero number and subtracts `x` from every positive number. Return the number of
operations until all are zero.

## Background

**Each operation clears exactly one distinct value.** Subtracting the smallest positive value turns all its copies into 0,
and the other values keep their differences. So the answer is the number of different positive values.

## Approaches

### 1. Each operation removes the smallest remaining positive value from everything; so the count is the number of different positive values

**Complexity.** O(n).

<!-- code: distinct_positive -->

## The general form

*Look at what each step really removes before simulating.*

- 2357 Make Array Zero by Subtracting Equal Amounts.
- 1887 Reduction Operations to Make the Array Elements Equal.

## Edge cases

- All zeros (0).

## Related problems

- 1887.
