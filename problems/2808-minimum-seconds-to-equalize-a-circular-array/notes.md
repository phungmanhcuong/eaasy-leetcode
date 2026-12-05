## The task

The array is a circle. Every second, each number may be replaced by itself or by its left or right neighbour (all at
once). Return the fewest seconds until all numbers are equal.

## Background

**Pick the final value `v`.** Every copy of `v` spreads one step left and right per second. A run of other numbers between
two copies of `v` gets filled from both sides, so a gap of distance `d` takes `d / 2` seconds (rounded down).

**So:** for each value, find the biggest distance between neighbouring copies, counting the one that wraps around the end.
The time for that value is half of it. Take the best value.

## Approaches

### 1. If everything becomes value v, it spreads from each copy of v one step left and right per second; the time is half the biggest circular gap between copies of v; take the best v

**Complexity.** O(n).

<!-- code: biggest_gap -->

## The general form

*Spreading from several sources at the same speed: the answer is half of the largest gap.*

- 2808 Minimum Seconds to Equalize a Circular Array.
- 2337 Move Pieces to Obtain a String.

## Edge cases

- A value that appears once (its gap is the whole circle).
- All equal (0).

## Related problems

- 2337.
