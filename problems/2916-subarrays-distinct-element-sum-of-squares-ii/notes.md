## The task

Same as [problem 2913](../2913-subarrays-distinct-element-sum-of-squares-i/README.md), but with up to 10⁵ numbers: add up
(number of different values)² over all subarrays, modulo 10⁹ + 7.

## Background

**Move the right end one step at a time.** Keep, for every start, the count `c` of different values in `nums[start..right]`.

**What a new value changes.** The new value `x` is new only for subarrays that start after its previous copy. For those starts,
`c` becomes `c + 1`, so `c²` grows by `2c + 1`. For the other starts nothing changes.

**So we need two fast operations** on a range of starts:

- the sum of their counts (to get the total growth `2 · (sum of c) + (how many starts)`),
- add 1 to all of them.

A segment tree with *lazy* range-add does both in O(log n).

## Approaches

### 1. Move the right end; the new value adds 1 to the distinct count of every subarray that starts after its previous copy; a square grows by 2c + 1, so keep the sum of counts over all starts in a segment tree with range add

**Complexity.** O(n log n).

<!-- code: range_add_tree -->

## The general form

*Sum of squares over all subarrays: track how each square grows (`(c + 1)² = c² + 2c + 1`), with range add and range sum.*

- 2916 Subarrays Distinct Element Sum of Squares II.
- 2262 Total Appeal of A String.

## Edge cases

- All values equal.

## Related problems

- 2913, 2262.
