## The task

Count the pairs `i < j` with `nums[i] == nums[j]`.

## Background

**Count as you go.** When you reach a number, it pairs with every equal number already seen. Keep a count per
value and add it before increasing it.

(Equivalently: a value that appears `c` times makes `c · (c − 1) / 2` pairs.)

## Approaches

### 1. Go left to right; each number forms a good pair with every equal number seen before it

**Complexity.** O(n).

<!-- code: count_seen -->

## The general form

*Count equal pairs: a running count per value.*

- 1512 Number of Good Pairs.
- 2001 Number of Pairs of Interchangeable Rectangles.

## Edge cases

- No repeats (0).
- All equal.

## Related problems

- 2001.
