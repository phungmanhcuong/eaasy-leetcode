## The task

The popcount depth of a number is how many times you replace it by its number of 1 bits until it becomes 1 (see
[problem 3621](../3621-number-of-integers-with-popcount-depth-equal-to-k-i/README.md)). Queries either count the numbers in a range with depth `k`
(`k ≤ 5`), or change one number.

## Background

**Depths are tiny.** Numbers are at most 10¹⁵, so the bit count is at most 50, and the depth is at most 5 or so.

**One Fenwick tree per depth.** Tree `d` counts the positions whose number has depth `d`. A range count is two prefix reads. An update removes the
position from its old depth's tree and adds it to the new one.

## Approaches

### 1. Each number has a small popcount depth (0 to 5 matter); keep one Fenwick tree per depth over the positions; a count query reads one tree, and an update moves a position from its old depth's tree to the new one

**Complexity.** O((n + q) log n).

<!-- code: depth_fenwicks -->

## The general form

*Range counts of a few categories, with updates: one Fenwick tree per category.*

- 3624 Number of Integers With Popcount-Depth Equal to K II.
- 307 Range Sum Query - Mutable.

## Edge cases

- The number 1 (depth 0).

## Related problems

- 3621, 307.
