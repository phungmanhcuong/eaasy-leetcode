## The task

Cut `s` into `k` blocks of equal length and put the blocks back in any order. Can you get `t`?

## Background

**Blocks move as a whole.** So it works exactly when `s` and `t` have the same blocks, counted with repeats.

## Approaches

### 1. Cut both strings into k equal blocks; s can be rearranged into t exactly when both have the same blocks, counted with repeats

**Complexity.** O(n).

<!-- code: block_counts -->

## The general form

*"Can the pieces be reordered into X?": compare the multisets of pieces.*

- 3365 Rearrange K Substrings to Form Target String.
- 242 Valid Anagram.

## Edge cases

- `k = 1` (the strings must be equal).

## Related problems

- 242.
