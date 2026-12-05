## The task

The *variance* of a string is the largest difference between how often two letters appear in it (both letters must
appear). Return the largest variance over all substrings.

## Background

**Fix the two letters.** Say `a` should be the most common and `b` the least common. Count `a` as +1, `b` as −1 and
every other letter as 0. The variance for this pair is the best substring sum, **as long as the substring contains at
least one `b`**.

**Kadane with a "has a b" rule.** Track two best sums ending at the current position:

- `any`: the best sum of any substring ending here (restarting when it drops below 0);
- `withB`: the best sum of one that contains at least one `b`.

At an `a`, both grow by 1. At a `b`, `any` takes the −1, and since this substring now contains a `b`, `withB` becomes the
same value. Try all 26 × 25 pairs.

## Approaches

### 1. Fix the most common letter a and the least common b; count a as +1 and b as -1 and find the best substring sum that contains at least one b, with a Kadane-style scan; try every pair

**Complexity.** O(26² · n).

<!-- code: kadane_per_pair -->

## The general form

See [problem 53](../0053-maximum-subarray/README.md): Kadane's best subarray sum, with an extra state for a required item.

- 2272 Substring With Largest Variance.
- 53 Maximum Subarray.

## Edge cases

- Only one letter (0).
- The only `b` sits at the edge of the best stretch of `a`s.

## Related problems

- 53.
