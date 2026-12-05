## The task

`A` and `B` are permutations of 1 to `n`. For each `i`, count the values that appear in both `A[0..i]` and `B[0..i]`.

## Background

**A value is common once it has been seen twice** (once in each array, since each array holds it only once). Count seen
values as you walk both arrays together.

## Approaches

### 1. Walk both permutations together, counting how many times each value has been seen; a value becomes common when its count reaches 2

**Complexity.** O(n).

<!-- code: seen_counts -->

## The general form

*Prefix questions over two lists: update counts as both grow.*

- 2657 Find the Prefix Common Array of Two Arrays.
- 2215 Find the Difference of Two Arrays.

## Edge cases

- Identical arrays.

## Related problems

- 2215.
