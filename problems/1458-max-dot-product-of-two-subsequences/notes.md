## The task

Choose a non-empty subsequence of `nums1` and one of `nums2` with the same length. Their dot product is the
sum of the products of matching elements. Return the largest possible dot product.

## Background

**Two-sequence DP, like longest common subsequence.** Let `best[i][j]` be the best answer using only the
first `i` numbers of `nums1` and the first `j` of `nums2`. For the last two numbers, either:

- skip `nums1[i−1]`: `best[i−1][j]`;
- skip `nums2[j−1]`: `best[i][j−1]`;
- pair them: `nums1[i−1] · nums2[j−1]`, plus the earlier best `best[i−1][j−1]` **only if it is positive**
  (otherwise start fresh with this pair).

**The catch: non-empty.** If all products are negative, the answer is the least negative single product,
not 0. Starting the table with "minus infinity" (not 0) prevents the empty choice.

**Related two-sequence DPs:** 1143 (LCS), 1035 (uncrossed lines), 97, 72.

## Approaches

### 1. best[i][j] over prefixes: skip nums1[i], skip nums2[j], or pair them (starting fresh if the earlier best is negative)

**Complexity.** O(m · n) time and space.

<!-- code: dp_two_sequences -->

## The general form

*Pair up elements of two sequences in order: DP over both prefixes.*

- 1458 Max Dot Product of Two Subsequences.
- 1143 Longest Common Subsequence.
- 1035 Uncrossed Lines.

## Edge cases

- All products negative (the answer is negative).
- One element each.

## Related problems

- 1143, 1035.
