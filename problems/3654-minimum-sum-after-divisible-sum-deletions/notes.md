## The task

You may repeatedly delete a stretch of neighbouring numbers whose sum is divisible by `k` (the rest closes up). Return the smallest possible sum of
what remains.

## Background

**Look at the kept numbers.** Between two kept numbers, everything was deleted, and each deletion removed a multiple of `k`, so that gap adds up to a
multiple of `k`. Any such gap can indeed be deleted at once.

**Prefix remainders.** A gap from `j` to `i` sums to a multiple of `k` exactly when the prefix sums at `j` and `i` have the same remainder. So
`best[i] = min(best[i − 1] + nums[i − 1], smallest best[j] with the same remainder)`. Keep that smallest value for each remainder.

## Approaches

### 1. Deleted parts between kept numbers must add up to a multiple of k; best[i] = smallest sum for the first i numbers: keep number i, or delete everything back to an earlier point with the same prefix-sum remainder; remember the best value per remainder

**Complexity.** O(n).

<!-- code: keep_or_drop_gap -->

## The general form

*Remove pieces whose sum is a multiple of k: prefix-sum remainders plus the best value per remainder.*

- 3654 Minimum Sum After Divisible Sum Deletions.
- 974 Subarray Sums Divisible by K.

## Edge cases

- The whole array can be deleted (0).

## Related problems

- 974.
