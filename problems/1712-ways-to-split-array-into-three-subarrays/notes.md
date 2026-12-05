## The task

Split the array (all numbers ≥ 0) into three non-empty parts, left, middle and right, so that
`sum(left) ≤ sum(middle) ≤ sum(right)`. Count the ways, modulo 10⁹ + 7.

## Background

**Prefix sums turn the rules into ranges.** Say the left part ends before index `i` and the middle part
before index `j`. With prefix sums:

- `middle ≥ left` means `prefix[j] ≥ 2 · prefix[i]`;
- `right ≥ middle` means `prefix[j] ≤ (total + prefix[i]) / 2`.

**Prefix sums never go down** (no negative numbers), so the allowed `j` form one block. Find its two ends with
binary search. Add up the block sizes for every `i`.

**Stop early** when the left part is more than a third of the total: it can no longer be the smallest.

**Two pointers also work** (both ends of the block only move right as `i` grows): O(n).

## Approaches

### 1. For each end of the left part, the middle part's end must lie in a range found by two binary searches on the prefix sums

**Complexity.** O(n log n) time, O(n) space.

<!-- code: binary_search_middle -->

## The general form

*Count split points that satisfy sum rules: prefix sums turn the rules into a range; binary search its ends.*

- 1712 Ways to Split Array Into Three Subarrays.
- 1013 Partition Array Into Three Parts With Equal Sum.
- 1573 Number of Ways to Split a String.

## Edge cases

- All zeros (every split works).
- A large first number (no split works).

## Related problems

- 1013, 1573.
