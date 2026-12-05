## The task

There are land rides and water rides, each opening at a start time and lasting some duration. Ride one land ride and one water ride, in either
order. A ride can start at its opening time or later. Return the earliest time you can finish both.

## Background

**Few rides.** At most 100 of each, so try every pair in both orders. The second ride starts at the later of "it opens" and "the first one ends".

For many rides, see [problem 3635](../3635-earliest-finish-time-for-land-and-water-rides-ii/README.md).

## Approaches

### 1. Try every land ride with every water ride, in both orders; the second ride starts at the later of its opening time and the end of the first ride; keep the earliest finish

**Complexity.** O(n · m).

<!-- code: both_orders -->

## The general form

*Two tasks in either order: try both orders.*

- 3633 Earliest Finish Time for Land and Water Rides I.
- 3635 Earliest Finish Time for Land and Water Rides II.

## Edge cases

- The second ride opens long after the first ends.

## Related problems

- 3635.
