## The task

One operation adds 2 to one number and subtracts 2 from another. Return the fewest operations to make `nums` contain the
same numbers as `target` (in any order). It is always possible.

## Background

**Steps of 2 keep the parity.** Odd numbers must become odd targets and even numbers even targets.

**Pair sorted with sorted.** Within each parity, matching the smallest with the smallest (and so on) keeps the total gap
smallest, as in [problem 2037](../2037-minimum-number-of-moves-to-seat-everyone/README.md).

**Counting steps.** Every step closes 2 units of gap going up and 2 going down: 4 units in total. So the answer is the total
gap divided by 4.

## Approaches

### 1. Each step moves 2 up on one number and 2 down on another, so parity never changes; pair odd numbers with odd targets and even with even, both sorted; the total of the gaps divided by 4 is the number of steps

**Complexity.** O(n log n).

<!-- code: sorted_by_parity -->

## The general form

*Matching two multisets: split by what the moves cannot change, then pair in sorted order.*

- 2449 Minimum Number of Operations to Make Arrays Similar.
- 2037 Minimum Number of Moves to Seat Everyone.

## Edge cases

- Already similar (0).

## Related problems

- 2037.
