## The task

A string has plates `*` and candles `|`. For each query range, count the plates that lie between two candles inside
the range.

## Background

**Only plates between the first and last candle of the range count.** Find the first candle at or after the left end,
and the last candle at or before the right end. The plates between them are a difference of prefix counts.

**Precompute everything:** plate prefix counts, the nearest candle to the left of each index, and the nearest candle
to the right. Then each query is O(1).

## Approaches

### 1. Precompute plates-so-far, the nearest candle at or right of each index and at or left of each index; a query counts the plates between its first and last candle

**Complexity.** O(n + q).

<!-- code: nearest_candles -->

## The general form

*Range queries bounded by markers: precompute the nearest marker on each side and prefix counts.*

- 2055 Plates Between Candles.
- 303 Range Sum Query - Immutable.

## Edge cases

- Fewer than two candles in the range (0).

## Related problems

- 303.
