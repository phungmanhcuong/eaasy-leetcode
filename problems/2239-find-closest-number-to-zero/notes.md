## The task

Return the number closest to 0. If two are equally close, return the larger one.

## Background

**One scan with a tie-break:** smaller absolute value wins; equal absolute values go to the larger number.

## Approaches

### 1. Keep the number with the smallest absolute value; on a tie, keep the larger one

**Complexity.** O(n).

<!-- code: closest -->

## The general form

*"Best by one rule, then by another": compare by a pair of keys.*

- 2239 Find Closest Number to Zero.
- 658 Find K Closest Elements.

## Edge cases

- Both `x` and `−x` present.

## Related problems

- 658.
