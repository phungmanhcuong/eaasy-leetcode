## The task

A robber robs at least `k` houses, never two neighbours. The robber's *capability* is the most money taken from one house.
Return the smallest possible capability.

## Background

**Binary search the capability `c`.** With a bigger `c`, more houses are allowed, so it only gets easier.

**Checking one `c` greedily.** Walk from the left. Rob a house as soon as its money is at most `c`, then skip its
neighbour. Taking a house as early as possible never blocks more houses than skipping it would.

## Approaches

### 1. Binary search the capability c; check it greedily from the left: rob a house as soon as its money is at most c, then skip its neighbour; c works if you rob at least k houses

**Complexity.** O(n log max).

<!-- code: search_capability -->

## The general form

See [problem 198](../0198-house-robber/README.md): "no two neighbours" choices; minimise the max by binary search plus a
greedy count.

- 2560 House Robber IV.
- 198 House Robber.

## Edge cases

- `k = 1` (the smallest house).

## Related problems

- 198.
