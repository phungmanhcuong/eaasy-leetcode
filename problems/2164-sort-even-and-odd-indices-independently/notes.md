## The task

Sort the numbers at even positions in increasing order and the numbers at odd positions in decreasing order, each among
themselves.

## Background

**Pull out each group, sort it, put it back.**

## Approaches

### 1. Take the numbers at even places and sort them up; take the numbers at odd places and sort them down; put them back

**Complexity.** O(n log n).

<!-- code: sort_each_half -->

## The general form

*Sort groups of positions separately: extract, sort, write back.*

- 2164 Sort Even and Odd Indices Independently.
- 922 Sort Array By Parity II.

## Edge cases

- Two numbers.

## Related problems

- 922.
