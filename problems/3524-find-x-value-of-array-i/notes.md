## The task

Removing a prefix and a suffix (leaving at least one number) leaves a subarray. For each `x` from 0 to `k − 1`, count the subarrays whose product
leaves remainder `x` when divided by `k`.

## Background

**Only remainders matter,** and `k` is at most 5.

**Subarrays ending here.** Keep how many subarrays ending at the current index have each remainder. Adding the next number `x` multiplies all of
them by `x` (moving their counts), and `x` alone is one new subarray. Add these counts to the totals at every index.

## Approaches

### 1. Keep, for the subarrays ending at the current index, how many have each product remainder mod k; multiplying by the next number moves those counts, and the number alone adds one more

**Complexity.** O(n · k).

<!-- code: products_ending_here -->

## The general form

*Count subarrays by a remainder of their product (or sum): keep counts for the subarrays that end here.*

- 3524 Find X Value of Array I.
- 3525 Find X Value of Array II.

## Edge cases

- Numbers that are multiples of `k` (remainder 0 from then on).

## Related problems

- 3525, 974.
