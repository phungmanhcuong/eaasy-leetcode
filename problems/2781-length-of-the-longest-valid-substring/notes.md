## The task

A substring is valid if none of its substrings is in `forbidden`. Return the length of the longest valid substring.

## Background

**Sliding window.** Move the right end one letter at a time. A new forbidden piece can only be one that **ends** at the
right end. Forbidden words have at most 10 letters, so check the up to 10 endings. Checking from the shortest ending up finds
the forbidden piece that starts furthest right; the left end must move just past its start.

## Approaches

### 1. Forbidden words have at most 10 letters; for each right end, check the substrings ending there of length 1 to 10, and move the left end past any forbidden one

**Complexity.** O(n · 10²) with substring hashing.

<!-- code: check_short_endings -->

## The general form

*Longest window avoiding short patterns: check only the endings at the right end.*

- 2781 Length of the Longest Valid Substring.
- 3. Longest Substring Without Repeating Characters.

## Edge cases

- Every letter is forbidden (0).

## Related problems

- 3.
