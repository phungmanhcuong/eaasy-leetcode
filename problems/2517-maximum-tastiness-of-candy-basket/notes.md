## The task

Pick `k` different candies. The *tastiness* of the basket is the smallest price difference between any two candies in
it. Return the largest possible tastiness.

## Background

**Binary search the smallest gap.** Ask: "can we pick `k` candies with every two at least `g` apart?" If yes for `g`, then
also yes for any smaller `g`.

**Checking one gap greedily.** Sort the prices. Take the cheapest, then always the next price at least `g` above the last
one taken. Taking the earliest possible each time leaves the most room for later picks.

This is the same idea as [problem 1552](../1552-magnetic-force-between-two-balls/README.md).

## Approaches

### 1. Binary search the smallest gap g; sort the prices and pick greedily from the cheapest, taking the next price at least g higher; g works if you can pick k candies

**Complexity.** O(n log n + n log max).

<!-- code: search_gap -->

## The general form

See [problem 1552](../1552-magnetic-force-between-two-balls/README.md): maximise the minimum gap: binary search the gap,
check with a greedy pick.

- 2517 Maximum Tastiness of Candy Basket.
- 1552 Magnetic Force Between Two Balls.

## Edge cases

- Equal prices (tastiness 0).

## Related problems

- 1552.
