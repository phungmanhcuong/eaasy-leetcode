## The task

Both arrays are sorted (negative numbers allowed). Among all products `nums1[i] · nums2[j]`, return the `k`-th smallest.

## Background

**Binary search the answer.** "How many products are at most `x`?" grows with `x`. The answer is the smallest `x` with
at least `k` such products.

**Counting products at most `x`.** For each `a` in `nums1`:

- `a > 0`: `a · b ≤ x` means `b ≤ x / a` (rounded down): a prefix of the sorted `nums2`;
- `a < 0`: dividing by a negative flips the sign: `b ≥ x / a` (rounded up): a suffix;
- `a = 0`: the product is 0, so all pairs count when `x ≥ 0`.

Each count is a binary search. Careful rounding with negative numbers is the tricky part (use floor division).

## Approaches

### 1. Binary search the product value; count pairs with product at most it by binary searching nums2 for each a in nums1 (direction depends on the sign of a)

**Complexity.** O(n log m log range).

<!-- code: search_product -->

## The general form

*k-th smallest among many pair values: binary search the value, count pairs below it.*

- 2040 Kth Smallest Product of Two Sorted Arrays.
- 378 Kth Smallest Element in a Sorted Matrix.
- 719 Find K-th Smallest Pair Distance.

## Edge cases

- Negative numbers and zeros.
- `k` equal to the number of pairs.

## Related problems

- 378, 719.
