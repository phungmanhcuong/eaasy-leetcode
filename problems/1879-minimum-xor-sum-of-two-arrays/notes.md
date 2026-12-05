## The task

Rearrange `nums2` to make the sum of `nums1[i] XOR nums2[i]` as small as possible (at most 14 numbers). Return it.

## Background

**An assignment problem on a small set.** Match `nums1[0], nums1[1], …` in order. The state is which elements of
`nums2` are already used (a bitmask); the number of used ones tells which element of `nums1` comes next.

```text
best[used + j] = min(best[used] + (nums1[i] XOR nums2[j]))     for each unused j, i = popcount(used)
```

**Size.** 2¹⁴ states × 14 choices ≈ 230,000 steps.

**Related bitmask DPs:** 1799, 1947 (maximum compatibility score sum: the same shape), 526.

## Approaches

### 1. Match nums1 in order to unused elements of nums2; dp[used] = smallest XOR sum after matching the first popcount(used) elements of nums1

**Complexity.** O(2ⁿ · n) time, O(2ⁿ) space.

<!-- code: mask_assign -->

## The general form

*Best one-to-one matching of two small lists: bitmask DP over the used items of one list.*

- 1879 Minimum XOR Sum of Two Arrays.
- 1947 Maximum Compatibility Score Sum.
- 1799 Maximize Score After N Operations.

## Edge cases

- Equal arrays (0).

## Related problems

- 1947, 1799.
