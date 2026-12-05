## The task

One operation adds 1 to any number. With at most `k` operations, return the highest count of one value you can
reach.

## Background

**Make some numbers equal to a bigger one.** After sorting, if we want several numbers to end at value `x`, the
best ones to use are the numbers just below `x` (they need the fewest additions). So the chosen numbers form a
**window** in the sorted array, all raised to its largest value.

**The cost of a window** is `(largest) × (window size) − (window sum)`. Slide a window: grow it to the right;
while the cost is above `k`, shrink it from the left.

**Use 64-bit numbers:** the cost can pass 2³¹.

## Approaches

### 1. Sort; for each right end, the cheapest way to make the window equal raises everything to the right end's value; shrink from the left while that costs more than k

**Complexity.** O(n log n) time.

<!-- code: window_raise_to_max -->

## The general form

*Make a group equal with a budget: sort, then a sliding window priced by "max × size − sum".*

- 1838 Frequency of the Most Frequent Element.
- 2448 Minimum Cost to Make Array Equal.
- 1004 Max Consecutive Ones III.

## Edge cases

- `k` large enough to make everything equal.
- Large values (64-bit cost).

## Related problems

- 2448, 1004.
