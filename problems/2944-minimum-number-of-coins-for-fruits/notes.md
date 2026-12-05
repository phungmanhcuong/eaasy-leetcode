## The task

Fruit `i` (counting from 1) costs `prices[i]`. Buying it gives you the next `i` fruits for free. You may still buy a free fruit if
that helps. Return the fewest coins to get all fruits.

## Background

**Look at the fruits we pay for.** The first fruit must be bought. After buying fruit `i`, fruits `i + 1 … 2i` are free, so the next
fruit we pay for can be any of `i + 1 … 2i + 1` (paying earlier can be worth it, because a later fruit gives more free ones).

**DP from the back.** `cost[i]` is the cheapest way to get fruits `i … n` when we buy fruit `i`. If its free fruits reach the end,
that is just its price.

## Approaches

### 1. cost[i] = cheapest way to get fruits i..n when fruit i is bought; buying fruit i (1-based) makes the next i fruits free, so the next fruit we must pay for is somewhere in i+1 .. 2i+1

**Complexity.** O(n²); a monotonic queue makes it O(n).

<!-- code: back_dp -->

## The general form

*"Buying this covers the next few": DP over the items you pay for.*

- 2944 Minimum Number of Coins for Fruits.
- 983 Minimum Cost For Tickets.

## Edge cases

- One fruit.

## Related problems

- 983.
