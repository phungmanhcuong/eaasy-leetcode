## The task

Count the ways to cut the array into pieces so that no value appears in two different pieces, modulo 10⁹ + 7.

## Background

**Where can we cut?** All copies of a value must stay together, so a piece has to reach the last copy of every value it contains.
Walk from the left, keeping the furthest "last copy" seen. If that reach is exactly the current index, a cut right after it is
allowed.

**Count the choices.** Each allowed cut can be used or not, independently. With `c` allowed cuts there are `2^c` ways.

## Approaches

### 1. All copies of a value must be in the same piece, so a cut is only allowed where no value's first and last copies are on both sides; count those places c; each can be cut or not, giving 2^c

**Complexity.** O(n).

<!-- code: free_cuts -->

## The general form

See [problem 763](../0763-partition-labels/README.md): pieces that must hold every copy of their values: track the furthest last
copy.

- 2963 Count the Number of Good Partitions.
- 763 Partition Labels.

## Edge cases

- All equal (1 way).

## Related problems

- 763.
