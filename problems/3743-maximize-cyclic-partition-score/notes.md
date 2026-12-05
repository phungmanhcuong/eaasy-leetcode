## The task

The array is a circle. Cut it into at most `k` pieces of neighbouring numbers. A piece scores its largest minus its smallest number. Return the
largest total score.

## Background

**A piece's score is a chosen pair.** `max − min` of a piece equals the best `(one number) − (another number)` inside it. So the total is the best way
to choose up to `k` pairs, each a "plus" number and a "minus" number, with pairs not overlapping in order. That is like the stock problems: a state
machine with "nothing open", "plus taken" and "minus taken" (either may come first), plus a count of finished pairs.

**The circle.** Some piece contains the largest number, and the best cut can be moved so that the circle is opened right before it or right after it.
Run the straight-line DP for both openings and take the better.

## Approaches

### 1. A piece's score max - min equals the best +a - b inside it, so the total is the best way to pick up to k pairs (one plus, one minus) in order, without overlap; on a circle, cut the circle just before or just after the largest number and run that DP on the straight array

**Complexity.** O(n · k).

<!-- code: plus_minus_pairs -->

## The general form

*Sum of (max − min) over pieces: choose a plus and a minus per piece, like buying and selling stock; for a circle, open it at the right spot.*

- 3743 Maximize Cyclic Partition Score.
- 188 Best Time to Buy and Sell Stock IV.

## Edge cases

- `k` larger than useful (extra pieces add nothing).

## Related problems

- 3573, 188.
