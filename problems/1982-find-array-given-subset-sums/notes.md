## The task

You get all `2ⁿ` subset sums of an unknown array of `n` integers (negative numbers allowed), in any order. Return
any array that has exactly these subset sums.

## Background

**The two smallest sums reveal one element.** After sorting, the smallest sum is "all negative numbers". The next
smallest differs from it by the smallest absolute value `d` of any element (either drop that negative element or
add that positive one).

**Split the sums by that element.** Every subset either uses it or not; the sums pair up as `(s, s + d)`. Pair them
greedily from the smallest. One half is the subset sums of the remaining `n − 1` elements.

**Which half, and which sign?** The remaining array's sums must include the empty set, 0. If the "smaller" half
contains 0, the element is `+d` and we keep that half; otherwise the element is `−d` and we keep the other half.
Repeat `n` times.

**Checking.** Several arrays can work; the tests rebuild all subset sums and compare.

## Approaches

### 1. Sort the sums; the gap between the two smallest is the absolute value of some element d; split the sums into pairs (s, s + d); keep the half containing 0 and record +d or -d accordingly; repeat

**Complexity.** O(n · 2ⁿ) time.

<!-- code: peel_smallest_gap -->

## The general form

*Rebuild a set from all its subset sums: peel off one element using the smallest gap.*

- 1982 Find Array Given Subset Sums.
- 1755 Closest Subsequence Sum.

## Edge cases

- Zeros in the array (`d = 0`).
- Negative elements.

## Related problems

- 1755.
