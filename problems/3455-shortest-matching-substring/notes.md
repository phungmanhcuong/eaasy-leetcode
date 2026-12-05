## The task

The pattern `p` has exactly two `*`s; each matches any run of letters (also none). Return the length of the shortest substring of `s` that
matches `p`, or −1.

## Background

**Three fixed parts.** Split `p` at the stars into `A`, `B` and `C`. A match is `A`, then later `B`, then later `C`, without overlapping.

**Find every place each part occurs.** KMP lists all start indexes of a part in O(n + m). An empty part occurs at every index.

**Fix where `B` is.** For each place of `B`, the shortest match uses the latest `A` that ends before `B` starts and the earliest `C` that starts
after `B` ends. Binary search finds both.

## Approaches

### 1. Split the pattern at the two stars into A, B, C; find every place each part occurs with KMP; for each place of B, take the latest A that ends before it and the earliest C that starts after it

**Complexity.** O((n + m) log n).

<!-- code: three_parts -->

## The general form

*Patterns with wildcards between fixed pieces: find all occurrences of each piece, then fix the middle one and pick the closest neighbours.*

- 3455 Shortest Matching Substring.
- 3407 Substring Matching Pattern.

## Edge cases

- Empty parts (the pattern `**` matches the empty string: 0).

## Related problems

- 3407, 28.
