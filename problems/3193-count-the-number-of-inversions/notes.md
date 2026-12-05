## The task

Count the permutations of `0 … n − 1` such that, for each requirement `[end, cnt]`, the prefix `perm[0..end]` has exactly `cnt` inversions
(pairs in the wrong order). Answer modulo 10⁹ + 7.

## Background

**Only relative order matters.** Build the prefix one element at a time. The new element (the `i`-th, counting from 0) can be placed at any
rank among the first `i + 1` elements; it creates `add` inversions if it is smaller than `add` of the earlier ones, for any `add` from 0 to
`i`.

**DP over the inversion count.** `ways[j]` counts prefix orders with `j` inversions. At each required end, throw away every count except the
required one. The counts never need to go above the largest requirement (at most 400).

## Approaches

### 1. Build the permutation one element at a time; the new element can sit at any rank among the first i + 1, adding 0..i inversions; ways[j] = permutations of the prefix with j inversions; at each required end, keep only the required count

**Complexity.** O(n · C · n) for counts up to `C`; a running sum makes it O(n · C).

<!-- code: inversions_dp -->

## The general form

See [problem 629](../0629-k-inverse-pairs-array/README.md): permutations by number of inversions: insert elements one at a time; each
adds 0..i inversions.

- 3193 Count the Number of Inversions.
- 629 K Inverse Pairs Array.

## Edge cases

- A requirement that cannot be met (0).

## Related problems

- 629.
