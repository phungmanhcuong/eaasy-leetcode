## The task

`arr` is a permutation of `0 … n − 1`. Split it into the maximum number of contiguous chunks such that sorting
each chunk and concatenating gives the sorted array.

## Background

The general problem is [768](../0768-max-chunks-to-make-sorted-ii/README.md); here the values are exactly
`0 … n − 1`, so the sorted array is known: position `i` must hold `i`.

**A cut after index `i` is valid iff the first `i + 1` elements are exactly `{0, 1, …, i}`.** Then sorting the
prefix puts each of them in place, and nothing has to cross the cut.

**Test 1: the prefix maximum.** The first `i + 1` elements are `i + 1` distinct non-negative integers. They are
`{0 … i}` exactly when their maximum is `i` (if the maximum is `i`, all `i + 1` distinct values lie in
`0 … i` and must fill it; if it is larger, some value ≤ `i` is missing). So count the indices where

```text
max(arr[0 … i]) == i
```

**Test 2: the prefix sum.** Distinct non-negative integers with sum `0 + 1 + … + i` … is that enough? For a
prefix of a **permutation** of `0 … n − 1` yes: `i + 1` distinct values have sum at least `0 + … + i`, with
equality only for `{0 … i}`.

Both tests are single passes with O(1) memory: the benefit of knowing the value set. For arbitrary values
(768) the corresponding test compares the prefix maximum with the suffix minimum.

**Reasoning pattern:** when the input is a permutation of `0 … n − 1`, compare each value with its index
(442, 448, 41, 765, 775).

## Approaches

### 1. A chunk can end at i exactly when the largest value seen so far is i

**Complexity.** O(n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: prefix_max_equals_index -->

### 2. A chunk can end at i when the prefix sum equals 0 + 1 + ... + i

**Complexity.** O(n) time, O(1) space.

<!-- code: prefix_sum_matches -->

## The general form

See [problem 768](../0768-max-chunks-to-make-sorted-ii/README.md).

*Permutations of 0 … n − 1: compare values with indices.*

- 769 Max Chunks To Make Sorted (prefix max = index).
- 775 Global and Local Inversions (every value within 1 of its index).
- 268 Missing Number, 448, 442 (index as hash).
- 565 Array Nesting (cycles of the permutation).
- 2471, 765 (minimum swaps from cycles).

## Edge cases

- Sorted input (n chunks).
- The largest value first, or the smallest value last (1 chunk).
- A single element.

## Related problems

- 768 Max Chunks To Make Sorted II, 775 Global and Local Inversions, 565 Array Nesting.
