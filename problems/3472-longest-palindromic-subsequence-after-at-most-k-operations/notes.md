## The task

One operation changes a letter to the next or the previous letter of the alphabet (`z` goes to `a` and back). With at most `k` operations, return
the longest palindromic subsequence you can get.

## Background

**Classic interval DP, plus a budget.** `best[i][j][c]` is the longest palindromic subsequence inside `s[i..j]` using at most `c` operations:

- drop the left end or the right end; or
- use both ends as a matching pair. Making them equal costs the shorter way round the alphabet: `min(d, 26 − d)` for a letter distance `d`.

Only rows `i` and `i + 1` are needed at a time, so memory stays O(n · k).

## Approaches

### 1. Longest palindromic subsequence DP with an extra budget: best[i][j][c] = longest one inside s[i..j] using at most c operations; matching the two ends costs the shorter way round the alphabet between their letters

**Complexity.** O(n² · k).

<!-- code: lps_with_budget -->

## The general form

*Interval DP with a resource: add the remaining budget to the state.*

- 3472 Longest Palindromic Subsequence After at Most K Operations.
- 516 Longest Palindromic Subsequence.

## Edge cases

- `k = 0` (the plain problem).
- Letters far apart through `z` to `a`.

## Related problems

- 516.
