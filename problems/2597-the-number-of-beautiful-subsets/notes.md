## The task

A subset is *beautiful* if no two of its numbers differ by exactly `k`. Count the non-empty beautiful subsets (by position,
so equal numbers count separately).

## Background

**At most 20 numbers,** so try all subsets with backtracking: take or skip each number. A number may be taken only if no
chosen number differs from it by `k`. Counts of the chosen values make that check O(1).

(A faster method groups numbers by their remainder mod `k` and runs a house-robber DP in each group.)

## Approaches

### 1. For each number, choose to take it or skip it; take it only if x - k and x + k are not already chosen (keep counts); count the non-empty choices

**Complexity.** O(2ⁿ).

<!-- code: take_or_skip -->

## The general form

*Count subsets with a "no conflicting pair" rule: backtracking with a count of what is chosen.*

- 2597 The Number of Beautiful Subsets.
- 78 Subsets.

## Edge cases

- Duplicates (each copy counts).

## Related problems

- 78.
