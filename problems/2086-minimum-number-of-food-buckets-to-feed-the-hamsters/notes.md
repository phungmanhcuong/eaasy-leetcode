## The task

A row has hamsters `H` and empty spots `.`. Put food buckets on empty spots so that every hamster has a bucket right
next to it (left or right). Return the fewest buckets, or −1.

## Background

**Prefer the right side.** Go left to right. If a hamster is already fed by a bucket on its left, skip it. Otherwise a
bucket on its **right** is the better choice: it may also feed the next hamster (`H.H`). Only if the right is not
free, use the left. If neither is free, it is impossible.

## Approaches

### 1. Go left to right; a hamster already fed by a bucket on its left is skipped; otherwise put a bucket on its right if possible (it may also feed the next hamster), else on its left, else return -1

**Complexity.** O(n).

<!-- code: bucket_right_first -->

## The general form

*Cover points from left to right: place each cover as far right as still helps.*

- 2086 Minimum Number of Food Buckets to Feed the Hamsters.
- 2027 Minimum Moves to Convert String.

## Edge cases

- A hamster boxed in by other hamsters or the ends (−1).

## Related problems

- 2027.
