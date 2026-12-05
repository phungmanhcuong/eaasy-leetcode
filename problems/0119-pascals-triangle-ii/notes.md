## The task

Return row `rowIndex` (counted from 0) of Pascal's triangle. The follow-up asks for O(rowIndex) extra memory.

## Background

Row `r` is `C(r, 0), C(r, 1), …, C(r, r)` (see problem 118 for the triangle). Two ways to get one row without
storing the triangle:

**Roll the table into one array.** A row depends only on the row above:
`new[c] = old[c − 1] + old[c]`. With a single array the update `row[c] += row[c − 1]` is correct **only if `c`
runs from right to left**: then `row[c − 1]` has not been touched in this pass and still holds the old value.
Running left to right would add a value that already belongs to the new row.

```text
1 3 3 1 0        row 3, padded
1 3 3 1 1        c = 4:  0 + 1
1 3 3 4 1        c = 3:  1 + 3
1 3 6 4 1        c = 2:  3 + 3
1 4 6 4 1        c = 1:  3 + 1        row 4
```

This direction rule is the same one as in problem 115 and in the 0/1 knapsack: sweep against the direction of
the dependency so that old values are read before they are overwritten.

**Use the ratio between neighbours.** `C(r, c + 1) = C(r, c) · (r − c) / (c + 1)` produces the whole row in O(r)
with no additions at all. The intermediate product can exceed 32 bits (for r = 33 it reaches about 2·10¹⁰), so
it is computed in 64 bits.

## Approaches

### 1. One array, updated right to left

**Complexity.** O(r²) time, O(r) space.

**Choose it when** you want the DP form that the follow-up has in mind.

<!-- code: in_place_row -->

### 2. Along the row with the ratio formula

**Complexity.** O(r) time.

**Choose it when** speed matters or a single coefficient is wanted.

<!-- code: binomial_row -->

## The general form

*Keep one row of a table whose rows depend on the previous row; choose the sweep direction so that needed old
values are still there.*

| Depends on | Sweep |
|---|---|
| `old[c]`, `old[c − 1]` (119, 115, 0/1 knapsack 416) | right to left |
| `old[c]`, `new[c − 1]` (62, 64, 97, unbounded knapsack 322 / 518) | left to right |
| `old[c − 1]`, `old[c]`, `new[c − 1]` (72, 1143) | left to right with one saved "diagonal" value |

## Edge cases

- Row 0 and row 1.
- Row 33: the largest allowed; values fit in 32 bits, intermediate products of the formula do not.

## Related problems

- 118 Pascal's Triangle, 62 Unique Paths, 115 Distinct Subsequences, 416 Partition Equal Subset Sum.
