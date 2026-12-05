## The task

Some dice rolls are known; `n` are missing. The average of all rolls is `mean`. Return any values for the missing
rolls (each 1–6), or `[]` if impossible.

## Background

**The missing rolls must add up to `mean · (all rolls) − known sum`.** That is possible exactly when the needed total is
between `n` (all ones) and `6n` (all sixes). Spread it evenly: each roll gets `total / n`, and the remainder adds one
to some of them.

**Checking.** Any valid set of rolls is accepted.

## Approaches

### 1. The missing rolls must add up to mean * (m + n) - known sum; it is possible when that is between n and 6n; give each roll total / n and the remainder one extra each

**Complexity.** O(m + n).

<!-- code: spread_evenly -->

## The general form

*Fill in values to hit a total within bounds: check the range, then spread evenly.*

- 2028 Find Missing Observations.
- 1605 Find Valid Matrix Given Row and Column Sums.

## Edge cases

- The needed total out of range ([]).

## Related problems

- 1605.
