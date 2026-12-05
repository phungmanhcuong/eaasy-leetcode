## The task

The numbers are all different. A right shift moves every number one place to the right (the last one goes to the front).
Return the fewest right shifts that sort the array, or −1.

## Background

**A rotated sorted array goes down only once.** For example `3 4 5 1 2` goes down once, between 5 and 1.

- No drop: it is already sorted (0 shifts).
- One drop at index `i`, and the last number is smaller than the first: shifting right `n − i` times brings the part from `i`
  to the front.
- Anything else: impossible.

## Approaches

### 1. A sorted array that was rotated goes down at most once; find that drop; it must be the only one, and the last number must be smaller than the first; then n - (drop index) shifts put it back

**Complexity.** O(n).

<!-- code: one_drop -->

## The general form

*"Is it a rotated sorted array?": count the places where it goes down.*

- 2855 Minimum Right Shifts to Sort the Array.
- 1752 Check if Array Is Sorted and Rotated.

## Edge cases

- Already sorted (0).

## Related problems

- 1752.
