## The task

Pick a start index where `nums` is 0 and a direction. Walk: on a 0, keep going; on a positive number, lower it by 1 and turn around. Stop when
you leave the array. The choice is *valid* if everything ends at 0. Count the valid choices.

## Background

**The walk takes from both sides in turn.** Every time it turns around, it has taken 1 from the side it was heading to. So it alternates sides,
one unit at a time, starting with the side it first faces.

- If both sides add up to the same amount, they run out together: both directions work.
- If one side has exactly 1 more, it works only when you start towards that bigger side.
- Otherwise one side runs out too early.

## Approaches

### 1. The bouncing walk ends with everything at zero exactly when the sums on both sides of the start are equal (both directions work) or differ by 1 (only the direction towards the bigger side works)

**Complexity.** O(n).

<!-- code: balance_sides -->

## The general form

*Simulations that alternate between two sides: compare the two sides' totals.*

- 3354 Make Array Elements Equal to Zero.
- 2574 Left and Right Sum Differences.

## Edge cases

- All zeros (every start works both ways).

## Related problems

- 2574.
