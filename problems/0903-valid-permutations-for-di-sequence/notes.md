## The task

A string of `D` and `I` of length `n` describes a permutation of `0 … n`: `s[i] = 'D'` means
`perm[i] > perm[i+1]`, `'I'` means `perm[i] < perm[i+1]`. Count the valid permutations modulo 10⁹ + 7.

## Background

**The actual values do not matter, only the relative order.** Whether the next element can be larger or
smaller than the last one depends on how the last element ranks among the numbers **not yet used**, and that is
determined by its rank among the numbers already used. So the state is

```text
ways[i][j] = number of ways to arrange i + 1 numbers obeying s[0 … i−1], such that the last number is the
             (j + 1)-th smallest of them                                  (0 ≤ j ≤ i)
```

Think of the first `i + 1` positions as a permutation of `0 … i` (relabel by rank).

**Appending one more number with rank `j` among `i + 2`** shifts every earlier number of rank ≥ `j` up by
one. Then:

```text
s[i] = 'I' (new > previous):   the previous last had rank p < j        ways[i+1][j] = Σ_{p < j} ways[i][p]
s[i] = 'D' (new < previous):   the previous last had rank p ≥ j        ways[i+1][j] = Σ_{p ≥ j} ways[i][p]
```

**Prefix sums make each row O(n).** The sums are prefix sums (for `I`) or suffix sums (for `D`) of the previous
row: accumulate while filling. O(n²) overall instead of O(n³); n ≤ 200 allows both.

**The "insert by rank" idea** is the key to permutation-counting DPs: build the permutation left to right and
track only the *rank of the last element* (or how many unused numbers are smaller). It reappears in 629
(inverse pairs: insert the largest element), 1866 (sticks visible), 2478-style counting.

## Approaches

### 1. DP over (length, rank of the last element among those used), each row built from prefix sums of the previous one

**Complexity.** O(n²) time, O(n) space.

**Choose it when** asked this question.

<!-- code: dp_with_prefix_sums -->

### 2. The same recurrence with explicit sums

**Complexity.** O(n³) time; the recurrence as derived.

<!-- code: dp_direct_sums -->

## The general form

See the table in [problem 629](../0629-k-inverse-pairs-array/README.md): range sums over the previous DP row.

- 903 Valid Permutations for DI Sequence (rank of the last element).
- 942 DI String Match (construct one permutation: greedy with low / high).
- 629 K Inverse Pairs Array.
- 484 Find Permutation, 2375 Construct Smallest Number From DI String.
- 1866 Number of Ways to Rearrange Sticks With K Sticks Visible.

## Edge cases

- All `I` or all `D` (exactly one permutation).
- A single character.
- Long alternating strings (large counts: the modulus).

## Related problems

- 942 DI String Match, 629 K Inverse Pairs Array, 484 Find Permutation.
