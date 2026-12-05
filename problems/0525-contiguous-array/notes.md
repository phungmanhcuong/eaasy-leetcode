## The task

Return the length of the longest contiguous subarray of a binary array that contains **equally many 0s and
1s**.

## Background

**Turn "equal counts" into "sum zero".** Count each 1 as `+1` and each 0 as `−1`. A subarray has as many ones as
zeros exactly when its transformed sum is **0**. The problem becomes: *longest subarray with sum 0*.

**Sum zero means two equal prefix sums.** With `B[i]` the running balance after `i` elements, the subarray
`(i, j]` sums to `B[j] − B[i]`, which is 0 exactly when `B[i] = B[j]`. So the longest balanced subarray is the
**largest distance between two equal balances**.

**First occurrence in a hash map.** Scan once, storing for each balance the **earliest** prefix where it
occurred (never overwrite: the earliest gives the longest span). When the current balance has been seen before,
the candidate length is the distance to that first occurrence. Seed the map with balance 0 at the empty prefix,
so that balanced subarrays starting at index 0 are found.

**Why a sliding window does not work.** A window needs a monotone rule ("too many → shrink"). Here a window with
an excess of ones may become balanced by growing *or* by shrinking; there is no rule for moving the left edge.
Prefix values plus a hash map are the tool whenever the condition is an **exact balance** rather than a bound.

**The trick of re-weighting** (0 → −1) generalises: for "twice as many a's as b's" weight a as +1 and b as −2;
for "equal numbers of three symbols" use pairs of differences as the key (problems 1124, 2489, 1542 use variants
of this).

## Approaches

### 1. Running balance (+1 for 1, -1 for 0); the same balance twice bounds a balanced subarray

**Complexity.** O(n) time, O(n) space.

**Choose it when** asked this question.

<!-- code: balance_first_index -->

### 2. Check every subarray

**Complexity.** O(n²): too slow for n = 10⁵ (marked slow); the reference for the tests.

<!-- code: brute_force -->

## The general form

See the prefix/hash-map table in [problem 523](../0523-continuous-subarray-sum/README.md). *Longest subarray
with an exact balance: first occurrence of each prefix state.*

- 525 Contiguous Array (balance of ones and zeros).
- 325 Maximum Size Subarray Sum Equals k (prefix − k).
- 1124 Longest Well-Performing Interval (balance > 0: first occurrence of balance − 1).
- 1371 Find the Longest Substring Containing Vowels in Even Counts (state = parity mask).
- 2489 Number of Substrings With Fixed Ratio (state = a weighted difference).

## Edge cases

- Only zeros or only ones (0).
- The whole array balanced.
- The longest balanced subarray starting at index 0 (needs the seeded entry).
- A single element.

## Related problems

- 523 Continuous Subarray Sum, 560 Subarray Sum Equals K, 325, 1124 Longest Well-Performing Interval.
