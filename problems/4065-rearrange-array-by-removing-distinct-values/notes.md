## The task

Repeat until `nums` is empty: take one copy of every value still present, and append them in ascending order. Return everything appended.

## Background

**Round by round.** In round `t` (from 0), a value still has a copy exactly when it appeared more than `t` times. So count each value, then for each
round list the values with a count above `t`, in ascending order.

## Approaches

### 1. Round t takes one copy of every value that still has more than t copies, in ascending order; count each value, then list the rounds

**Complexity.** O(n + V · rounds).

<!-- code: rounds_by_count -->

## The general form

*Repeated "one of each" rounds: round `t` contains the values with count above `t`.*

- 4065 Rearrange Array by Removing Distinct Values.
- 2610 Convert an Array Into a 2D Array With Conditions.

## Edge cases

- One value repeated (each round has one element).

## Related problems

- 2610.
