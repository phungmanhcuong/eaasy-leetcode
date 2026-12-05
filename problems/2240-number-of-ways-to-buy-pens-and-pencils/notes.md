## The task

Pens cost `cost1`, pencils `cost2`. With `total` money, count the different ways to buy some number of pens and pencils
(possibly none) without going over the budget.

## Background

**Fix the number of pens.** The money left buys anywhere from 0 to `left / cost2` pencils: that is `left / cost2 + 1`
choices. Add this up over all affordable pen counts. The total can pass 32 bits.

## Approaches

### 1. For each number of pens you can afford, the money left buys 0 to (left / cost2) pencils, which is left / cost2 + 1 choices; add them up

**Complexity.** O(total / cost1).

<!-- code: count_per_pens -->

## The general form

*Count pairs under a budget: loop over one item, count the other directly.*

- 2240 Number of Ways to Buy Pens and Pencils.
- 1925 Count Square Sum Triples.

## Edge cases

- Cannot afford either (1 way: buy nothing).

## Related problems

- 1925.
