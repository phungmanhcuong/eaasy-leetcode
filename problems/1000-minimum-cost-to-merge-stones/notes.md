## The task

`n` piles of stones stand in a row. One move merges **exactly `k` consecutive piles** into one, at a cost
equal to their total. Return the minimum total cost to end with a single pile, or −1 if impossible.

## Background

**Feasibility.** Every move reduces the number of piles by `k − 1`. Going from `n` piles to 1 requires

```text
(n − 1) mod (k − 1) == 0
```

**Why greedy fails.** "Always merge the cheapest k neighbours" is wrong even for `k = 2` on a line (it is the
Huffman idea, valid only when *any* piles may be merged). Consecutiveness makes this an **interval DP**: the
last merge combines `k` piles, each produced from a contiguous block.

**Version with an explicit pile count** (easier to derive). Let `f(i, j, p)` be the minimum cost to turn
`stones[i..j]` into exactly `p` piles:

```text
f(i, i, 1) = 0
f(i, j, 1) = f(i, j, k) + sum(i..j)                                   the final merge of this block
f(i, j, p) = min over mid of  f(i, mid, 1) + f(mid + 1, j, p − 1)     the first pile comes from [i..mid]
```

Fixing "the first pile" avoids counting the same partition several times and keeps the transitions linear.

**Compact version.** The number of piles a block can be reduced to is determined by its length:
`(len − 1) mod (k − 1) + 1`. So store only `cost[i][j]` = cheapest reduction to that minimal number:

```text
cost[i][j] = min over mid = i, i + (k−1), i + 2(k−1), …  of  cost[i][mid] + cost[mid+1][j]
             (+ sum(i..j) if (len − 1) mod (k − 1) == 0: the block collapses to one pile)
```

The step `k − 1` for `mid` makes the left part a block that collapses to **one** pile.

**Prefix sums** give each block total in O(1).

**Interval DP family** ("the last operation splits the interval"): 312 (burst balloons), 1039 (polygon
triangulation), 1547 (minimum cost to cut a stick), 87, 664 (strange printer), matrix-chain multiplication.

## Approaches

### 1. Interval DP: cost to reduce stones[i..j] to as few piles as possible, splitting only where the left part collapses to one pile

**Complexity.** O(n³ / k) time, O(n²) space.

**Choose it when** asked this question.

<!-- code: interval_dp_compact -->

### 2. Interval DP with an explicit third dimension: cost to make exactly p piles out of stones[i..j]

**Complexity.** O(n³ · k) time, O(n² · k) space.

**Choose it when** deriving the recurrence step by step.

<!-- code: interval_dp_with_pile_count -->

## The general form

*Interval DP: `best[i][j]` from a split point, the last operation acting on the whole interval.*

| Problem | Last operation |
|---|---|
| 1000 Minimum Cost to Merge Stones | merge the final k piles (cost = interval sum) |
| 312 Burst Balloons | the last balloon burst in the interval |
| 1039 Minimum Score Triangulation of Polygon | the triangle on the base edge |
| 1547 Minimum Cost to Cut a Stick | the first cut of the segment |
| 664 Strange Printer | the stroke that prints the first character |

## Edge cases

- `n = 1` (0).
- `(n − 1)` not divisible by `(k − 1)` (−1).
- `n = k` (one merge).
- `k = 2` (the classic stone-merging problem).

## Related problems

- 312 Burst Balloons, 1547 Minimum Cost to Cut a Stick, 1039, 664.
