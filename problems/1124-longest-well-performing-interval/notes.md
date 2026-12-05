## The task

A day is *tiring* if more than 8 hours were worked. An interval of days is *well-performing* if it contains
strictly more tiring days than non-tiring days. Return the length of the longest such interval.

## Background

**Recode and take prefix sums.** Score a tiring day `+1`, any other day `−1`. An interval is
well-performing iff its score sum is positive: with prefix sums `P`,

```text
interval (i, j] is well-performing   ⇔   P[j] − P[i] > 0   ⇔   P[i] < P[j]
```

So the task is: **the farthest pair `i < j` with `P[i] < P[j]`.**

**Method 1: steps of ±1 make a hash map enough.** For a fixed `j`:

- if `P[j] > 0`, the whole prefix works (`i = 0` with `P[0] = 0`);
- otherwise we need the earliest `i` with `P[i] < P[j]`. Because the prefix moves by exactly 1 per step,
  it cannot reach any value below `P[j] − 1` without first passing through `P[j] − 1`. So the earliest
  index with a smaller value is the **first occurrence of `P[j] − 1`**.

Store the first index of every prefix value: one pass.

**Method 2: the general tool (no ±1 assumption).** "Farthest `i < j` with `P[i] < P[j]`" is the
maximum-width ramp of [problem 962](../0962-maximum-width-ramp/README.md) with a strict inequality: keep
the strictly decreasing prefix minima as left candidates, scan `j` from the right and pop every candidate
that `j` satisfies.

**Contrast with 525** (contiguous array: equal numbers of 0 and 1): there the condition is `P[i] = P[j]`
and the first occurrence of the *same* value is used.

## Approaches

### 1. Score +1 / -1 per day; the longest interval ending today starts right after the first day whose prefix score is one lower

**Complexity.** O(n) time, O(n) space.

**Choose it when** asked this question.

<!-- code: first_occurrence_of_score -->

### 2. Prefix sums with a decreasing stack of left candidates, scanned from the right

**Complexity.** O(n) time, O(n) space.

**Choose it when** the steps are not restricted to ±1.

<!-- code: decreasing_stack -->

## The general form

*Longest subarray defined by a comparison of two prefix values:*

| Problem | Condition on prefixes | Tool |
|---|---|---|
| 525 Contiguous Array | `P[i] = P[j]` | first occurrence of the same value |
| 1124 Longest Well-Performing Interval | `P[i] < P[j]`, steps ±1 | first occurrence of `P[j] − 1` |
| 962 Maximum Width Ramp | `a[i] ≤ a[j]` | decreasing stack + reverse scan |
| 325 Maximum Size Subarray Sum Equals k | `P[j] − P[i] = k` | first occurrence of `P[j] − k` |

## Edge cases

- No tiring day (0).
- Every day tiring (the whole array).
- Exactly 8 hours (not tiring).
- A tie between tiring and non-tiring days (not enough).

## Related problems

- 962 Maximum Width Ramp, 525 Contiguous Array, 325.
