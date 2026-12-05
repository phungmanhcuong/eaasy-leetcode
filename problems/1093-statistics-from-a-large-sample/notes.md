## The task

A sample of integers in `[0, 255]` is given as a histogram: `count[v]` is the number of times `v` occurs (up
to 10⁹ samples in total). Return `[minimum, maximum, mean, median, mode]`.

## Background

**Never expand the histogram.** With up to 10⁹ samples the data cannot be listed; every statistic is
computed from the 256 counts.

| Statistic | From the counts |
|---|---|
| minimum / maximum | first / last value with a non-zero count |
| mean | `Σ v · count[v] / Σ count[v]` |
| mode | value with the largest count |
| median | the middle rank(s) located by cumulative counts |

**Median by ranks.** With `n` samples in sorted order (1-based ranks), the median is the average of the
samples at ranks `⌊(n + 1) / 2⌋` and `⌊(n + 2) / 2⌋`: the same rank twice when `n` is odd, the two middle
ranks when `n` is even. Scan the values with a running total; the first value whose cumulative count reaches
a rank is the sample at that rank. The two middle samples may fall in different buckets, possibly far apart
in value.

**Numeric care.** The sum `Σ v · count[v]` can reach `255 · 10⁹`: beyond 32 bits; use a 64-bit integer or a
double. The total count also needs 64 bits in general.

**The idea of finding an order statistic from a histogram** is counting sort's selection step; it is how
percentiles are read off bucketed metrics, and it drives 295-style medians when values come from a small
range, 1870-style percentile searches, and radix-based selection.

## Approaches

### 1. Minimum, maximum, mean and mode in one pass over the counts; the median from the two middle ranks by cumulative count

**Complexity.** O(256) time, O(1) space.

<!-- code: one_pass_over_counts -->

## The general form

*Order statistics and aggregates of data given as counts per value:*

- 1093 Statistics from a Large Sample.
- 295 Find Median from Data Stream (follow-up with bounded values: a count array).
- 1051 Height Checker, 75 Sort Colors (counting sort).
- 347 Top K Frequent Elements (bucket by frequency).
- 2248-style histogram intersections.

## Edge cases

- A single sample.
- An even number of samples whose two middle samples have different values.
- Both middle samples in the same bucket.
- Counts near 10⁹ (overflow of the sum).

## Related problems

- 295 Find Median from Data Stream, 75, 347.
