## The task

A shop gives a free candy for every two you buy; the free one must cost no more than the cheaper of the two. Return the
least you can pay for all the candies.

## Background

**Sort from expensive to cheap and take them in threes.** In each group, pay for the two expensive ones and get the
third free. This makes the free candies as expensive as the rules allow.

## Approaches

### 1. Sort prices from high to low; buy them in groups of three, where the cheapest of each group is free

**Complexity.** O(n log n).

<!-- code: every_third_free -->

## The general form

*"Buy k, get one free": sort from expensive to cheap and take groups.*

- 2144 Minimum Cost of Buying Candies With Discount.
- 1561 Maximum Number of Coins You Can Get.

## Edge cases

- Fewer than three candies (no free ones).

## Related problems

- 1561.
