## The task

`m` students and `m` mentors answered the same yes/no survey. Pair each student with one mentor; a pair scores the
number of answers they share. Maximise the total.

## Background

**At most 8 people per side**, so a bitmask of used mentors has at most 256 values. Match the students in order:
the number of used mentors tells which student is next (the same shape as
[problem 1879](../1879-minimum-xor-sum-of-two-arrays/README.md)).

## Approaches

### 1. Give students to mentors in order; dp[used mentors] = best total score so far; the next student is popcount(used)

**Complexity.** O(2ᵐ · m) after O(m² · n) to precompute the pair scores.

<!-- code: mask_assign -->

## The general form

See [problem 1879](../1879-minimum-xor-sum-of-two-arrays/README.md): best one-to-one matching of small groups.

- 1947 Maximum Compatibility Score Sum.
- 1879 Minimum XOR Sum of Two Arrays.

## Edge cases

- Nobody shares any answer (0).

## Related problems

- 1879.
