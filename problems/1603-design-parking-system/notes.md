## The task

A car park has a fixed number of spaces for big, medium and small cars. Each car can only use a space of its
own size. `addCar(type)` parks a car if possible and says whether it worked.

## Background

**Three counters.** Keep how many spaces are left for each size; a car parks when its counter is above 0.

## Approaches

### 1. Keep the number of free spaces for each car size; a car parks if its size still has a free space

**Complexity.** O(1) per call.

<!-- code: free_spaces -->

## The general form

*Simple designs: keep exactly the counts the questions need.*

- 1603 Design Parking System.
- 1656 Design an Ordered Stream.

## Edge cases

- A size with no spaces at all.

## Related problems

- 1656.
