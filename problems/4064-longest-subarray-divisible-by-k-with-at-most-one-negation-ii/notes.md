## The task

Same as [4063](../4063-longest-subarray-divisible-by-k-with-at-most-one-negation-i/) with up to 10⁵ numbers and `k ≤ 3000`: return the longest subarray
whose sum is divisible by `k`, or becomes so after flipping one element's sign.

## Background

**In prefix-sum terms.** The subarray `nums[l .. r − 1]` has sum `P[r] − P[l]`. With residues `a = P[l] mod k` and `b = P[r] mod k`, it is valid when
`a = b`, or when some element `x` inside has `2x ≡ b − a (mod k)`.

**Only the extremes matter.** For a pair of residues `(a, b)`, the longest choice is the first index with residue `a` and the last with residue `b`. That
longer subarray contains any shorter one with the same residues, and so contains its good element too. So we only test pairs of residues: at most
`R² ≤ 3000²`.

**Testing a pair fast.** Sweep the starts from right to left. For each value `c` of `2x mod k`, keep the nearest index at or after the current start
that has it. The pair works when that index is before the end.

## Approaches

### 1. A subarray between prefix sums with residues a (start) and b (end) works when a = b, or when some element inside has 2x = b - a (mod k); for each pair of residues only the first a and the last b matter, so sweep starts from right to left, keeping for each value of 2x mod k its nearest position, and test every end residue b

**Complexity.** O(n + R²), with `R ≤ min(k, n + 1)` residues that appear.

<!-- code: residue_pairs_sweep -->

## The general form

*Longest subarray with a condition on (start residue, end residue): only the first start and the last end of each residue matter.*

- 4064 Longest Subarray Divisible by K With at Most One Negation II.
- 523 Continuous Subarray Sum.

## Edge cases

- No valid subarray (0).

## Related problems

- 4063, 523.
