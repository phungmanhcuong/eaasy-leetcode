## The task

Split the array into pieces. A piece costs `k` plus its *trimmed length*: its length after removing every number that
appears only once in it. Return the cheapest total cost.

## Background

**DP over the last piece.** `best[i]` = the cheapest way to split the first `i` numbers. The last piece is some
`nums[j..i−1]`; try every `j`.

**Trimmed length as the piece grows.** Growing the piece to the left by one number: if that number now appears twice, both
copies start to count (+2); if it appears more often, +1; if once, nothing. So each `j` costs O(1).

## Approaches

### 1. best[i] = cheapest split of the first i numbers; the last piece is nums[j..i-1]; grow it from i leftwards keeping its trimmed length (numbers that appear more than once, all copies counted), and take best[j] + k + trimmed

**Complexity.** O(n²).

<!-- code: last_piece_dp -->

## The general form

*Split an array to minimise a cost per piece: DP over the last piece, updating its cost as it grows.*

- 2547 Minimum Cost to Split an Array.
- 1043 Partition Array for Maximum Sum.

## Edge cases

- Large `k` (one piece is best).

## Related problems

- 1043.
