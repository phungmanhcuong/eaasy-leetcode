## The task

Split a string of digits into exactly `k` parts, each at least `minLength` long, each starting with a prime digit (2, 3,
5, 7) and ending with a non-prime digit. Count the ways, modulo 10⁹ + 7.

## Background

**Where can a cut go?** Only between a non-prime digit and a prime digit. The whole string must start with a prime and
end with a non-prime.

**DP over cuts.** `ways[j][i]` = the ways to cut `s[:i]` into `j` good parts, with the last cut right before `i`. It is the
sum of `ways[j − 1][p]` over earlier cut points `p` with `i − p ≥ minLength`.

**Running sums.** As `i` grows, the allowed `p` values only grow, so keep a running sum and add `ways[j − 1][i − minLength]`
when that point becomes allowed. Each layer is then O(n).

## Approaches

### 1. A cut can only go between a non-prime digit and a prime digit; ways[j][i] = ways to cut s[:i] into j valid parts ending at cut i; it is the sum of ways[j - 1][p] over cut points p at least minLength earlier, kept as a running sum

**Complexity.** O(k · n).

<!-- code: cut_point_dp -->

## The general form

*Count splits into k parts with rules on the cuts: DP over (parts, cut), with a running sum over allowed earlier cuts.*

- 2478 Number of Beautiful Partitions.
- 1278 Palindrome Partitioning III.

## Edge cases

- The string starts with a non-prime (0).

## Related problems

- 1278.
