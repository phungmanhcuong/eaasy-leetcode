## The task

Two series of `[timestamp, value]` pairs are sorted by time. At a time missing from a series, that series uses the value of its next timestamp (or 0
after its last one). For every timestamp in either series, return the sum of the two values, in time order.

## Background

**Merge like two sorted lists.** Keep one pointer per series at its first timestamp not yet passed. The smaller of the two timestamps is the next one to
output. Each pointer's current entry is exactly "the next available timestamp" for its series, so its value is the one to add (or 0 if the series is
used up). Then move past the timestamp in whichever series had it.

## Approaches

### 1. Walk both series together in time order; at each timestamp, each series contributes the value of its first timestamp at or after it (or 0 once it has ended), and two pointers find that in O(1)

**Complexity.** O(n + m).

<!-- code: merge_with_next_value -->

## The general form

*Combine two sorted sequences: two pointers, always advancing the smaller one.*

- 4001 Aggregate Two Time Series.
- 21 Merge Two Sorted Lists.

## Edge cases

- The same timestamp in both series (one output row).
- One series ends early (it adds 0 from then on).

## Related problems

- 21, 88.
