## The task

Using each coin at most once, how many consecutive values starting from 0 (0, 1, 2, …) can you make?

## Background

**Grow the reachable range with sorted coins.** Suppose every value from 0 to `reach` can be made. A new coin of
value `c ≤ reach + 1` lets you also make `c … reach + c` (add the coin to each old value), and that joins the old
range without a gap. So now everything up to `reach + c` works.

If the next (smallest unused) coin is bigger than `reach + 1`, then `reach + 1` can never be made: every other
coin is even bigger. Stop.

**Related:** 330 (patching array: the same idea, adding missing numbers).

## Approaches

### 1. Sort the coins; if every value 0..reach can be made and the next coin is at most reach + 1, everything up to reach + coin can be made; stop at the first gap

**Complexity.** O(n log n).

<!-- code: grow_reach -->

## The general form

*Which sums can be made from a set: sort, and grow the reachable range while there is no gap.*

- 1798 Maximum Number of Consecutive Values You Can Make.
- 330 Patching Array.

## Edge cases

- No coin of value 1 (only 0 can be made: answer 1).

## Related problems

- 330.
