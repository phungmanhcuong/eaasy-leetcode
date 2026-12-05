## The task

Track subway trips. `checkIn(id, station, t)` and `checkOut(id, station, t)` record a traveller's start and
end. `getAverageTime(start, end)` returns the average travel time of all completed trips from `start` to
`end`.

## Background

**Two maps.**

- **Open trips:** traveller id → (start station, start time). Filled at check-in, removed at check-out.
- **Finished trips:** (start, end) → (total time, number of trips). Updated at check-out.

The average is total ÷ count, so there is no need to store every trip.

**Direction matters.** A trip from A to B is counted separately from B to A.

**Related small designs:** 1357 (cashier), 981, 359.

## Approaches

### 1. One map remembers each traveller's open check-in; another keeps total time and trip count per (start, end) pair

**Complexity.** O(1) per call.

<!-- code: check_ins_and_totals -->

## The general form

*Design classes: store running totals instead of every record when only averages are asked.*

- 1396 Design Underground System.
- 1357 Apply Discount Every n Orders.
- 346 Moving Average from Data Stream.

## Edge cases

- The same traveller making several trips.
- Trips between the same stations in opposite directions.

## Related problems

- 1357, 346.
