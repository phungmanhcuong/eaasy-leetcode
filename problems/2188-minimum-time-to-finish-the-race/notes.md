## The task

Each tire type `[f, r]` takes `f` seconds for its first lap, `f·r` for the second, `f·r²` for the third, and so on.
Changing to a fresh tire (of any type) takes `changeTime`. Return the least time for `numLaps` laps. You have unlimited
tires of each type.

## Background

**Stints are short.** Once a tire's next lap would take longer than `changeTime + f` (change, then a fresh first lap),
keeping it never pays. Since `r ≥ 2`, lap times double at least every lap, so a useful stint has fewer than about 20
laps.

**Cheapest stint of each length.** For `k = 1..19`, the least time to run `k` laps in a row on one tire, over all tire
types.

**DP over laps.** `best[i] = min over k of best[i − k] + changeTime + stint[k]`: the last stint covers `k` laps. Start with
`best[0] = −changeTime`, because the first tire needs no change.

## Approaches

### 1. A tire is never worth keeping once one lap costs more than changing plus a fresh lap, so stints are short (about 20 laps at most); compute the cheapest stint of each length over all tires; then best[i] = min over the last stint length k of best[i - k] + changeTime + stint[k]

**Complexity.** O(tires · 20 + numLaps · 20).

<!-- code: stints_then_dp -->

## The general form

*Split a long run into pieces: precompute the best cost per piece length, then DP over "the last piece".*

- 2188 Minimum Time to Finish the Race.
- 322 Coin Change.

## Edge cases

- One lap (no change needed).
- Lap times that grow very fast.

## Related problems

- 322.
