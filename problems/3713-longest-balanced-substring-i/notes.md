## The task

A substring is *balanced* if every letter in it appears the same number of times. Return the length of the longest balanced substring.

## Background

**A quick test.** If the most common letter appears `top` times and there are `d` different letters, the substring is balanced exactly when
`top · d` equals its length.

**Try every substring.** With `n ≤ 1000`, grow each substring from its start, updating the counts as you go.

## Approaches

### 1. From each start, grow the substring keeping letter counts, the number of different letters and the largest count; it is balanced when largest count * different letters equals its length

**Complexity.** O(n²).

<!-- code: grow_and_check -->

## The general form

*"All counts equal": compare max count × number of kinds with the length.*

- 3713 Longest Balanced Substring I.
- 3714 Longest Balanced Substring II.

## Edge cases

- A single repeated letter.

## Related problems

- 3714.
