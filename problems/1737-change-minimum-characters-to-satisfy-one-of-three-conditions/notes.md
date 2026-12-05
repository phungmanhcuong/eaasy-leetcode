## The task

In one operation you change any letter of `a` or `b` to any other letter. Return the fewest operations so that
**one** of these holds:

1. every letter of `a` is strictly smaller than every letter of `b`;
2. every letter of `b` is strictly smaller than every letter of `a`;
3. both strings consist of one and the same letter.

## Background

**Only the letter counts matter.**

**Conditions 1 and 2: try every cut point.** Condition 1 means there is a letter `x` (from `a` to `y`) such that
`a` only uses letters `≤ x` and `b` only uses letters `> x`. The changes needed are "letters of `a` above `x`"
plus "letters of `b` at or below `x`". Running counts over the alphabet give each cut in O(1). Condition 2 is
the same with the roles swapped.

**Condition 3:** for each letter, change everything else in both strings to it.

Take the best of all options.

## Approaches

### 1. Count letters in both strings; for each cut letter, count changes to make all of a smaller than all of b (and the reverse) with prefix counts; also try making both one letter

**Complexity.** O(m + n + 26).

<!-- code: try_every_cut -->

## The general form

*"Everything here below everything there": try each cut point with prefix counts.*

- 1737 Change Minimum Characters to Satisfy One of Three Conditions.
- 1653 Minimum Deletions to Make String Balanced.

## Edge cases

- Already separated (0).
- The cut can never be after `z` (nothing is above `z`).

## Related problems

- 1653.
