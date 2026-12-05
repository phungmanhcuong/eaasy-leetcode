## The task

Count the subarrays whose first and last numbers are both equal to the largest number in the subarray.

## Background

**Pairs of equal values with nothing bigger in between.** A good subarray is set by two copies of the same value `x` (possibly the same
copy) with no bigger number between them.

**A stack keeps the candidates.** Walk left to right with a stack of values that go down. Each entry stores how many copies of that value
have been seen since the last bigger number.

- A new number removes all smaller values (they are now blocked).
- If the top is the same value, its count goes up; otherwise push it with count 1.
- The new number forms a good subarray with each of those copies, itself included.

## Approaches

### 1. Keep a stack of values that go down, each with how many times it has been seen since a bigger value; a new number throws away smaller values, and if it matches the top, each earlier copy forms one more good subarray with it

**Complexity.** O(n).

<!-- code: stack_counts -->

## The general form

*"Nothing bigger in between": a decreasing stack.*

- 3113 Find the Number of Subarrays Where Boundary Elements Are Maximum.
- 2421 Number of Good Paths.

## Edge cases

- All equal (every pair works).

## Related problems

- 2421.
