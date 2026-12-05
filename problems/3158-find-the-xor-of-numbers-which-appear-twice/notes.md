## The task

Every number appears once or twice. Return the XOR of the numbers that appear twice (0 if none).

## Background

**XOR each duplicate once.** Walk the array; when a number shows up the second time, XOR it into the answer.

## Approaches

### 1. XOR together every number at the moment it is seen for the second time

**Complexity.** O(n).

<!-- code: xor_twice_seen -->

## The general form

*Act on duplicates: a set of seen items.*

- 3158 Find the XOR of Numbers Which Appear Twice.
- 442 Find All Duplicates in an Array.

## Edge cases

- No duplicates (0).

## Related problems

- 442.
