## The task

Each item gets a discount equal to the price of the **first later item** that costs the same or less. Return
the final prices.

## Background

**Small input:** for each item, look ahead until you find a cheap enough item. O(n²) is fine for 500 items.

**The O(n) way: a stack of items still waiting.** Go from left to right. Each new price first serves every
waiting item that costs at least as much (they get their discount now and leave the stack). Then the new
item starts waiting. Each item enters and leaves the stack once.

This is the standard "next smaller element" stack. See
[problem 739](../0739-daily-temperatures/README.md) and 496.

## Approaches

### 1. Keep a stack of items still waiting for their discount; a new price pays the discount for every waiting item that costs at least as much

**Complexity.** O(n) time and space.

<!-- code: stack_of_waiting -->

## The general form

*"The first later item that is smaller (or bigger)": a monotonic stack.*

- 1475 Final Prices With a Special Discount in a Shop.
- 739 Daily Temperatures.
- 496 Next Greater Element I.

## Edge cases

- Prices that only go up (no discounts).
- Equal prices (they count as a discount).

## Related problems

- 739, 496.
