## The task

Call a number *good* if `nums[i] % modulo == k`. A subarray is *interesting* if the number of good numbers in it, taken
modulo `modulo`, equals `k`. Count the interesting subarrays.

## Background

**Prefix counts.** Let `p` be the number of good numbers seen so far. A subarray between two prefixes has `p_right − p_left`
good numbers. It is interesting when

```text
(p_right - p_left) % modulo == k,   that is   p_left % modulo == (p_right - k) % modulo
```

**Count as you go.** Keep how many earlier prefixes have each remainder. For each new right end, add the count of the
remainder we need. This is the same trick as counting subarrays with a given sum.

## Approaches

### 1. Let p be how many numbers so far have nums[i] % modulo == k; a subarray is interesting when (p_right - p_left) % modulo == k; count earlier prefixes by p % modulo and look up the one we need

**Complexity.** O(n).

<!-- code: prefix_remainders -->

## The general form

*Count subarrays with a condition on a sum modulo m: prefix sums plus a map of remainders.*

- 2845 Count of Interesting Subarrays.
- 974 Subarray Sums Divisible by K.

## Edge cases

- `modulo = 1` (every subarray works).

## Related problems

- 974.
