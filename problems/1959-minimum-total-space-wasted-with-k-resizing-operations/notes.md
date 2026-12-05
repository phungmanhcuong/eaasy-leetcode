## The task

`nums[t]` is how much space is needed at time `t`. A dynamic array has a size that must be at least `nums[t]` at
every time. You may change its size at most `k` times (the starting size is free). Minimise the total wasted space
(size − needed, summed over all times).

## Background

**`k` resizes split time into at most `k + 1` blocks.** Inside a block the size stays the same, and the best size
is the block's largest need. So a block's waste is `max · length − sum`.

**Split DP.** `best[i][b]` = the least waste for the first `i` times using `b` blocks; try every start of the last
block:

```text
best[i][b] = min over start of best[start][b − 1] + waste(start … i − 1)
```

With `n ≤ 200` this is at most 200 · 200 · 200 steps. Precompute every block's waste.

**Related "split into k groups" DPs:** 410, 1478, 1335.

## Approaches

### 1. k resizes split the timeline into k + 1 blocks; a block costs max * length - sum; dp over (end of the block, blocks used)

**Complexity.** O(n² · k) time, O(n · k) space.

<!-- code: dp_blocks -->

## The general form

*Split a sequence into at most k groups, each with a cost: DP over (end, groups used).*

- 1959 Minimum Total Space Wasted With K Resizing Operations.
- 1478 Allocate Mailboxes.
- 410 Split Array Largest Sum.

## Edge cases

- `k = 0` (one size for everything).
- Enough resizes to never waste space (0).

## Related problems

- 1478, 410.
