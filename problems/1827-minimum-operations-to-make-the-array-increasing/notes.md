## The task

One operation adds 1 to one number. Return the fewest operations to make the array strictly increasing.

## Background

**Raise each number only as much as needed.** Going left to right, each number must be bigger than the one before
it. Raising it to exactly `previous + 1` (if it is not already bigger) is the cheapest, and keeping it as low as
possible also helps every number after it.

## Approaches

### 1. Walk left to right; when a number is not bigger than the previous one, raise it to previous + 1 and count the steps

**Complexity.** O(n).

<!-- code: raise_greedily -->

## The general form

*Make a sequence increasing with "+1" moves: keep each value as low as the rule allows.*

- 1827 Minimum Operations to Make the Array Increasing.
- 945 Minimum Increment to Make Array Unique.

## Edge cases

- One number (0).

## Related problems

- 945.
