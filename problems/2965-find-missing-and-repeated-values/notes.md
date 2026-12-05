## The task

An `n × n` grid holds the numbers 1 to `n²`, except that one number appears twice and one is missing. Return `[repeated, missing]`.

## Background

**Count each value.** The value counted twice is repeated, and the value counted zero times is missing.

## Approaches

### 1. Count how often each value 1..n^2 appears; the one seen twice is repeated and the one never seen is missing

**Complexity.** O(n²).

<!-- code: count_each -->

## The general form

*One duplicate and one missing value: count them (or use sums and sums of squares).*

- 2965 Find Missing and Repeated Values.
- 645 Set Mismatch.

## Edge cases

- The missing value is `n²`.

## Related problems

- 645.
