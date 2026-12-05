## The task

A sequence is *special* if it is some 0s, then some 1s, then some 2s (at least one of each). Count the special
subsequences of `nums`, modulo 10⁹ + 7.

## Background

**Count by stage.** Keep how many subsequences chosen so far have the form `0+`, `0+1+` and `0+1+2+`. For a new
number:

- a `0` can extend any `0+` subsequence or start a new one: `zeros = 2·zeros + 1`;
- a `1` can extend any `0+1+` subsequence, or come right after a `0+` one: `ones = 2·ones + zeros`;
- a `2` likewise: `twos = 2·twos + ones`.

("2 times" because each existing subsequence can either take the new number or not.)

## Approaches

### 1. Count subsequences that are 0+, 0+1+, and 0+1+2+ so far; a 0 doubles the first count and adds 1, a 1 doubles the second and adds the first, a 2 doubles the third and adds the second

**Complexity.** O(n) time, O(1) space.

<!-- code: three_stages -->

## The general form

*Count subsequences matching a staged pattern: one counter per stage.*

- 1955 Count Number of Special Subsequences.
- 115 Distinct Subsequences.
- 940 Distinct Subsequences II.

## Edge cases

- Missing one of the digits (0).

## Related problems

- 115, 940.
