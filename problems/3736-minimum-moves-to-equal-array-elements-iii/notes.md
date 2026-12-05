## The task

One move adds 1 to one number. Return the fewest moves to make all numbers equal.

## Background

**Everything goes up to the largest number.** Numbers cannot go down, and going above the largest only adds moves. So the moves are
`max · n − sum`.

## Approaches

### 1. Numbers can only go up, so every number must reach the largest one; the moves are max * n - sum

**Complexity.** O(n).

<!-- code: raise_to_max -->

## The general form

*"Only increase until equal": everything meets at the maximum.*

- 3736 Minimum Moves to Equal Array Elements III.
- 453 Minimum Moves to Equal Array Elements.

## Edge cases

- Already equal (0).

## Related problems

- 453.
