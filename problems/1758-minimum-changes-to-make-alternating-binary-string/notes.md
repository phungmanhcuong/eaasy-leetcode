## The task

Change as few characters as possible so that no two neighbours in the binary string are equal.

## Background

**There are only two alternating strings:** `0101…` and `1010…`. Count the positions where `s` differs from
`0101…`; it differs from `1010…` in exactly all the other positions. Take the smaller count.

## Approaches

### 1. Count positions that differ from 0101...; the other pattern 1010... needs exactly the rest; take the smaller

**Complexity.** O(n) time, O(1) space.

<!-- code: count_mismatches -->

## The general form

*Only a few possible targets: count the changes for each.*

- 1758 Minimum Changes To Make Alternating Binary String.
- 1888 Minimum Number of Flips to Make the Binary String Alternating.

## Edge cases

- Already alternating (0).

## Related problems

- 1888.
