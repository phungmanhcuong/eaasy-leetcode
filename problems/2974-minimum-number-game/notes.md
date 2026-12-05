## The task

Each round, Alice removes the smallest number, then Bob removes the next smallest. Bob adds his number to the result first, then
Alice adds hers. Return the result.

## Background

**Sort, then swap each pair.** Each round takes the next two smallest numbers, and the bigger one (Bob's) goes in first.

## Approaches

### 1. Alice and Bob always take the two smallest numbers and Bob's goes into the result first; so sort and swap each pair

**Complexity.** O(n log n).

<!-- code: swap_pairs -->

## The general form

*Simulations that always take the smallest: sort first.*

- 2974 Minimum Number Game.
- 2500 Delete Greatest Value in Each Row.

## Edge cases

- Two numbers.

## Related problems

- 2500.
