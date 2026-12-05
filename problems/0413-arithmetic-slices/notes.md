## The task

An *arithmetic slice* is a contiguous subarray of at least three elements in which the difference between
consecutive elements is constant. Count the arithmetic slices of an array.

## Background

**Count by where the subarray ends.** Let `e[i]` be the number of arithmetic slices that **end at index `i`**.
The total is the sum of all `e[i]`, and `e` has a one-line recurrence:

- if the last three elements are arithmetic (`nums[i] − nums[i−1] == nums[i−1] − nums[i−2]`), then **every**
  slice ending at `i − 1` can be extended by `nums[i]`, and there is one new slice of length exactly 3:
  `e[i] = e[i−1] + 1`;
- otherwise no slice ends at `i`: `e[i] = 0`.

One variable suffices.

**The same count from run lengths.** A maximal arithmetic run of length `L` contains
`(L − 1)(L − 2) / 2` slices (choose a start and an end at least two apart); summing `1 + 2 + … + (L − 2)` is
exactly what the recurrence does as the run grows.

**The technique.** "Count the subarrays with property P" becomes easy whenever the number of valid subarrays
ending at `i` follows from the number ending at `i − 1`. The same shape counts strictly increasing subarrays
(2393), subarrays of zeros (2348), homogenous substrings (1759) and, with a window instead of a run, subarrays
with a bounded product (713).

Contiguity is essential: counting arithmetic **subsequences** (problem 446) is a much harder DP over pairs.

## Approaches

### 1. Number of arithmetic slices ending at each index: extend the run or reset

**Complexity.** O(n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: count_ending_here -->

### 2. Extend from every start while the difference stays the same

**Complexity.** O(n²) in the worst case (one long run); fine for n ≤ 5000.

**Choose it when** a direct translation of the definition is wanted first.

<!-- code: brute_force -->

## The general form

*Count contiguous subarrays with a property that survives extension:* `count += (valid subarrays ending here)`.

- 413 Arithmetic Slices (constant difference, length ≥ 3).
- 2348 Number of Zero-Filled Subarrays, 1759 Count Number of Homogenous Substrings (runs of equal values).
- 2393 Count Strictly Increasing Subarrays, 1513 Number of Substrings With Only 1s.
- 713 Subarray Product Less Than K, 2302 (a sliding window gives "valid subarrays ending here").
- 446 Arithmetic Slices II - Subsequence (not contiguous: DP keyed by the difference).

## Edge cases

- Fewer than three elements.
- A constant array (difference 0).
- Two runs that meet in a shared element.

## Related problems

- 446 Arithmetic Slices II - Subsequence, 1502 Can Make Arithmetic Progression From Sequence, 2348, 713.
