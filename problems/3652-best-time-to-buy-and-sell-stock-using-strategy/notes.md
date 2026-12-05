## The task

`strategy[i]` is −1 (buy), 0 (hold) or 1 (sell); the profit is the sum of `strategy[i] · prices[i]`. You may change one window of exactly `k` days
(`k` even): its first half becomes "hold" and its second half becomes "sell". Return the best profit.

## Background

**What a change does.** The window's old profit disappears and the prices of its second half are added. With prefix sums of `strategy · price` and
of `price`, each window's new total takes O(1).

## Approaches

### 1. Start from the profit of the given strategy; changing a window of k days removes that window's old profit and adds the prices of its second half (those days become 'sell'); prefix sums give every window's change in O(1)

**Complexity.** O(n).

<!-- code: best_window_change -->

## The general form

*"Change one fixed-size window to get the best total": prefix sums of the old and the new contribution.*

- 3652 Best Time to Buy and Sell Stock using Strategy.
- 1423 Maximum Points You Can Obtain from Cards.

## Edge cases

- No change is better than every change.

## Related problems

- 1423.
