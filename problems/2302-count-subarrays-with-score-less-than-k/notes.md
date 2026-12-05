## The task

The *score* of a subarray is (its sum) × (its length). Count the subarrays with score strictly less than `k`. All
numbers are positive.

## Background

**Wider means a bigger score.** With positive numbers, adding a number raises both the sum and the length. So for a fixed
right end, the good subarrays are those starting at or after some point. As the right end moves right, that point only
moves right too: a sliding window.

**Counting.** For each right end, every start inside the window gives a good subarray: `right − left + 1` of them.

## Approaches

### 1. Numbers are positive, so a window's score only grows when it gets wider; for each right end, shrink from the left until sum * length < k; every start in the window gives a good subarray

**Complexity.** O(n).

<!-- code: window -->

## The general form

See [problem 713](../0713-subarray-product-less-than-k/README.md): count subarrays under a limit that only grows with
width: a sliding window adds `right − left + 1` per step.

- 2302 Count Subarrays With Score Less Than K.
- 713 Subarray Product Less Than K.

## Edge cases

- No subarray qualifies (0).
- Large scores (64 bits).

## Related problems

- 713.
