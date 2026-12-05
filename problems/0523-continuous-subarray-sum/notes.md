## The task

Decide whether an array of non-negative integers has a contiguous subarray of **length at least 2** whose sum is
a multiple of `k` (0 counts as a multiple).

## Background

**Prefix sums modulo k.** With prefix sums `P`, the subarray `(i, j]` has sum `P[j] − P[i]`. It is a multiple of
`k` exactly when

```text
P[j] ≡ P[i]   (mod k)
```

So the question becomes: **do two prefixes have the same remainder, at least two positions apart?** This is
problem 560 (subarray sum equals k) with remainders in place of sums: a hash map over what has been seen.

**Store the first occurrence.** To maximise the distance between two equal remainders, remember for each
remainder the **earliest** prefix where it appeared, and never overwrite it. When the same remainder shows up
again at a prefix at least 2 longer, the answer is yes.

**The length-2 requirement** is the whole subtlety:

- seed the map with remainder 0 at prefix length 0 (the empty prefix), so that a qualifying subarray starting
  at index 0 is found;
- do not report equal remainders at **adjacent** prefixes (that is a single element which is itself a multiple
  of `k`, or a 0): keep the old index and wait for a later match.

**Pigeonhole.** There are only `k` possible remainders. With more than `k` prefixes two must collide, and with
slightly more, two must collide at distance ≥ 2: for `n > 2k` the answer is always true. The map never holds
more than `min(n, k)` entries.

**Only remainders are stored**, so sums never overflow: reduce after every addition.

## Approaches

### 1. Remember the first index of every prefix remainder; an equal remainder at least two positions later answers yes

**Complexity.** O(n) time, O(min(n, k)) space.

**Choose it when** asked this question.

<!-- code: prefix_mod_first_index -->

### 2. Check every subarray of length at least 2

**Complexity.** O(n²): too slow for n = 10⁵ (marked slow); the reference for the tests.

<!-- code: brute_force -->

## The general form

*Subarray conditions through pairs of prefix values in a hash map:*

| Problem | Condition on the subarray | Look up |
|---|---|---|
| 560 Subarray Sum Equals K | sum = k | count of prefix = P − k |
| 523 Continuous Subarray Sum | sum ≡ 0 (mod k), length ≥ 2 | first index with the same remainder |
| 974 Subarray Sums Divisible by K | sum ≡ 0 (mod k), count them | count per remainder |
| 525 Contiguous Array | equal numbers of 0 and 1 | first index with the same balance |
| 1590 Make Sum Divisible by P | remove the shortest subarray with a given remainder | last index of the needed remainder |
| 325 Maximum Size Subarray Sum Equals k | longest with sum k | first index of prefix − k |

## Edge cases

- Fewer than two elements.
- A single element that is a multiple of `k` (not enough).
- Two consecutive zeros (sum 0, always valid).
- A qualifying subarray that starts at index 0.
- `k = 1` (any two elements).

## Related problems

- 560 Subarray Sum Equals K, 974 Subarray Sums Divisible by K, 525 Contiguous Array, 1590.
