## The task

Count the permutations of `1 … n` that have **exactly `k` inversions** (pairs `i < j` with
`nums[i] > nums[j]`), modulo 10⁹ + 7.

## Background

**Build permutations by inserting the largest element.** Take any permutation of `1 … n − 1` and insert `n`
somewhere. `n` is larger than everything, so it forms an inversion with exactly the elements placed **after**
it:

```text
insert at the end:                0 new inversions
insert one place before the end:  1 new inversion
…
insert at the front:              n − 1 new inversions
```

Each permutation of size `n` arises exactly once this way, and the insertion adds any number of inversions from
0 to `n − 1`, independently of what the smaller permutation looked like. Hence

```text
f(n, k) = f(n−1, k) + f(n−1, k−1) + … + f(n−1, k−(n−1))          (terms with a negative index are 0)
```

**The sum is a window over the previous row.** Computing each entry by an explicit loop costs O(n·k·min(n, k)).
Consecutive entries share almost all their terms:

```text
window(j) = window(j−1) + f(n−1, j) − f(n−1, j−n)
```

so one running sum yields the whole row in O(k): **O(n·k) in total**. (Equivalently: prefix sums of the previous
row.) Replacing a repeated range sum inside a DP by a sliding window or prefix sums is a standard optimisation
(problems 1155, 1420, 2466 and many counting DPs).

**Modulo and negative values.** Keep the window as an exact integer (64-bit in Java: at most `n` terms below
10⁹ + 7) and reduce when storing; subtracting already-reduced values would require adding the modulus back.

**Facts worth knowing.** A permutation of size `n` has at most `n(n − 1)/2` inversions; the counts for fixed `n`
are the coefficients of `(1)(1 + x)(1 + x + x²)…(1 + x + … + xⁿ⁻¹)` (the Mahonian numbers), which is exactly
what the recurrence multiplies out.

## Approaches

### 1. DP over n with a sliding window sum over the previous row

**Complexity.** O(n·k) time, O(k) space.

**Choose it when** asked this question.

<!-- code: dp_window_sum -->

### 2. The same recurrence, summing the window explicitly

**Complexity.** O(n·k·min(n, k)): too slow at the limits (marked slow); the recurrence as derived.

<!-- code: dp_direct_sum -->

## The general form

*Counting DPs whose transition is a sum over a contiguous range of the previous row:* keep a running window or
prefix sums.

- 629 K Inverse Pairs Array (insert the largest element: 0 … n − 1 new inversions).
- 1155 Number of Dice Rolls With Target Sum (each die adds 1 … f).
- 1420 Build Array Where You Can Find The Maximum Exactly K Comparisons.
- 2463 / 1977-style DPs with range transitions.
- 903 Valid Permutations for DI Sequence (prefix sums over "rank of the last element").

## Edge cases

- `k = 0` (only the sorted permutation).
- `k` larger than `n(n − 1)/2` (0).
- `n = 1`.
- The largest inputs (the modulus; the window must not go negative).

## Related problems

- 315 Count of Smaller Numbers After Self, 493 Reverse Pairs, 1155, 903 Valid Permutations for DI Sequence.
