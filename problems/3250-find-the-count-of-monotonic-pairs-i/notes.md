## The task

Count the pairs of arrays `(arr1, arr2)` of non-negative numbers where `arr1` never goes down, `arr2` never goes up, and
`arr1[i] + arr2[i] = nums[i]` for every `i`. Answer modulo 10⁹ + 7.

## Background

**`arr1` decides everything.** Once `arr1[i] = v` is chosen, `arr2[i] = nums[i] − v`.

**What the previous value may be.** If `arr1[i − 1] = u`:

- `arr1` does not go down: `u ≤ v`;
- `arr2` does not go up: `nums[i] − v ≤ nums[i−1] − u`, so `u ≤ v − (nums[i] − nums[i−1])`.

Both say "`u` is at most some limit", so the allowed `u` form a prefix. Prefix sums of the previous row give each count in O(1).

## Approaches

### 1. ways[v] = ways to fill up to index i with arr1[i] = v; the previous value u must satisfy u <= v (arr1 grows) and u <= v - (nums[i] - nums[i-1]) (arr2 shrinks); that is a prefix of u, so prefix sums make each step fast

**Complexity.** O(n · V) for values up to `V`.

<!-- code: value_dp -->

## The general form

*Count sequences where each step limits the previous value to a prefix: DP over the value plus prefix sums.*

- 3250 Find the Count of Monotonic Pairs I.
- 3251 Find the Count of Monotonic Pairs II.

## Edge cases

- One number (`nums[0] + 1` ways).

## Related problems

- 3251.
