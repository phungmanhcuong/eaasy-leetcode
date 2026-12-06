## The task

Cities lie on a line. Build billboards at least `gap` apart; each earns its city's revenue. At most one may be digital: it earns `boost` times the
revenue but must be at least `2 · gap` from every other billboard. Return the most revenue.

## Background

**No digital board.** The usual DP over sorted cities: either skip city `i`, or take it plus the best answer among cities at least `gap` before it
(found by binary search).

**One digital board at city `d`.** Every other board is at least `2 · gap` away, so the others split into a left group (positions up to
`pos[d] − 2·gap`) and a right group (from `pos[d] + 2·gap`). These two groups are at least `4 · gap` apart, so they never clash. Their best values come
from a prefix DP and a suffix DP. Try every `d`.

## Approaches

### 1. Without a digital board this is the usual 'pick cities at least gap apart' DP; with a digital board at city d, the other boards must be at least 2 * gap away, so the best left part (cities up to pos[d] - 2 * gap) and the best right part (cities from pos[d] + 2 * gap) are independent; prefix and suffix DPs plus binary search give both

**Complexity.** O(n log n).

<!-- code: best_left_and_right -->

## The general form

*One special pick with a bigger exclusion zone: prefix and suffix DPs, joined around the special pick.*

- 4127 Maximum Billboard Revenue.
- 2008 Maximum Earnings From Taxi.

## Edge cases

- One city (make it digital).
- `boost = 1` (digital never helps).

## Related problems

- 2830.
