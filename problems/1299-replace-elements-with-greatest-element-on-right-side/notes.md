## The task

Replace every element by the largest element to its right; the last element becomes −1.

## Background

**Go from right to left.** Keep the largest value seen so far (starting at −1). At each position, write that
value, then update it with the current element. One pass, instead of scanning the rest of the array for
every position (which would be O(n²)).

**Running maximum / minimum from one side** also drives 121 (stock: minimum from the left), 42 (trapping rain
water: maxima from both sides), 915.

## Approaches

### 1. Walk from the right, keeping the largest value seen so far

**Complexity.** O(n) time, O(1) extra space.

<!-- code: right_to_left_max -->

## The general form

*"Best value on one side": a single pass from that side with a running maximum.*

- 1299 Replace Elements with Greatest Element on Right Side.
- 121 Best Time to Buy and Sell Stock.
- 42 Trapping Rain Water.

## Edge cases

- One element (−1).
- Increasing and decreasing arrays.

## Related problems

- 121, 42.
