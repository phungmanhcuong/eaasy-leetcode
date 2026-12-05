## The task

You may swap the letters at positions `i < j` in either string when `j − i` is even. Can the two strings become equal?

## Background

**Two separate groups.** An even distance keeps a letter on even positions or on odd positions. Within a group, swaps can put
the letters in any order. So the strings can match exactly when both have the same letters on even positions and the same
letters on odd positions.

## Approaches

### 1. Swapping two positions with an even distance never moves a letter between even and odd positions, and can sort each group freely; so count letters on even positions and on odd positions in both strings and compare

**Complexity.** O(n).

<!-- code: parity_counts -->

## The general form

See [problem 2839](../2839-check-if-strings-can-be-made-equal-with-operations-i/README.md): swaps that keep parity:
compare the two groups as multisets.

- 2840 Check if Strings Can be Made Equal With Operations II.
- 2839 Check if Strings Can be Made Equal With Operations I.

## Edge cases

- Odd length (the groups have different sizes).

## Related problems

- 2839.
