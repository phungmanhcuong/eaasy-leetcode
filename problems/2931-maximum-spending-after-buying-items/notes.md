## The task

There are `m` shops with `n` items each. In each shop the items are sorted from expensive to cheap, and you can only buy the
**last** (cheapest) remaining item. On day `d` you buy one item and pay `price · d`. Buy everything and return the **most** you can
spend.

## Background

**Big numbers should meet big days.** To get the largest total of `price · day`, pair the cheapest item with day 1, the next
cheapest with day 2, and so on.

**This order is always allowed.** The cheapest remaining item overall is always at the end of some shop. So buying it each day is
a legal move. Just sort all prices.

## Approaches

### 1. Each day costs price times day number, so cheap items should be bought early; buying the cheapest remaining item each day is always allowed, so sort all prices and multiply the i-th cheapest by day i

**Complexity.** O(mn log(mn)).

<!-- code: cheapest_first -->

## The general form

*Maximise a sum of products: pair small with small and big with big (the rearrangement rule).*

- 2931 Maximum Spending After Buying Items.
- 1402 Reducing Dishes.

## Edge cases

- One shop.

## Related problems

- 1402.
