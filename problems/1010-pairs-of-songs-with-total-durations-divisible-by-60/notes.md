## The task

Count the pairs of songs `i < j` whose total duration is divisible by 60.

## Background

**Only remainders matter.** `(a + b) mod 60 = 0` iff `(a mod 60) + (b mod 60)` is 0 or 60. Reduce every
duration to its remainder: 60 buckets.

**One pass, Two-Sum style.** For each song with remainder `r`, the partners are the **earlier** songs with
remainder `(60 − r) mod 60`; add their count, then record this song. Counting only earlier partners gives
each pair once.

The `mod 60` in `(60 − r) % 60` maps `r = 0` to 0, not 60.

**Bucket formula.** After counting all remainders:

```text
pairs = C(count[0], 2) + C(count[30], 2) + Σ_{r=1}^{29} count[r] · count[60 − r]
```

Buckets 0 and 30 pair **with themselves** (choose 2); the others pair across.

**The general statement.** *Count pairs with `(a + b) ≡ 0 (mod k)`: bucket by remainder and match `r` with
`k − r`.* For subarrays instead of pairs, the same idea is applied to prefix sums (974). With a hash map of
values instead of remainders it is Two Sum (1).

## Approaches

### 1. For each song add the number of earlier songs with the complementary remainder modulo 60

**Complexity.** O(n) time, O(1) space (60 counters).

**Choose it when** asked this question.

<!-- code: remainder_counts -->

### 2. Count all remainders first, then combine bucket r with bucket 60 - r (and 0 with 0, 30 with 30)

**Complexity.** O(n) time, O(1) space.

<!-- code: combine_buckets -->

## The general form

*Count pairs by a complementary key:*

- 1010 Pairs of Songs With Total Durations Divisible by 60 (remainders).
- 1 Two Sum, 1679 Max Number of K-Sum Pairs (values).
- 2364 Count Number of Bad Pairs (key `nums[i] − i`).
- 974 Subarray Sums Divisible by K (prefix remainders).
- 1497 Check If Array Pairs Are Divisible by k (perfect matching of buckets).

## Edge cases

- Remainder 0 (pairs only with remainder 0).
- Remainder 30 (pairs with itself).
- Durations above 60.
- A single song.

## Related problems

- 1 Two Sum, 974, 1497, 2364.
