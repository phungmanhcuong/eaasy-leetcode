## The task

A binary substring satisfies the *k-constraint* if it has at most `k` zeros **or** at most `k` ones. Count those substrings.

## Background

**Shorter is always fine.** If a substring satisfies the rule, every substring inside it does too. So a sliding window works: for each right
end, move the left end until the window satisfies the rule; then every start from the left end to the right end works.

## Approaches

### 1. If a substring satisfies the rule, so does every shorter one inside it; for each end, move the start right while both counts are above k, then every start from there works

**Complexity.** O(n).

<!-- code: window_counts -->

## The general form

*Count substrings with a rule that holds for every smaller substring: a sliding window adding `right − left + 1`.*

- 3258 Count Substrings That Satisfy K-Constraint I.
- 3261 Count Substrings That Satisfy K-Constraint II.

## Edge cases

- `k` at least the length (every substring).

## Related problems

- 3261.
