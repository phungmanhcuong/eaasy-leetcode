## The task

Rearrange `nums` into `perm`. The *greatness* is the number of positions where `perm[i] > nums[i]`. Return the largest
greatness.

## Background

**It is a matching problem.** Each number should be "beaten" by a strictly bigger one. Sort the numbers. Walk them from
small to large; each number tries to beat the smallest number not yet beaten. If it is bigger, that is a match. Small
numbers are the easiest to beat, so this greedy matches the most.

## Approaches

### 1. Sort; give each number, from the smallest, the smallest number that is still unused and strictly bigger; count how many get one

**Complexity.** O(n log n).

<!-- code: beat_with_next -->

## The general form

See [problem 870](../0870-advantage-shuffle/README.md): beat as many items as possible: sort and match each with the
smallest that beats it.

- 2592 Maximize Greatness of an Array.
- 870 Advantage Shuffle.

## Edge cases

- All numbers equal (0).

## Related problems

- 870.
