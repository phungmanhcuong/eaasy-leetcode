## The task

For any `x` from `arr1` and `y` from `arr2`, look at the longest common prefix of their digits. Return the longest such prefix length.

## Background

**Prefixes of a number** come from cutting digits off the end (`1234 → 123 → 12 → 1`). Put every prefix of every `arr1` number in a set.
Then, for each `y`, cut digits off until it is in the set: that is its longest shared prefix.

## Approaches

### 1. Put every prefix of every number in arr1 into a set (cut digits off the end); for each number in arr2, cut digits off until it is in the set

**Complexity.** O((n + m) · d) for `d` digits.

<!-- code: prefix_set -->

## The general form

*Longest common prefix across two groups: store all prefixes of one group (a set or a trie).*

- 3043 Find the Length of the Longest Common Prefix.
- 14 Longest Common Prefix.

## Edge cases

- No shared first digit (0).

## Related problems

- 14.
