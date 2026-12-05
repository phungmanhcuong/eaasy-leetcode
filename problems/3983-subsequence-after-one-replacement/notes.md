## The task

You may change at most one letter of `s`. Can `s` then be a subsequence of `t` (its letters appear in `t` in order, not necessarily next to each other)?

## Background

**Match from both ends.** Greedy matching from the left tells, for each prefix `s[:i]`, the shortest start of `t` that contains it (`pre[i]`).
Greedy matching from the right tells, for each suffix `s[i:]`, the latest place in `t` where it can start (`suf[i]`).

**Changing `s[i]`.** The changed letter can be any letter, so it just needs one free spot in `t` between the two parts: the prefix before `i` must end
before the suffix after `i` starts, `pre[i] < suf[i + 1]`.

## Approaches

### 1. Match s greedily into t from the left (where each prefix of s ends) and from the right (where each suffix of s can start); replacing s[i] works when the prefix before it ends before the suffix after it starts, leaving room for one more letter

**Complexity.** O(|s| + |t|).

<!-- code: match_both_sides -->

## The general form

*"Subsequence with one allowed fault": greedy matches from both ends, then check each split point.*

- 3983 Subsequence After One Replacement.
- 3302 Find the Lexicographically Smallest Valid Sequence.

## Edge cases

- `s` longer than `t` (false).
- Already a subsequence (true).

## Related problems

- 392, 3302.
