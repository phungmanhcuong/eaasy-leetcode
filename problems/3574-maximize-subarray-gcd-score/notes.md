## The task

You may double up to `k` numbers (each at most once). Then pick a subarray; its score is its length times the gcd of its numbers. Return the best
score.

## Background

**When does doubling help?** The gcd contains `2^t`, where `t` is the smallest power of 2 among the numbers. Doubling every number that has exactly
that smallest power raises `t` by 1, so the gcd doubles. Doubling anything less does not change the gcd. So: if at most `k` numbers have the
smallest power, the gcd can double.

**Try every subarray.** With `n ≤ 1500`, grow each subarray from its start, keeping the gcd, the smallest power of 2, and how many numbers have it.

## Approaches

### 1. For every subarray keep its gcd, the smallest power of 2 dividing its numbers, and how many numbers have that smallest power; doubling all of those (if there are at most k) doubles the gcd; score = length * gcd

**Complexity.** O(n² log V).

<!-- code: gcd_and_twos -->

## The general form

*Effects on a gcd: look at each prime's smallest power across the numbers.*

- 3574 Maximize Subarray GCD Score.
- 2447 Number of Subarrays With GCD Equal to K.

## Edge cases

- `k = 0`.
- All numbers odd.

## Related problems

- 2447.
