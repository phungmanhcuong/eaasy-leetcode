## The task

`E` means someone enters the waiting room, `L` means someone leaves. Every person needs a chair. Return the fewest chairs needed.

## Background

**The busiest moment decides.** Keep a running count of people inside; the answer is its highest value.

## Approaches

### 1. Count people in the room as they enter and leave; the chairs needed is the highest count reached

**Complexity.** O(n).

<!-- code: peak_people -->

## The general form

*Capacity needed over time: the peak of a running count.*

- 3168 Minimum Number of Chairs in a Waiting Room.
- 1094 Car Pooling.

## Edge cases

- Nobody leaves.

## Related problems

- 1094.
