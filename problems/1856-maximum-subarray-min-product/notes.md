## The task

The *min-product* of a subarray is its minimum times its sum. Return the largest min-product (all numbers are
positive), modulo 10⁹ + 7.

## Background

**Fix which element is the minimum.** If `nums[i]` is the minimum, the subarray can stretch left and right as long
as every number stays at least `nums[i]`. All numbers are positive, so taking the **whole** stretch gives the
biggest sum.

**Find each stretch with a monotonic stack** (the same as in
[problem 84](../0084-largest-rectangle-in-histogram/README.md)): the nearest smaller element on each side. Prefix
sums give each stretch's sum.

**Compare real values (64 bits), take the modulus at the end.**

## Approaches

### 1. For each element, find how far left and right it stays the minimum (monotonic stack); the best subarray with that minimum is the whole stretch; prefix sums give its sum

**Complexity.** O(n).

<!-- code: min_with_stack -->

## The general form

*"Minimum × something" over subarrays: treat each element as the minimum, find its stretch with a monotonic stack.*

- 1856 Maximum Subarray Min-Product.
- 84 Largest Rectangle in Histogram.
- 907 Sum of Subarray Minimums.

## Edge cases

- Equal values (handled by popping on ≥).
- Products beyond 32 bits.

## Related problems

- 84, 907.
