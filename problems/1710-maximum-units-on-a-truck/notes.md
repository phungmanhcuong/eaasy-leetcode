## The task

Each box type has a number of boxes and a number of units per box. A truck holds at most `truckSize` boxes.
Return the most units it can carry.

## Background

**Every box takes one place, so take the boxes with the most units first.** Sort the types by units per box
and load until the truck is full. (This works because every box has the same "size"; with different sizes it
would be a knapsack problem.)

## Approaches

### 1. Load the box types with the most units per box first, until the truck is full

**Complexity.** O(n log n).

<!-- code: most_units_first -->

## The general form

*Fill a capacity with items of equal size: take the most valuable first.*

- 1710 Maximum Units on a Truck.
- 1029 Two City Scheduling.

## Edge cases

- The truck can take everything.

## Related problems

- 1029.
