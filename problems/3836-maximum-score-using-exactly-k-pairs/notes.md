## The task

Choose exactly `k` pairs `(i, j)`, with the `i`s increasing and the `j`s increasing. Each pair scores `nums1[i] · nums2[j]`. Return the best total.

## Background

**Like a longest common subsequence, but with scores.** `best[t][i][j]` is the best total using `t` pairs from the first `i` numbers of `nums1` and the
first `j` of `nums2`. The last numbers are either skipped (one of them) or paired together.

**Exactly `k`.** Totals can be negative, so impossible states must be marked as "cannot be done" rather than 0. With `t = 0` every state is 0.

## Approaches

### 1. best[t][i][j] = best score using t pairs from the first i numbers of nums1 and the first j of nums2: skip nums1[i - 1], skip nums2[j - 1], or pair them

**Complexity.** O(k · n · m) time, O(n · m) memory.

<!-- code: pairs_dp -->

## The general form

*Matching two sequences in order: a DP over prefixes of both, plus a counter when the number of matches is fixed.*

- 3836 Maximum Score Using Exactly K Pairs.
- 1458 Max Dot Product of Two Subsequences.

## Edge cases

- All products negative (still exactly `k` pairs).

## Related problems

- 1458, 1143.
