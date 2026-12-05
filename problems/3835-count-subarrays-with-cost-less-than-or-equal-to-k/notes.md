## The task

The cost of a subarray is (its max − its min) × its length. Count the subarrays with cost at most `k`.

## Background

**Longer is never cheaper.** Extending a subarray can only raise its max, lower its min and add length, so the cost only grows. That means for each
right end, the valid left ends form a block ending at the right end, and that block's start never moves left as the right end moves right.

**Two pointers with deques.** Two monotonic deques give the window's max and min at any moment. Shrink from the left while the cost is too high, then
add the window length to the count.

## Approaches

### 1. For a fixed right end, the cost only grows as the window extends left; so slide two pointers, keeping the window's max and min in two monotonic deques, and add the number of valid left ends for each right end

**Complexity.** O(n).

<!-- code: window_with_deques -->

## The general form

*Count subarrays under a limit that only grows with the window: two pointers, monotonic deques for max and min.*

- 3835 Count Subarrays With Cost Less Than or Equal to K.
- 2762 Continuous Subarrays.

## Edge cases

- `k = 0` (only runs of equal numbers).

## Related problems

- 1438, 2762.
