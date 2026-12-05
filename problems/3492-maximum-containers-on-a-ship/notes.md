## The task

A ship deck has `n × n` cells, one container each. Every container weighs `w`, and the total may not go over `maxWeight`. How many containers fit?

## Background

**Two limits.** The cells allow `n²` containers; the weight allows `maxWeight / w` (rounded down). Take the smaller.

## Approaches

### 1. There are n * n cells and the weight allows maxWeight / w containers; the answer is the smaller of the two

**Complexity.** O(1).

<!-- code: two_limits -->

## The general form

*Several limits on one count: the answer is the smallest limit.*

- 3492 Maximum Containers on a Ship.
- 1103 Distribute Candies to People.

## Edge cases

- The weight limit is the smaller one.

## Related problems

- 1103.
