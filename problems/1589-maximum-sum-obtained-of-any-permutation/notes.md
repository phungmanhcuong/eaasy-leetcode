## The task

Each request asks for the sum of `nums[start..end]`. You may rearrange `nums` first. Return the largest
possible total over all requests, modulo 10⁹ + 7.

## Background

**Only how often each position is used matters.** If position `i` is inside `c[i]` requests, the total is
`sum of nums[i] · c[i]`.

**Count the uses with a difference array.** For each request, add 1 at `start` and subtract 1 after `end`;
a running sum then gives `c[i]` for every position. That is O(n + requests) instead of walking every range.

**Put the big numbers where they are used most.** Sort the counts and sort the numbers, and pair them in
the same order (the "rearrangement inequality": matching large with large gives the largest sum).

## Approaches

### 1. Count how often each position is requested (difference array); give the largest numbers to the most requested positions by sorting both

**Complexity.** O(n log n + number of requests).

<!-- code: counts_then_pair -->

## The general form

*Many range updates, then read every position: a difference array. Maximise a weighted sum: sort both lists
the same way.*

- 1589 Maximum Sum Obtained of Any Permutation.
- 1109 Corporate Flight Bookings.
- 2285 Maximum Total Importance of Roads.

## Edge cases

- The same request twice.
- Positions no request touches (get the smallest numbers).

## Related problems

- 1109, 2285.
