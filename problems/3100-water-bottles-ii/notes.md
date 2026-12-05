## The task

You drink full bottles, which become empty. You can trade `numExchange` empty bottles for one full one, but each trade raises the price by
1. Return the most bottles you can drink.

## Background

**Just simulate.** Trades get more expensive, so there are only about √n of them.

## Approaches

### 1. Drink everything, then keep trading numExchange empties for one full bottle (the price goes up by 1 each trade) and drink it

**Complexity.** O(√numBottles).

<!-- code: simulate_exchange -->

## The general form

*Trade-in loops: simulate while you can afford a trade.*

- 3100 Water Bottles II.
- 1518 Water Bottles.

## Edge cases

- Not enough bottles for any trade.

## Related problems

- 1518.
