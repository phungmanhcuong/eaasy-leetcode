## The task

The string is built by adding letters to the front one at a time. The score of each version is the longest common
prefix of that version and the final string. Return the sum of all scores.

## Background

**The versions are the suffixes of the final string.** So we need, for every suffix, its longest common prefix with the
whole string. That is exactly the **Z-function**.

**The Z-function in O(n).** Keep the window `[l, r)` that matched furthest to the right. Inside it, the answer for `i` is
at least `min(r − i, z[i − l])`, because that part of the string repeats what we already compared. Only extend past
`r` by direct comparison, so `r` only moves forward.

## Approaches

### 1. Each score is the longest common prefix of a suffix and the whole string, which is exactly the Z-function; sum it (the full string adds n)

**Complexity.** O(n).

<!-- code: z_function -->

## The general form

*"How much does each suffix match the start?": the Z-function.*

- 2223 Sum of Scores of Built Strings.
- 28 Find the Index of the First Occurrence in a String.
- 1392 Longest Happy Prefix.

## Edge cases

- All letters the same.

## Related problems

- 28, 1392.
