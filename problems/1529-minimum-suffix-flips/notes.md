## The task

A string of 0s starts out. In one operation you pick a position and flip every bit **from there to the end**.
Return the fewest operations to reach `target`.

## Background

**Work from the left.** The first bit can only be fixed by a flip starting at position 0; later flips do not
touch it. Once it is right, move on. So go left to right, remembering what the remaining bits currently look
like: whenever the target bit differs, flip from here.

That means the answer is the number of places where the target changes value, counting a change from the
starting `0` before the first bit.

**Related:** 995 (flips of fixed length), 1653, 2712.

## Approaches

### 1. Each flip changes everything to its right, so a flip is needed exactly where the target differs from the bit before it (starting from 0)

**Complexity.** O(n) time, O(1) space.

<!-- code: count_changes -->

## The general form

*Operations that affect a whole suffix: decide left to right; count where the target changes.*

- 1529 Minimum Suffix Flips.
- 995 Minimum Number of K Consecutive Bit Flips.

## Edge cases

- All zeros (0).
- All ones (1).

## Related problems

- 995.
