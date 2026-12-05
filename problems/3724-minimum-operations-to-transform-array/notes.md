## The task

`nums2` has one more number than `nums1`. One operation adds or subtracts 1 from a number, or appends a copy of a number to the end. Return the fewest
operations to turn `nums1` into `nums2`.

## Background

**Exactly one copy is needed** for the extra last number. Every other number just walks from `a_i` to `b_i`, costing `|a_i − b_i|`.

**When to copy.** Copy number `i` at the moment its walk passes closest to the last target. If the last target lies between `a_i` and `b_i`, the copy
costs nothing extra; otherwise it needs the distance to the nearer end. Pick the best `i`.

## Approaches

### 1. Each number moves to its target at cost |a - b|; one extra operation copies some number to the end, and the copy can be taken at any moment of that number's walk, so the extra cost is 0 if the last target lies between a_i and b_i, else the distance to the nearer end; take the best i

**Complexity.** O(n).

<!-- code: copy_on_the_way -->

## The general form

*One special operation among many plain ones: do the plain part, then pick the cheapest moment for the special one.*

- 3724 Minimum Operations to Transform Array.
- 1658 Minimum Operations to Reduce X to Zero.

## Edge cases

- The last target lies between some `a_i` and `b_i` (no extra cost).

## Related problems

- 1658.
