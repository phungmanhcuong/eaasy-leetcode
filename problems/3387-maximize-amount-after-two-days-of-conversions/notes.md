## The task

You start with 1 unit of `initialCurrency`. On day 1 you may trade along the pairs of day 1 (both directions; the reverse rate is `1 / rate`),
then on day 2 along the pairs of day 2. Return the most of `initialCurrency` you can end with.

## Background

**Rates never contradict each other** on a single day, so the amount you get for a currency does not depend on the route. One walk from the
start currency gives "1 unit buys this much of currency `c`" for day 1 and for day 2.

**The plan.** End day 1 holding some currency `c`, then convert it back on day 2. The result is `day1[c] / day2[c]`. Try every `c` (including
the start itself).

## Approaches

### 1. On each day the rates form a graph with no contradictions, so one walk from the start currency gives the rate to every reachable currency; the best plan converts to some currency c on day 1 and back on day 2: rate1[c] / rate2[c]

**Complexity.** O(n + m).

<!-- code: two_days -->

## The general form

*Exchange rates as a graph: one walk gives the rate to every node (no cycles that contradict).*

- 3387 Maximize Amount After Two Days of Conversions.
- 399 Evaluate Division.

## Edge cases

- No useful trade (1.0).

## Related problems

- 399.
