## The task

A *special* string is one letter repeated (like `"aaa"`). Return the length of the longest special substring that appears at least 3
times (overlaps allowed), or −1.

## Background

**The string is tiny** (at most 50 letters), so count every special substring directly. For the big version, see
[problem 2982](../2982-find-longest-special-substring-that-occurs-thrice-ii/README.md).

## Approaches

### 1. The string is tiny, so count every substring made of one repeated letter; return the longest one that appears at least 3 times

**Complexity.** O(n³).

<!-- code: count_runs -->

## The general form

*Small input: count every candidate.*

- 2981 Find Longest Special Substring That Occurs Thrice I.
- 2982 Find Longest Special Substring That Occurs Thrice II.

## Edge cases

- No letter appears 3 times (−1).

## Related problems

- 2982.
