## The task

Each day you either earn points or skip. A streak earns 1, 2, 3, … points on its days; a skip earns nothing and restarts the streak. Return the fewest
days to score exactly `n`.

## Background

**Plans are lists of streaks.** A streak of `k` days earns `k(k + 1)/2` points (a triangular number). Streaks are separated by one skipped day. So a plan
is some triangular numbers adding up to `n`, and its length is (sum of the streak lengths) + (number of streaks − 1).

**Knapsack over the score.** Count a skip after every streak, so each streak of `k` days costs `k + 1`. Then `best[v]` = the fewest days for exactly `v`
points = the best over the last streak's length `k` of `best[v − k(k + 1)/2] + k + 1`. At the end, remove the skip after the last streak.

**Why not try only a few streaks?** Every number is a sum of at most three triangular numbers, but the shortest plan can need more streaks. We checked
every `n` up to 10⁵: some need five streaks, and a "three streaks at most" search gives wrong answers for many `n`.

## Approaches

### 1. A streak of k days scores k(k + 1)/2; a plan is a list of streaks with one skipped day between them; best[v] = fewest days (counting a skip after every streak) to score exactly v, trying every length for the last streak; the answer drops the final skip

**Complexity.** O(n √n): about 450 streak lengths for each score.

<!-- code: streak_knapsack -->

## The general form

*Exact totals from repeatable pieces with costs: unbounded knapsack over the total.*

- 4050 Minimum Days to Score Exactly N Points.
- 279 Perfect Squares.

## Edge cases

- `n` is a triangular number (one streak, no skip).
- `n = 2` (1 point, skip, 1 point: 3 days).

## Related problems

- 279, 322.
