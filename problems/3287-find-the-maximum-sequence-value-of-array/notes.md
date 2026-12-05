## The task

Pick a subsequence of `2k` numbers. Its value is (OR of the first `k`) XOR (OR of the last `k`). Return the largest value.

## Background

**Small values.** Every number is below 128, so an OR of numbers is also below 128: there are only 128 possible ORs.

**Prefix and suffix tables.** For each prefix `nums[0..i]`, find which ORs `k` picks can make; do the same for each suffix. A small DP over "how
many picked so far" does this.

**Split point.** The first `k` picks come before the last `k`. For each split point, try every pair (prefix OR, suffix OR) and keep the best
XOR.

## Approaches

### 1. Values are below 128, so an OR has at most 128 values; for every prefix, list which ORs can be made with exactly k picks, and the same for every suffix; at each split point, try all pairs of a prefix OR and a suffix OR and keep the best XOR

**Complexity.** O(n · k · 128 + n · 128²).

<!-- code: prefix_suffix_ors -->

## The general form

*Two halves of a subsequence: compute what each prefix and each suffix can reach, then combine at every split.*

- 3287 Find the Maximum Sequence Value of Array.
- 2909 Minimum Sum of Mountain Triplets II.

## Edge cases

- `2k = n` (everything is picked).

## Related problems

- 2909.
