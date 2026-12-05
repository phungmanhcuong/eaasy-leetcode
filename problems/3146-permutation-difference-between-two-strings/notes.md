## The task

`t` is a reordering of `s` (letters are all different). Add up, for every letter, the distance between its position in `s` and in `t`.

## Background

**Remember each letter's position in `s`,** then walk `t` and add the differences.

## Approaches

### 1. Record where each letter sits in s; add up how far it moved in t

**Complexity.** O(n).

<!-- code: position_gaps -->

## The general form

*Compare two orderings: a map from item to position.*

- 3146 Permutation Difference between Two Strings.
- 1460 Make Two Arrays Equal by Reversing Subarrays.

## Edge cases

- Same order (0).

## Related problems

- 1460.
