## The task

Was this array made by rotating a sorted (non-decreasing) array?

## Background

**Look at the array as a circle.** A sorted array, read around a circle, goes down only once: from the largest
number back to the smallest. Rotating it does not change that. So count the places where a number is bigger
than the next one (wrapping from the end to the start): there must be at most one.

## Approaches

### 1. Walk around the array as a circle and count places where a number is bigger than the next; a rotated sorted array has at most one

**Complexity.** O(n) time, O(1) space.

<!-- code: count_drops -->

## The general form

*Rotated sorted arrays: count the drops around the circle.*

- 1752 Check if Array Is Sorted and Rotated.
- 33 Search in Rotated Sorted Array.

## Edge cases

- All equal (no drops).
- Not rotated at all.

## Related problems

- 33.
