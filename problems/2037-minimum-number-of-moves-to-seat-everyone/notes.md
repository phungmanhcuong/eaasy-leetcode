## The task

Each student moves one step at a time to a seat; each seat takes one student. Return the fewest total steps.

## Background

**Sort both and pair in order.** Crossing assignments (a left student taking a right seat while a right student takes
a left one) never save steps, so the sorted pairing is best.

## Approaches

### 1. Sort seats and students; pair them in order; add the distances

**Complexity.** O(n log n).

<!-- code: sorted_pairs -->

## The general form

*Match two groups on a line with the least total distance: sort both, pair in order.*

- 2037 Minimum Number of Moves to Seat Everyone.
- 1433 Check If a String Can Break Another String.

## Edge cases

- Several seats at one spot.

## Related problems

- 1433.
