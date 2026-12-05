## The task

Stones with values are in a row. Each round, Alice splits the row into two non-empty parts. Bob throws away
the part with the larger sum (on a tie, Alice chooses which part is thrown away), and Alice scores the sum of
the part that stays. The game continues on that part until one stone is left. Return Alice's best total.

## Background

**What is left is always one piece `i..j` of the original row.** So the state is just the piece.

**Try every split.** For a split into `i..k` and `k+1..j` with sums `left` and `right` (prefix sums make each
sum O(1)):

- if `left < right`, Alice keeps the left part: `left + best[i][k]`;
- if `left > right`, she keeps the right part: `right + best[k+1][j]`;
- on a tie she picks the better of the two.

Take the best split. Fill shorter pieces first.

**Size.** For 500 stones: about `500³ / 6` ≈ 2 · 10⁷ steps. (An O(n²) version exists, using the fact that
the best split point moves only one way as the piece grows, but it is much more involved.)

**Related stone games:** 1406, 1140, 877.

## Approaches

### 1. best[i][j] = Alice's best score on stones i..j: try every split; Bob throws away the heavier part, Alice keeps the lighter part's sum and continues on it

**Complexity.** O(n³) time, O(n²) space.

<!-- code: interval_dp -->

## The general form

*Games that cut a row and keep one part: interval DP over the part that remains.*

- 1563 Stone Game V.
- 1406 Stone Game III.
- 1547 Minimum Cost to Cut a Stick.

## Edge cases

- One stone (0).
- Equal halves (Alice chooses).

## Related problems

- 1406, 1547.
