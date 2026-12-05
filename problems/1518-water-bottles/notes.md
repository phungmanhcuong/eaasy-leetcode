## The task

You have some full water bottles. Every `numExchange` empty bottles can be traded for one full bottle. How
many bottles can you drink in total?

## Background

**Just simulate.** Drink everything; trade as many empties as you can; drink the new bottles; repeat while
you still have enough empties. Each round divides the count, so there are only a few rounds.

## Approaches

### 1. Drink everything, then keep trading empties for full bottles while you have enough

**Complexity.** O(log n).

<!-- code: simulate_exchange -->

## The general form

*Repeated trades: simulate, keeping the leftovers.*

- 1518 Water Bottles.
- 3100 Water Bottles II.

## Edge cases

- Not enough empties for even one trade.

## Related problems

- 3100.
