## The task

A train is a row of cars; `1` marks a car with illegal goods. Removing the leftmost or the rightmost car takes 1 unit of
time; removing any car from the middle takes 2. Return the least time to remove every `1` car.

## Background

**Three zones.** In the best plan, some cars are removed from the left end, some from the right end, and the bad cars
in between one by one.

**DP from the left.** `left[i]` = the cheapest way to deal with cars `0..i`. At a bad car, either remove everything up
to it from the left end (`i + 1`), or keep the earlier plan and remove this car alone (`left[i − 1] + 2`). At a good
car, nothing changes.

**Add the right end.** Everything after `i` is removed from the right end, costing `n − 1 − i`. Try every `i`.

## Approaches

### 1. Some prefix is removed from the left end (cost 1 each), some suffix from the right end (cost 1 each), and the cars in between one by one (cost 2 each); left[i] = cheapest way to clean cars 0..i using left removals or single removals; add the right end cost (n - 1 - i) and take the minimum

**Complexity.** O(n) time, O(1) space.

<!-- code: left_cost_dp -->

## The general form

*Plans with a left zone, a middle zone and a right zone: a DP for the left part plus the cost of the right part.*

- 2167 Minimum Time to Remove All Cars Containing Illegal Goods.
- 1423 Maximum Points You Can Obtain from Cards.

## Edge cases

- No bad cars (0).
- All cars bad.

## Related problems

- 1423.
