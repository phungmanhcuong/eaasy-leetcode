## The task

Same as [problem 3006](../3006-find-beautiful-indices-in-the-given-array-i/README.md), but `s`, `a` and `b` can be up to 5 · 10⁵ long.

## Background

**Find the starts fast.** A plain search can be slow when the pattern is long. KMP finds every start of a pattern in O(n + m), even
when the matches overlap.

**Then the same two pointers** as in problem 3006.

## Approaches

### 1. Same as 3006, but find the starts of a and b with KMP so long strings stay fast; then walk both sorted lists with two pointers

**Complexity.** O(n + |a| + |b|).

<!-- code: kmp_pointers -->

## The general form

*All occurrences of a long pattern: KMP (or the Z-function).*

- 3008 Find Beautiful Indices in the Given Array II.
- 28 Find the Index of the First Occurrence in a String.

## Edge cases

- Overlapping matches.

## Related problems

- 3006, 28.
