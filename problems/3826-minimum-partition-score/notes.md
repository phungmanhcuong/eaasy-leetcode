## The task

Split the array (positive numbers) into exactly `k` consecutive pieces. A piece with sum `s` is worth `s(s + 1)/2`. Return the smallest total.

## Background

**Plain DP.** `dp[g][i]` = best total for the first `i` numbers in `g` pieces = the best over the last piece `nums[j..i−1]` of
`dp[g−1][j] + cost(j, i)`. Trying every `j` costs O(k · n²), too slow for `n = k = 1000`.

**The best cut moves in one direction.** The cost grows faster than linearly in the piece's sum, so a longer prefix never wants its last cut further
left, and fewer pieces never want it further right. So the best cut for `(g, i)` lies between the best cut for `(g − 1, i)` and the best cut for
`(g, i + 1)`. Searching only that range (Knuth's trick) makes the total work O(n²).

## Approaches

### 1. dp[g][i] = best score for the first i numbers in g pieces; the best place for the last cut never moves left when i grows or when g shrinks (the cost of a piece grows faster than linearly in its sum), so each search range is squeezed between two known cuts (Knuth's trick)

**Complexity.** O(n²) time, O(n) memory.

<!-- code: monotone_split_dp -->

## The general form

*Split into k pieces with a convex piece cost: the best cut is monotone, so squeeze its search range.*

- 3826 Minimum Partition Score.
- 1478 Allocate Mailboxes.

## Edge cases

- `k = 1` (one piece).
- `k = n` (every number alone).

## Related problems

- 410, 1478.
