## The task

`nums` is sorted. Count the **different** subarrays (by their values, not their positions) whose sum is divisible by `k`.

## Background

**First count every subarray.** Prefix sums with the same remainder mod `k` mark a subarray with sum divisible by `k`.

**Where can repeats come from?** In a sorted array, a subarray that uses two or more different values is pinned in place (its first value must be the
end of that value's run). So repeats only happen for subarrays inside one run of equal numbers: a run of length `L` contains `L − t + 1` copies of the
length-`t` block. Keep one of each, and subtract the rest whenever `t · value` is divisible by `k`.

## Approaches

### 1. Count all subarrays with sum divisible by k using prefix remainders; in a sorted array, equal subarrays can only sit inside one run of equal numbers, so for each run subtract the extra copies of each length whose sum is divisible by k

**Complexity.** O(n).

<!-- code: count_then_remove_copies -->

## The general form

*Count distinct subarrays with a sum rule: count all, then remove the copies (which, in a sorted array, only live inside runs).*

- 3729 Count Distinct Subarrays Divisible by K in Sorted Array.
- 974 Subarray Sums Divisible by K.

## Edge cases

- One long run of equal numbers.

## Related problems

- 974.
