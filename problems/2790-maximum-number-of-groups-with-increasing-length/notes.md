## The task

Number `i` may be used at most `usageLimits[i]` times. Build groups of distinct numbers, each group strictly bigger than the
one before. Return the most groups.

## Background

**The groups can have sizes 1, 2, …, k.** Smaller groups are never worse. They need `1 + 2 + … + k = k(k + 1)/2` uses in
total.

**Sort the limits from small to large.** After looking at the first `j` numbers, we can build one more group when the
total of their limits reaches the next triangle number. Taking the small limits first works because a number with a small
limit can only be in a few groups, and the smaller groups need fewer different numbers.

## Approaches

### 1. Sort the limits; k groups of sizes 1..k need k(k+1)/2 numbers in total and enough distinct numbers; add the limits from small to large and grow k whenever the running total reaches (k + 1)(k + 2) / 2

**Complexity.** O(n log n).

<!-- code: running_total -->

## The general form

*Groups of growing size from limited supplies: sort the supplies and compare the running total to triangle numbers.*

- 2790 Maximum Number of Groups With Increasing Length.
- 1798 Maximum Number of Consecutive Values You Can Make.

## Edge cases

- Large limits (totals above 32 bits).

## Related problems

- 1798.
