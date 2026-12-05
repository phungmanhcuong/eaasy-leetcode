## The task

Do `m` operations. In operation `i`, take a number from the front or the back of `nums`, multiply it by
`multipliers[i]`, and add it to your score. Return the best score.

## Background

**The state is small.** After `i` operations, if `left` of them took from the front, then `i − left` took from
the back. So what is left of `nums` is fully known from `(i, left)`. That is at most `m²/2` states
(`m ≤ 300`, or up to 10³ in some versions), no matter how long `nums` is.

```text
best(i, left) = max( mult[i] · nums[left] + best(i + 1, left + 1),             take the front
                     mult[i] · nums[n − 1 − (i − left)] + best(i + 1, left) )  take the back
```

**Greedy fails.** Taking the bigger product now can leave bad numbers for later multipliers.

**Related:** 1423 (cards from both ends), 486, 877.

## Approaches

### 1. After i operations, if `left` numbers came from the front then i - left came from the back, so the state is (i, left); try the front or the back for the next multiplier

**Complexity.** O(m²) time, O(m) space.

<!-- code: dp_left_count -->

## The general form

*Taking from both ends of an array: the state is how many were taken from each end.*

- 1770 Maximum Score from Performing Multiplication Operations.
- 1423 Maximum Points You Can Obtain from Cards.
- 486 Predict the Winner.

## Edge cases

- Negative numbers and multipliers.
- One operation.

## Related problems

- 1423, 486.
