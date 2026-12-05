## The task

Each booking `[first, last, seats]` reserves `seats` on **every** flight from `first` to `last`
(1-indexed, inclusive). Return the total number of seats reserved on each of the `n` flights.

## Background

**Range updates, read once at the end: a difference array.** Updating every flight of every booking costs
O(bookings · n) = 4 · 10⁸. Instead record only where the total **changes**:

```text
change[first] += seats            the booking starts
change[last + 1] −= seats         the booking has ended
```

The prefix sum of `change` is the answer. Each booking costs O(1); the final sweep costs O(n).

**Why it works.** A booking adds the step function "`seats` on `[first, last]`, 0 elsewhere". A step
function is the prefix sum of two spikes, `+seats` at `first` and `−seats` at `last + 1`, and prefix sums
are linear: the sum of all the spikes, prefix-summed, is the sum of all the steps.

**Index care.** Flights are 1-indexed; with a 0-indexed array the spikes go to `first − 1` and `last`. One
extra cell absorbs the spike of bookings ending at the last flight.

**When a difference array is the right tool:** many range updates, queries only after all updates. If
queries are interleaved with updates, use a Fenwick tree or a segment tree with lazy propagation (307,
370's online variants, 732).

## Approaches

### 1. Add the seats at the first flight of each booking and subtract them after the last; a prefix sum gives every flight's total

**Complexity.** O(n + bookings) time, O(n) space.

<!-- code: difference_array -->

## The general form

See [problem 1094](../1094-car-pooling/README.md): +w at the start of a range, −w after its end.

- 1109 Corporate Flight Bookings.
- 370 Range Addition, 1094 Car Pooling.
- 2381 Shifting Letters II, 1854 Maximum Population Year.
- 2536 Increment Submatrices by One (two-dimensional difference array).
- 307 Range Sum Query - Mutable (online version).

## Edge cases

- A booking for a single flight.
- A booking ending at flight `n`.
- Flights without any booking (0).

## Related problems

- 370 Range Addition, 1094, 2536, 303.
