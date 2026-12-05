## The task

Pick one cell in every row of a grid. You score the picked values, but lose `|c1 − c2|` for each pair of
neighbouring rows whose picks are in columns `c1` and `c2`. Return the best score.

## Background

**Row-by-row DP.** `best[c]` = the best score for the rows so far, ending at column `c`. For the next row:

```text
new[c] = points[c] + max over j of ( best[j] − |c − j| )
```

**Trying every `j` costs O(n²) per row**, too slow for big grids.

**Split by side and sweep.** For `j ≤ c`, the term is `best[j] + j − c`; sweeping from left to right, the best
value can be carried along, losing 1 per column moved. The same from right to left for `j ≥ c`. Each row is now
O(n).

## Approaches

### 1. For each new row, the best previous value for column c is max over j of (prev[j] - |c - j|); compute it with a left-to-right sweep and a right-to-left sweep

**Complexity.** O(m · n) time, O(n) space.

<!-- code: sweeps -->

## The general form

*"max over j of (value[j] − |c − j|)": split into left and right parts and carry the best along in two sweeps.*

- 1937 Maximum Number of Points with Cost.
- 1014 Best Sightseeing Pair.
- 931 Minimum Falling Path Sum.

## Edge cases

- One row (its largest value).
- Large totals (64 bits).

## Related problems

- 1014, 931.
