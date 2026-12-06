## The task

Same as [4111](../4111-count-consistent-subarrays-i/) with up to 2 · 10⁵ numbers: count the subarrays whose bitwise AND equals their smallest number.

## Background

**When AND equals the minimum.** The AND is never bigger than the minimum `m`. It equals `m` exactly when every element has all of `m`'s 1-bits.

**Give each subarray to one owner.** Let the owner be the leftmost position of the minimum. For owner `i`:

- it can stretch left until the previous value that is smaller or equal (that one would own it otherwise), and right until the next smaller value;
- it can only stretch over elements that have all of `nums[i]`'s bits. The nearest element missing one of those bits comes from "last index missing bit
  b" (and "next index missing bit b"), checked for each 1-bit of `nums[i]`.

The owner's count is (choices of start) × (choices of end).

## Approaches

### 1. AND equals the minimum m exactly when every element contains all of m's bits; give each subarray to its leftmost minimum i; it may stretch left to the previous smaller-or-equal value and right to the next smaller value, and both ways only while the elements keep all of m's bits (per-bit last and next missing positions)

**Complexity.** O(n · 20).

<!-- code: min_owner_with_submask -->

## The general form

*Count subarrays by a rule tied to their minimum: give each subarray to its leftmost minimum, then shrink the reach by the extra rule.*

- 4114 Count Consistent Subarrays II.
- 907 Sum of Subarray Minimums.

## Edge cases

- Zeros (every number has all of 0's bits).
- Equal minimums (only the leftmost owns the subarray).

## Related problems

- 4111, 907.
