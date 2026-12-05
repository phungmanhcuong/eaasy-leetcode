## The task

For every longest stretch of positions where the two strings differ at every position, return the two substrings. List them from left to right.

## Background

**Find the runs.** Walk through both strings; a run of differing positions starts at the first difference and ends at the next equal position (or the
end).

## Approaches

### 1. Walk through both strings; every maximal run of positions where the letters differ becomes one pair of substrings

**Complexity.** O(n).

<!-- code: collect_runs -->

## The general form

*Maximal runs with a property: one pass, opening and closing runs.*

- 4106 Find Mismatched Segments Between Two Strings.
- 228 Summary Ranges.

## Edge cases

- Equal strings (empty list).

## Related problems

- 228.
