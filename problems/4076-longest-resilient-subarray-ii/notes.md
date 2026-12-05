## The task

Same as [4075](../4075-longest-resilient-subarray-i/) with up to 10⁵ numbers: the longest subarray where removing any one element leaves a sum divisible
by `k`.

## Background

**Same remainder everywhere.** Every element must have the same remainder `r` as the whole sum (mod `k`). So a valid subarray lies inside a run of
elements with equal remainders.

**Which lengths work?** `L` elements with remainder `r` have a sum with remainder `L · r`. It must equal `r`, so `(L − 1) · r` is a multiple of `k`.
That happens exactly when `L − 1` is a multiple of `step = k / gcd(r, k)`. Any `L` elements in a row inside the run work equally well, so in a run
of length `R` the best is `1 + ⌊(R − 1) / step⌋ · step`.

## Approaches

### 1. All elements must share one remainder r, and a run of L such elements has sum remainder L * r, which must equal r: (L - 1) * r must be a multiple of k, so L - 1 must be a multiple of k / gcd(r, k); in each maximal run of equal remainders, take the longest such L

**Complexity.** O(n log k).

<!-- code: runs_with_step -->

## The general form

*Remainder conditions on a length: solve "(L − 1) · r ≡ 0 (mod k)" with gcd instead of checking each length.*

- 4076 Longest Resilient Subarray II.
- 4075 Longest Resilient Subarray I.

## Edge cases

- Remainder 0 (every length works).

## Related problems

- 4075.
