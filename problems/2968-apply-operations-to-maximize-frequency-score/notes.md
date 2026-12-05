## The task

You may add or subtract 1 from numbers, at most `k` times in total. Return the most copies of one value you can end up with.

## Background

**The copies should come from neighbours in sorted order.** After sorting, the best group to make equal is a window of the sorted
array.

**Cost of a window.** Making a group equal is cheapest at its median. With prefix sums, the cost is: (raise the numbers below the
median) + (lower the numbers above it), each in O(1).

**Slide the window.** A bigger window never costs less, so move the right end forward and drop numbers on the left while the cost is
above `k`.

## Approaches

### 1. Sort; the cheapest way to make a window equal is to move everything to its median, and prefix sums give that cost in O(1); slide the window, shrinking it while the cost is above k

**Complexity.** O(n log n).

<!-- code: median_window -->

## The general form

*Most equal values within a budget: sort, slide a window, and price it at the median with prefix sums.*

- 2968 Apply Operations to Maximize Frequency Score.
- 1838 Frequency of the Most Frequent Element.

## Edge cases

- `k = 0` (only values already equal).

## Related problems

- 1838.
