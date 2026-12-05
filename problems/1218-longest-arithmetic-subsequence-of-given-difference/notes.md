## The task

Return the length of the longest **subsequence** of `arr` that is an arithmetic sequence with the given
common `difference`.

## Background

**With the difference fixed, the predecessor's value is known.** An element `x` can only follow
`x − difference`. So the DP state does not need indices or differences, only **values**:

```text
chain[x] = longest valid subsequence seen so far that ends with the value x
on reading x:  chain[x] = chain[x − difference] + 1        (0 if absent)
```

One pass, one hash-map look-up per element: O(n).

**Why overwriting `chain[x]` is right.** A later occurrence of `x` can use every predecessor an earlier
occurrence could, and possibly more: its chain is at least as long. So the newest value is the best one.

**Order is respected automatically.** `chain[x − difference]` only reflects elements **before** the
current one.

**Compare with [problem 1027](../1027-longest-arithmetic-subsequence/README.md)**, where the difference is
free and becomes part of the state (O(n²)). Knowing the step collapses the state to "last value".

**Same trick** ("the predecessor is determined, look it up"): 128 (longest consecutive sequence), 1048
(string chain: delete a letter), 2501 (longest square streak), 873.

## Approaches

### 1. One pass with a map: the best chain ending with value x is one longer than the best chain ending with x - difference

**Complexity.** O(n) time, O(n) space.

<!-- code: chain_length_by_value -->

## The general form

See the table in [problem 1027](../1027-longest-arithmetic-subsequence/README.md): longest chains and what
the state must hold.

- 1218 Longest Arithmetic Subsequence of Given Difference (last value).
- 1027 Longest Arithmetic Subsequence (last index + difference).
- 128 Longest Consecutive Sequence (order irrelevant).
- 2501 Longest Square Streak in an Array.
- 300 Longest Increasing Subsequence.

## Edge cases

- `difference = 0` (the most frequent value).
- Negative difference.
- The predecessor value appearing only later (does not count).
- Repeated values that restart or extend chains.

## Related problems

- 1027, 128, 300.
