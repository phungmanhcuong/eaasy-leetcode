## The task

Pick non-overlapping meetings (half-open, so touching is fine). You earn each meeting's revenue plus 1 per unit of idle time between neighbouring
picked meetings. Return the most you can earn.

## Background

**Rewrite the idle time.** For picked meetings in time order, the idle time adds up to (start of the last) − (end of the first) − (lengths of the
middle meetings). So the total splits into one part per meeting:

- the first meeting gives `revenue − end`;
- each middle meeting gives `revenue − length`;
- the last meeting gives `revenue + start`;
- a single meeting just gives its revenue.

**Chain DP.** Go through meetings by end time. `open[i]` = best value of a chain whose latest meeting is `i`, counting `i` as first or middle. A meeting
can follow any meeting that ends by its start; a prefix maximum over end times (found with binary search) gives the best one. Closing the chain at `i`
adds `revenue + start`.

## Approaches

### 1. Write the gaps differently: the total is (first meeting: revenue - its end) + (each middle meeting: revenue - its length) + (last meeting: revenue + its start); process meetings by end time, keeping the best 'open chain' value and a prefix maximum over end times

**Complexity.** O(n log n).

<!-- code: chain_dp -->

## The general form

*Weighted interval scheduling with a bonus between neighbours: split the bonus into per-item parts, then the usual DP by end time.*

- 4068 Maximize Meeting Earnings With Idle Gaps.
- 1235 Maximum Profit in Job Scheduling.

## Edge cases

- One meeting (no idle bonus).
- Meetings that touch (idle time 0).

## Related problems

- 1235.
