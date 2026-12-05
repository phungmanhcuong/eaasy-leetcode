## The task

Bags have capacities and some rocks already. You have extra rocks to put in any bags. Return the most bags that can be
completely full.

## Background

**Fill the cheapest bags first.** Each bag needs `capacity − rocks` more. To fill as many bags as possible, spend the
rocks on the bags that need the fewest.

## Approaches

### 1. Work out how many rocks each bag still needs; fill the bags that need the fewest first

**Complexity.** O(n log n).

<!-- code: fill_smallest_gaps -->

## The general form

*"As many as possible within a budget": sort by cost, take the cheapest first.*

- 2279 Maximum Bags With Full Capacity of Rocks.
- 1833 Maximum Ice Cream Bars.

## Edge cases

- Bags that are already full (cost 0).

## Related problems

- 1833.
