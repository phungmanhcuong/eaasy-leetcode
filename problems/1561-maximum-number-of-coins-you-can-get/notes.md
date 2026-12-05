## The task

There are `3n` piles of coins. Each round you choose any 3 piles; Alice takes the largest, you take the
second largest, Bob takes the smallest. Return the most coins you can get.

## Background

**Give Bob the smallest piles.** Bob gets one pile per round no matter what, so let him take the `n` smallest
piles. The remaining `2n` piles go to Alice and you.

**Pair the rest from the top.** Each round, take the two largest piles left (plus one of Bob's small ones):
Alice gets the largest, you get the second largest. In sorted order, that means you take every second pile
starting from position `n`.

## Approaches

### 1. Sort; each round Alice takes the largest, you the next largest, Bob the smallest; so you get every second pile from the top, n/3 times

**Complexity.** O(n log n).

<!-- code: second_largest_each_round -->

## The general form

*Greedy sharing games: sort and give each player the items they would get in the best order.*

- 1561 Maximum Number of Coins You Can Get.
- 2144 Minimum Cost of Buying Candies With Discount.

## Edge cases

- Three piles (you get the middle one).

## Related problems

- 2144.
