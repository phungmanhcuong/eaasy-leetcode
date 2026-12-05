## The task

You may replace any subarray with its sum, as often as you like. Return the longest array you can end with that is non-decreasing.

## Background

**Think in pieces.** The final array cuts `nums` into pieces, each replaced by its sum. The piece sums must not go down. We want the
most pieces.

**DP on prefixes.** For the first `i` numbers keep two things: the most pieces (`pieces[i]`) and, for that, the smallest possible last
piece (`last[i]`). A smaller last piece makes the next piece easier.

**Choosing the last cut.** The last piece is `nums[j..i−1]`, with sum `pre[i] − pre[j]`. It must be at least `last[j]`, that is
`pre[j] + last[j] ≤ pre[i]`. Among the cuts that work, the **largest** `j` is best: it gives at least as many pieces and the smallest
last piece.

**Finding that `j` fast.** Keep a queue of cut points with `pre[j] + last[j]` rising. As `i` grows, cuts at the front that work can
be skipped in favour of later ones that also work.

## Approaches

### 1. With prefix sums, the last piece ending at i can start after j when its sum pre[i] - pre[j] is at least the piece before it (last[j]); take the largest such j (it gives the most pieces and the smallest last piece); a monotonic queue on pre[j] + last[j] finds it

**Complexity.** O(n).

<!-- code: prefix_queue -->

## The general form

*Cut into pieces whose sums never go down: DP on prefixes, keep the smallest last piece, and use a monotonic queue for the cut.*

- 2945 Find Maximum Non-decreasing Array Length.
- 1043 Partition Array for Maximum Sum.

## Edge cases

- Already non-decreasing (every number is its own piece).

## Related problems

- 1043.
