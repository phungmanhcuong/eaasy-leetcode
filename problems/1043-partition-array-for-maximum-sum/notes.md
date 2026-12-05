## The task

Split the array into contiguous blocks of length **at most `k`**; every element is then replaced by the
maximum of its block. Return the largest possible sum.

## Background

**Partition DP: decide the last block.** Let `best[i]` be the answer for the first `i` elements. The last
block has some length `len` in `1 … k`; it contributes `len · max(block)`, and what precedes it is an
independent, smaller problem:

```text
best[i] = max over len = 1 … min(k, i) of  best[i − len] + len · max(arr[i − len … i − 1])
```

**Running maximum.** Extending the block one element to the left updates its maximum in O(1); no range
query structure is needed. O(n · k) in total.

**Why greedy fails.** Making blocks as long as possible is not optimal (`[10, 1, 1, 10]`, `k = 2` is best as
`[10, 1] [1, 10]`, but a different array may prefer a short block to keep a large maximum paired
correctly); the DP weighs every cut.

**Space.** Only the last `k` values of `best` are needed: a circular buffer gives O(k).

**The partition-DP template** ("`best[i] = best over the last piece`"): 139 (word break), 91 (decode ways),
132 (palindrome partitioning II), 1105 (filling bookcase shelves), 1335 (job schedule difficulty, with a
count of pieces), 2369.

## Approaches

### 1. DP over prefixes: try every length 1..k for the last block, tracking its maximum

**Complexity.** O(n · k) time, O(n) space.

<!-- code: dp_last_block -->

## The general form

*Cut a sequence into consecutive pieces, each scored on its own: DP on the prefix, enumerate the last
piece.*

- 1043 Partition Array for Maximum Sum.
- 1105 Filling Bookcase Shelves (piece cost = tallest book).
- 139 Word Break, 91 Decode Ways.
- 1335 Minimum Difficulty of a Job Schedule (exactly d pieces).
- 2547 Minimum Cost to Split an Array.

## Edge cases

- `k = 1` (the sum itself).
- `k ≥ n` (one block: `n · max`).
- A large value between small ones.

## Related problems

- 1105, 1335, 139 Word Break.
