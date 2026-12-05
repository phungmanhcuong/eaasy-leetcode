## The task

An array is *squareful* if the sum of every pair of adjacent elements is a perfect square. Count the
**distinct** permutations of `nums` (as sequences of values) that are squareful. `n ≤ 12`.

## Background

**Graph view.** Make each element a node and join two elements whose sum is a perfect square. A squareful
permutation is a **Hamiltonian path** in this graph. The graph is sparse, so a search that only follows
edges prunes almost everything.

**Backtracking over permutations with duplicates** (the template of 47, Permutations II):

1. sort the array, so equal values are adjacent;
2. fill positions left to right; at one position, among equal values use only the **first unused copy**:
   skip index `i` when `a[i] == a[i−1]` and `a[i−1]` is unused;
3. additionally require `previous + a[i]` to be a perfect square.

Rule 2 makes every distinct sequence appear exactly once.

**Perfect-square test.** Sums reach 2 · 10⁹ (use 64-bit in Java). Take the integer square root and square it
back; guard against floating-point rounding (`Math.sqrt` on large values) by adjusting ±1, or use an exact
`isqrt`.

**Subset DP alternative.** `paths[mask][last]` = number of ways to order the **indices** in `mask` ending at
`last` (Held-Karp, as in 943 / 847). This counts index orderings, so each value sequence is counted
`Π (multiplicity!)` times: divide at the end. A guaranteed O(n² · 2ⁿ) bound (≈ 6 · 10⁵ steps).

**Two ways to handle duplicates**: *avoid generating them* (ordering rule in the search) or *count
everything and divide by the symmetry factor*. Both are standard; the second only works when every object
has the same number of duplicates, as here.

## Approaches

### 1. Build permutations of the sorted array position by position, skipping equal values at the same position and non-square sums

**Complexity.** Exponential in the worst case, tiny in practice.

**Choose it when** asked this question.

<!-- code: backtracking_skip_duplicates -->

### 2. Count Hamiltonian paths with DP over (used set, last index), then divide by the factorials of the multiplicities

**Complexity.** O(n² · 2ⁿ) time, O(n · 2ⁿ) space.

**Choose it when** a worst-case bound is required.

<!-- code: bitmask_dp -->

## The general form

*Count arrangements where neighbours must be compatible: Hamiltonian paths.*

- 996 Number of Squareful Arrays.
- 47 Permutations II (the duplicate-skipping rule).
- 526 Beautiful Arrangement (position-value compatibility).
- 980 Unique Paths III, 847 Shortest Path Visiting All Nodes.
- 2741 Special Permutations (the same DP with divisibility).

## Edge cases

- All values equal (1 if twice the value is a square, else 0).
- A single element (1).
- Zeros (0 + 0 = 0 is a square).
- Large sums (beyond 32 bits).

## Related problems

- 47 Permutations II, 526 Beautiful Arrangement, 2741 Special Permutations.
