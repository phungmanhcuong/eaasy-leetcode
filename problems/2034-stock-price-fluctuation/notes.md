## The task

Stock price records arrive out of order, and a record can later be **corrected** (same timestamp, new price).
Support `current()` (the price at the latest timestamp), `maximum()` and `minimum()` (over the current prices).

## Background

**A map from timestamp to price** answers `current()` and handles corrections.

**Max and min with corrections.** Two options:

- a sorted map of price → count (Java `TreeMap`): a correction decreases the old price's count and increases the new
  one's;
- two heaps with *lazy deletion* (Python): push every update; when reading the top, throw it away if that timestamp's
  price has since changed.

## Approaches

### 1. Keep timestamp -> price, the latest timestamp, and a sorted count of every current price (fixing it when a timestamp is corrected)

**Complexity.** O(log n) per call (amortised for the heaps).

<!-- code: map_and_counts -->

## The general form

*Max/min over values that can change: a sorted multiset, or heaps with lazy deletion.*

- 2034 Stock Price Fluctuation.
- 1825 Finding MK Average.

## Edge cases

- Correcting the price that is the current maximum.

## Related problems

- 1825.
