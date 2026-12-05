## The task

One operation adds 1, 5, 15 or 60 minutes to the time. Return the fewest operations to go from `current` to `correct`
(the same day, later or equal).

## Background

**Biggest steps first.** Each step size divides the one before it (60 = 4 · 15, 15 = 3 · 5, 5 = 5 · 1), so using as
many large steps as possible is always best, like making change with coins 1, 5, 15 and 60.

## Approaches

### 1. Work out the difference in minutes and pay it with as many 60s as possible, then 15s, 5s and 1s (each step divides the one before, so greedy is best)

**Complexity.** O(1).

<!-- code: largest_steps -->

## The general form

*Coin change with "nice" coins (each divides the next): greedy works.*

- 2224 Minimum Number of Operations to Convert Time.
- 322 Coin Change.

## Edge cases

- Same time (0).

## Related problems

- 322.
