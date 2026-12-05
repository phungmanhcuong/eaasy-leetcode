## The task

`p` is a subsequence of `s`. Remove the characters at `removable[0], removable[1], …` in that order. What is the
largest `k` such that after removing the first `k` of them, `p` is still a subsequence?

## Background

**Removing more can only hurt**, so if `k` removals work, fewer also work. Binary search for the largest `k`.

**Checking one `k`:** mark the removed positions, then walk `s` with a pointer into `p` (the usual subsequence
check from [problem 392](../0392-is-subsequence/README.md)).

## Approaches

### 1. Binary search how many removals k to apply; check with two pointers whether p is still a subsequence of s after removing the first k listed positions

**Complexity.** O(n log n).

<!-- code: search_k -->

## The general form

See [problem 1011](../1011-capacity-to-ship-packages-within-d-days/README.md): binary search on the answer with a
yes/no check.

- 1898 Maximum Number of Removable Characters.
- 392 Is Subsequence.

## Edge cases

- Even one removal breaks it (0).

## Related problems

- 392.
