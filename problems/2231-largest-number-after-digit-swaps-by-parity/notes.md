## The task

You may swap any two digits of `num` that are both odd or both even, as often as you like. Return the largest number
possible.

## Background

**Each group moves freely among its own places.** With unlimited swaps, the odd digits can be arranged in any order on
the places that hold odd digits, and likewise for even digits. To make the number largest, put the biggest digits of
each group first.

## Approaches

### 1. Digits can only swap with digits of the same parity, so the odd digits keep the odd places and the even digits the even places; put the largest of each group first

**Complexity.** O(d log d) for `d` digits.

<!-- code: sort_by_parity -->

## The general form

*Unlimited swaps within groups: sort each group over its own places.*

- 2231 Largest Number After Digit Swaps by Parity.
- 1202 Smallest String With Swaps.

## Edge cases

- One digit.

## Related problems

- 1202.
