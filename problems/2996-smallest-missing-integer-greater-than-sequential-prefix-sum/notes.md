## The task

Find the longest prefix where each number is 1 more than the one before it, and add it up. Return the smallest number that is at
least that sum and does not appear in the array.

## Background

**Two simple steps.** Add up the prefix. Then count up from the sum until you hit a number that is not in the array (a set makes the
check fast).

## Approaches

### 1. Add up the longest prefix that goes up by 1 each step; then count up from that sum until reaching a number that is not in the array

**Complexity.** O(n).

<!-- code: prefix_then_search -->

## The general form

*"Smallest missing value at least X": a set, then count up.*

- 2996 Smallest Missing Integer Greater Than Sequential Prefix Sum.
- 268 Missing Number.

## Edge cases

- The prefix is just the first number.

## Related problems

- 268.
