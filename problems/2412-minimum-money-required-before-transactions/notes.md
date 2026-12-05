## The task

Each transaction needs `cost` money in hand to start, then pays you `cashback`. They can happen in **any** order. Return
the least starting money that works for **every** order.

## Background

**Think about the worst order.** Doing all money-losing transactions first drains you the most. You need their total loss,
plus enough to start the next transaction at the worst moment:

- if that is the last losing transaction `t`, its own loss is already counted in the total, so on top you need its
  `cashback`;
- if it is a gaining transaction (`cost ≤ cashback`) done after all the losses, you need its full `cost`.

The answer is the total loss plus the largest of those amounts.

## Approaches

### 1. The worst order does every losing transaction first; you need their total loss, plus enough for the hardest next step: for a losing one its cashback (it is already counted in the loss), for a winning one its cost

**Complexity.** O(n).

<!-- code: worst_case_order -->

## The general form

*"Works in every order": build the worst order and see what it needs.*

- 2412 Minimum Money Required Before Transactions.
- 1665 Minimum Initial Energy to Finish Tasks.

## Edge cases

- Only gaining transactions.
- Large totals (64 bits).

## Related problems

- 1665.
