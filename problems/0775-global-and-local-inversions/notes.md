## The task

`nums` is a permutation of `0 … n − 1`. A *global inversion* is a pair `i < j` with `nums[i] > nums[j]`; a
*local inversion* is such a pair with `j = i + 1`. Decide whether the number of global inversions equals the
number of local inversions.

## Background

**Do not count: compare the sets.** Every local inversion is a global inversion. So the two counts are equal
exactly when there is **no global inversion that is not local**, i.e. no pair

```text
i + 2 ≤ j     with     nums[i] > nums[j]
```

Counting inversions costs O(n log n) (merge sort, problem 315/493); the question is only whether a forbidden
pair exists.

**Test 1: prefix maximum with a gap.** A forbidden pair ending at `j` exists iff the maximum of
`nums[0 … j − 2]` exceeds `nums[j]`. Sweep `j` while maintaining that maximum (lagging two positions behind):
O(n), O(1) memory. This works for any array, not just permutations.

**Test 2: every value is within one place of home.** For a permutation of `0 … n − 1`:

```text
no non-local inversion   ⇔   |nums[i] − i| ≤ 1 for all i
```

*Why:* if `nums[i] ≥ i + 2`, then among the `nums[i]` smaller values at least two… more precisely, the values
smaller than `nums[i]` number `nums[i] ≥ i + 2`, but only `i` positions lie before `i` and one position is
adjacent after it: some smaller value sits at a position `≥ i + 2`, a non-local inversion. Symmetrically for
`nums[i] ≤ i − 2`. Conversely, if every value is within one of its index, the permutation consists of fixed
points and swaps of neighbours, whose only inversions are local.

The structure revealed: *the valid permutations are exactly those obtained from the identity by swapping
disjoint adjacent pairs.*

## Approaches

### 1. Every value must be within 1 of its index

**Complexity.** O(n) time, O(1) space.

**Choose it when** you can justify the characterisation.

<!-- code: value_within_one_of_index -->

### 2. No element may be smaller than the maximum of everything at least two positions before it

**Complexity.** O(n) time, O(1) space.

**Choose it when** asked this question; it follows directly from the definition.

<!-- code: prefix_max_two_back -->

## The general form

See [problem 769](../0769-max-chunks-to-make-sorted/README.md): permutations compared with the identity.

*Replace counting by an existence check:*

- 775 Global and Local Inversions (does a non-local inversion exist?).
- 493 Reverse Pairs, 315 Count of Smaller Numbers After Self (when the count itself is needed: merge sort /
  Fenwick tree).
- 456 132 Pattern, 334 Increasing Triplet Subsequence (existence of a pattern via running extremes).
- 665 Non-decreasing Array.

## Edge cases

- Sorted input (0 = 0).
- Adjacent swaps only (true).
- A value displaced by two or more (false).
- Arrays of length 1 and 2 (always true).

## Related problems

- 493 Reverse Pairs, 315 Count of Smaller Numbers After Self, 769, 456 132 Pattern.
