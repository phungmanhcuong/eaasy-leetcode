## The task

Orders arrive one by one: `[price, amount, type]` (type 0 = buy, 1 = sell). A buy order trades with the
**cheapest** waiting sell orders whose price is at most its price; a sell order trades with the **highest**
waiting buy orders whose price is at least its price. Whatever is not traded waits. Return the total amount left
waiting, modulo 10⁹ + 7.

## Background

**This is an order book.** Keep the waiting buy orders in a max-heap (best price for sellers on top) and the
waiting sell orders in a min-heap (best price for buyers on top). A new order trades with the top of the other
heap while the prices match, taking as much as it can each time.

**Amounts can be huge** (up to 10⁹ each), so trade whole amounts at once instead of one unit at a time, and add
up in 64 bits.

## Approaches

### 1. Keep waiting buy orders in a max-heap by price and sell orders in a min-heap; each new order trades with the best price on the other side while prices allow

**Complexity.** O(n log n) time, O(n) space.

<!-- code: order_book -->

## The general form

*Match two sides by best price: one heap per side.*

- 1801 Number of Orders in the Backlog.
- 2353 Design a Food Rating System.

## Edge cases

- No order ever matches.
- Large amounts (64-bit totals).

## Related problems

- 2353.
