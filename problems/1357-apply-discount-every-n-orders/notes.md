## The task

A shop gives a `discount` percent off to every `n`-th customer. Build a cashier that computes each bill from
a price list.

## Background

**Two small pieces of state.** A map from product id to price, and a counter of customers. Each bill adds
up `price × amount`; if the customer number is a multiple of `n`, take off the discount.

**Money with decimals.** Results are compared with a small tolerance, so ordinary floating point is fine.

## Approaches

### 1. Map product id to price; count customers and apply the discount on every n-th bill

**Complexity.** O(items) per bill.

<!-- code: counter_and_map -->

## The general form

*Simple design classes: keep exactly the state the operations need.*

- 1357 Apply Discount Every n Orders.
- 1396 Design Underground System.
- 359 Logger Rate Limiter.

## Edge cases

- `n = 1` (every customer).
- A 100% discount.

## Related problems

- 1396, 359.
