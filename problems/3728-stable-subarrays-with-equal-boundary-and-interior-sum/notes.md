## The task

Count subarrays with at least 3 numbers where the first number, the last number, and the sum of the numbers in between are all equal.

## Background

**Rewrite with prefix sums.** For a subarray `l..r` with `P` the prefix sums, the sum in between is `P[r] − P[l + 1]`. The rule becomes
`capacity[l] = capacity[r]` and `P[l + 1] = P[r] − capacity[r]`.

**Count matching left ends.** Walk `r` from left to right. Each left end `l` joins a count map under the key `(capacity[l], P[l + 1])` once it is at
least two places before `r`. Then `r` looks up its own key.

## Approaches

### 1. A subarray l..r works when capacity[l] = capacity[r] = sum strictly between them; with prefix sums P, that is capacity[r] = capacity[l] and P[r] - capacity[r] = P[l + 1]; count left ends by (value, P[l + 1]) in a map, adding each l once it is at least 2 before r

**Complexity.** O(n).

<!-- code: match_left_ends -->

## The general form

*Count subarrays with a rule linking both ends: rewrite it as "key at l equals key at r" and count with a map.*

- 3728 Stable Subarrays With Equal Boundary and Interior Sum.
- 560 Subarray Sum Equals K.

## Edge cases

- Negative numbers and zeros.

## Related problems

- 560.
