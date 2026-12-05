## The task

Return the length of the longest subarray whose product is **positive**.

## Background

**Only the sign matters**, not the size of the product. For subarrays that end at the current number, keep
two lengths:

- `pos`: the longest one with a positive product;
- `neg`: the longest one with a negative product.

Then for the next number:

- **positive**: both just grow by 1 (a negative product stays negative; if there was none, there still is
  none);
- **negative**: the signs flip, so the new `pos` comes from the old `neg` and the new `neg` from the old
  `pos`;
- **zero**: nothing can pass through it; both reset to 0.

This is the same idea as [problem 152](../0152-maximum-product-subarray/README.md), keeping two values because
a negative number swaps "best" and "worst".

## Approaches

### 1. For subarrays ending here, keep the longest with a positive product and the longest with a negative product; a negative number swaps them, a zero resets both

**Complexity.** O(n) time, O(1) space.

<!-- code: pos_neg_lengths -->

## The general form

See [problem 152](../0152-maximum-product-subarray/README.md): keep both the "positive" and the "negative"
state when signs can flip.

- 1567 Maximum Length of Subarray With Positive Product.
- 152 Maximum Product Subarray.

## Edge cases

- A single negative number (0).
- Zeros splitting the array.

## Related problems

- 152.
