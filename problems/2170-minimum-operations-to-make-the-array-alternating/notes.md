## The task

Make the array *alternating*: every number equals the number two places before it, and every number differs from its
neighbour. One operation changes any number. Return the fewest operations.

## Background

**Two groups.** All even places must hold one value `a`, all odd places another value `b ≠ a`. Keeping as many numbers
as possible means choosing the most common value in each group.

**The clash.** If both groups' most common value is the same, one group must take its **second** most common value. Try
both options. (A group may have no second value, then it counts as 0.)

## Approaches

### 1. Even places must all become one value and odd places another, different value; keep the most common value of each group (or its second most common if the two clash); everything else changes

**Complexity.** O(n).

<!-- code: top_two_counts -->

## The general form

*Two groups that must pick different values: the top two counts of each group are enough.*

- 2170 Minimum Operations to Make the Array Alternating.
- 1004 Max Consecutive Ones III.

## Edge cases

- One number (0).
- Both groups prefer the same value.

## Related problems

- 1004.
