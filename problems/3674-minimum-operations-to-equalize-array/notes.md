## The task

One operation picks a subarray and replaces each of its numbers with the bitwise AND of the whole subarray. Return the fewest operations to make all
numbers equal.

## Background

**One operation is always enough.** Apply it to the whole array: every number becomes the same AND. So the answer is 0 if they are already equal,
otherwise 1.

## Approaches

### 1. If all numbers are already equal, nothing is needed; otherwise one operation on the whole array sets every number to the AND of all of them

**Complexity.** O(n).

<!-- code: zero_or_one -->

## The general form

*Look for one operation that solves everything before searching.*

- 3674 Minimum Operations to Equalize Array.
- 2733 Neither Minimum nor Maximum.

## Edge cases

- One number (0).

## Related problems

- 2733.
