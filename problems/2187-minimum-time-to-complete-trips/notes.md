## The task

Each bus takes `time[i]` for one trip and can run trips back to back. All buses run at the same time. Return the least
time for all buses together to finish at least `totalTrips` trips.

## Background

**Binary search the time.** In time `T`, bus `i` finishes `T / time[i]` trips (rounded down). More time never means fewer
trips, so find the smallest `T` that is enough. The fastest bus alone gives an upper bound: `min(time) · totalTrips`.

## Approaches

### 1. Binary search the time T; in T time a bus with trip length t makes T / t trips; T works when all buses together make at least totalTrips

**Complexity.** O(n · log(min(time) · totalTrips)).

<!-- code: search_time -->

## The general form

See [problem 875](../0875-koko-eating-bananas/README.md): binary search a time with a counting check.

- 2187 Minimum Time to Complete Trips.
- 875 Koko Eating Bananas.

## Edge cases

- Answers above 32 bits.

## Related problems

- 875.
