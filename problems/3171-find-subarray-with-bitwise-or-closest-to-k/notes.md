## The task

Return the smallest `|k − OR(subarray)|` over all subarrays.

## Background

**Few different ORs.** Look at all subarrays that end at a given position. As they get longer, their OR can only gain bits, so there are at
most about 30 different values. Keep that set as you move along: extend each value by the new number, and add the new number alone.

## Approaches

### 1. For each end position, the ORs of all subarrays ending there take at most about 30 different values (bits only get added); keep that small set as you go and compare each value with k

**Complexity.** O(30 n).

<!-- code: or_set -->

## The general form

*Questions about ORs (or ANDs) of all subarrays: only a few different values end at each position.*

- 3171 Find Subarray With Bitwise OR Closest to K.
- 898 Bitwise ORs of Subarrays.

## Edge cases

- One number.

## Related problems

- 898.
