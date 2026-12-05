## The task

You save money every day: $1 on the first Monday, then $1 more each day until Sunday. Each new Monday you put
in $1 more than the previous Monday. How much is saved after `n` days?

## Background

**Each day's amount has a simple formula.** On day `d` (counting from 0), the week number is `d / 7` and the
day of the week is `d % 7`, so the deposit is `d / 7 + d % 7 + 1`. Add them up. (A closed formula with
arithmetic series also exists, but `n ≤ 1000`.)

## Approaches

### 1. On day d (0-based) the deposit is (d / 7) + (d % 7) + 1; add them up

**Complexity.** O(n).

<!-- code: day_by_day -->

## The general form

*Repeating patterns with a growing base: write the amount for day d directly.*

- 1716 Calculate Money in Leetcode Bank.
- 1518 Water Bottles.

## Edge cases

- Less than one week.

## Related problems

- 1518.
