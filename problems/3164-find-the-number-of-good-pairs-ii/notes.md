## The task

Same as [problem 3162](../3162-find-the-number-of-good-pairs-i/README.md), but with up to 10⁵ numbers: count the pairs where `nums1[i]` is
divisible by `nums2[j] · k`.

## Background

**Divide by `k` first.** `nums1[i]` must be a multiple of `k`; after dividing by `k`, the question is "is it a multiple of `nums2[j]`?"

**Count multiples instead of checking pairs.** Count each value of `nums1[i] / k`. For each distinct `d` in `nums2`, add the counts at
`d, 2d, 3d, …`. Over all `d` this is about `V · (1 + 1/2 + 1/3 + …)`, which is `V log V`.

## Approaches

### 1. Only nums1 values divisible by k matter; divide them by k and count each value; for each distinct d in nums2, add up the counts of d, 2d, 3d, ... (harmonic sum keeps it fast)

**Complexity.** O(n + m + V log V).

<!-- code: multiples_count -->

## The general form

*"How many are divisible by d?" for many d: count values, then walk the multiples of each d.*

- 3164 Find the Number of Good Pairs II.
- 3162 Find the Number of Good Pairs I.

## Edge cases

- No value of `nums1` divisible by `k` (0).

## Related problems

- 3162.
