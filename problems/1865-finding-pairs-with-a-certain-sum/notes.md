## The task

Design a class over two arrays: `add(index, val)` adds to `nums2[index]`; `count(tot)` returns how many pairs
`(i, j)` have `nums1[i] + nums2[j] = tot`.

## Background

**Loop over the small array, look up in the big one.** `nums1` has at most 1,000 numbers and never changes; `nums2`
is big and changes. Keep a count of `nums2`'s values (update it on `add`). A query then tries each `x` in `nums1`
and looks up `tot − x`: two-sum with counts.

## Approaches

### 1. Keep a count of the values in nums2 (the one that changes); for a query, look up tot - x for each x in the small nums1

**Complexity.** O(1) per `add`, O(len(nums1)) per `count`.

<!-- code: count_second_array -->

## The general form

*Pair counting with updates: a count map for the changing side, loop over the small side.*

- 1865 Finding Pairs With a Certain Sum.
- 1 Two Sum.

## Edge cases

- Values changing many times.

## Related problems

- 1.
