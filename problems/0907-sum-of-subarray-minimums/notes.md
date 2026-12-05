## The task

Return the sum of `min(b)` over **all contiguous subarrays** `b` of the array, modulo 10⁹ + 7.

## Background

**Contribution of each element.** Instead of visiting O(n²) subarrays, ask for each `arr[i]`: *in how many
subarrays is it the minimum?* Let

```text
L = index of the previous element  <  arr[i]       (−1 if none)
R = index of the next element     ≤  arr[i]        (n if none)
```

A subarray `[l, r]` has its minimum at `i` exactly when `L < l ≤ i ≤ r < R`:

```text
count = (i − L) · (R − i)            answer = Σ arr[i] · (i − L) · (R − i)
```

**Duplicates: strict on one side, non-strict on the other.** With equal values, a subarray containing several
copies of its minimum must be attributed to exactly **one** of them. Using `<` on the left and `≤` on the
right assigns it to the **leftmost** copy: no double counting, no omission. (Strict on both sides would count
such subarrays several times; non-strict on both would drop them.) This asymmetry is the classic pitfall.

**Both boundaries in one stack pass.** Keep a stack of indices with increasing values. When `arr[i]` arrives,
every index popped because its value is `≥ arr[i]` has found its `R = i`; the index left on top is `L` for
`i`.

**Alternative: DP by right end.** Let `ending[i]` be the sum of minimums over subarrays ending at `i`. With
`p` the previous strictly smaller index: subarrays starting after `p` have minimum `arr[i]`
(`(i − p)` of them); those starting at or before `p` have the same minimum as the corresponding subarray
ending at `p`:

```text
ending[i] = arr[i] · (i − p) + ending[p]
```

**The pattern** "sum over subarrays of an extreme = Σ value × (left span) × (right span)" also gives 2104
(subarray ranges: maxima minus minima), 84 (largest rectangle: `height × width`), 1856, 828.

## Approaches

### 1. For each element count the subarrays in which it is the minimum: (distance to the previous smaller) * (distance to the next smaller-or-equal)

**Complexity.** O(n) time, O(n) space.

**Choose it when** asked this question.

<!-- code: contribution_with_boundaries -->

### 2. DP over right ends: sum of minimums of subarrays ending at i, built from the previous smaller element

**Complexity.** O(n) time, O(n) space.

**Choose it when** a recurrence is easier to defend than the counting formula.

<!-- code: stack_dp_by_right_end -->

## The general form

See the table in [problem 828](../0828-count-unique-characters-of-all-substrings-of-a-given-string/README.md).

- 907 Sum of Subarray Minimums.
- 2104 Sum of Subarray Ranges (the same for maxima and minima).
- 84 Largest Rectangle in Histogram, 1856 Maximum Subarray Min-Product.
- 2281 Sum of Total Strength of Wizards (with prefix sums of prefix sums).
- 891 Sum of Subsequence Widths (subsequences: sorting instead of a stack).

## Edge cases

- Equal elements (the strict / non-strict asymmetry).
- Increasing and decreasing arrays (one boundary is always the array's end).
- A single element.
- Large sums (the modulus; 64-bit intermediates).

## Related problems

- 2104 Sum of Subarray Ranges, 84, 1856, 739 Daily Temperatures.
